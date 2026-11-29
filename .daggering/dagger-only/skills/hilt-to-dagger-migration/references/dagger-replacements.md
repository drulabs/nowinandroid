# Dagger replacement recipes

Read the relevant sections before changing an integration. These are application-design recipes supported by Dagger/Hilt and Android lifecycle concepts, not an official reverse-migration tool. Choose concrete types and owners from the target inventory. Do not rename an application's packages/components to match the illustrative names here.

## Responsibility map

| Existing Hilt mechanism                                                  | Explicit Dagger replacement                                                                            | Important invariant                                                                                  |
|--------------------------------------------------------------------------|--------------------------------------------------------------------------------------------------------|------------------------------------------------------------------------------------------------------|
| HiltAndroidApp                                                           | Application-owned Component plus deliberate bootstrap/members injection.                               | Same graph identity and dependency availability before first use.                                    |
| InstallIn                                                                | Include ordinary modules in Component/Subcomponent module lists or their included modules.             | Removing the annotation alone disconnects assembly.                                                  |
| SingletonComponent / Singleton                                           | Application component with singleton scope.                                                            | One scoped instance per component instance and intended process.                                     |
| ActivityRetainedComponent / ActivityRetainedScoped                       | Explicit configuration-retained owner if bindings require it.                                          | Survives recreation without retaining Activity/View references; an Activity child is not equivalent. |
| ActivityComponent / ActivityScoped                                       | Activity-owned child component and project-owned scope.                                                | Bind the current Activity; do not retain its child from the application.                             |
| Fragment/View/Service components and scopes                              | Owner-specific child/component where those lifetimes are used.                                         | Match attachment/creation/destruction and visible default bindings.                                  |
| ApplicationContext / ActivityContext                                     | Project-owned qualifiers and explicit bound/provided Context values.                                   | Application and Activity contexts are not interchangeable.                                           |
| AndroidEntryPoint                                                        | Explicit members injection or typed dependency access at the appropriate framework callback.           | Correct concrete instance, owner and injection timing.                                               |
| EntryPoint/accessors                                                     | Narrow application/owner graph contract or explicit factory/provider passed to the caller.             | Do not replace accessors with a mutable global registry or second graph.                             |
| HiltViewModel / hiltViewModel                                            | AndroidX ViewModelProvider.Factory with Dagger-backed dependencies/assisted creators.                  | Store owner, key, saved-state/arguments and retained dependencies remain equivalent.                 |
| HiltWorker/HiltWorkerFactory                                             | Assisted construction plus custom WorkerFactory, or preserved existing delegated factory architecture. | WorkManager uses the factory before it creates persisted work.                                       |
| HiltAndroidTest/rule/test application                                    | Explicit test root, graph rule/bootstrap and appropriate runner/application configuration.             | Test graph selected before Activity/service/worker creation.                                         |
| TestInstallIn / UninstallModules / BindValue variants                    | Separate component module selections and bound test instances/contributions.                           | Do not include real and fake bindings for the same key.                                              |
| DefineComponent / custom scopes / aliases / early/optional/custom inject | Explicit owner/assembly/initialization contracts designed from the actual extension.                   | No mechanical annotation substitution; inspect extension callbacks/defaults before cutover.          |

## Ordinary graph and component ownership

Retain constructor injection and ordinary modules. Use component factories/builders to bind runtime owner values; declare separately required Application/Context/default bindings rather than assuming Context also binds Application. Qualifiers must match at binding and request sites, including Kotlin use-site behavior.

An application graph may expose child factories or a narrow shared contract. A child can see ancestor bindings; the parent cannot see child-only Activity bindings. Use distinct scopes for simultaneously nested owners. Separate components may intentionally have the same scope annotation, but do not become one shared graph thereby.

Replacing Hilt's default bindings is demand-driven: add the Application, Activity, SavedStateHandle, lifecycle or owner binding that consumers actually need, with the correct lifetime. Do not recreate unused Hilt components.

Preserve Provider/Lazy boundaries and side-effect timing for storage, network clients, logging, images and monitors. Keep Reusable semantics where present; do not promote it to singleton merely to simplify assembly.

### Early startup and Android callbacks

Inspect the first dependency read, not only the main onCreate body. Content providers and startup initializers may execute before Application.onCreate. A Configuration.Provider getter can also be called before the normal application initialization path.

Arrange graph availability accordingly, avoiding cycles such as app graph → WorkManager → configuration → app graph. Separate configuration-time factory provision from starting work when required. An early test entry point may intentionally use a graph independent from the per-test root; preserve or deliberately replace that behavior.

For an Activity whose superclass, default factory or restored fragments can need injected values, inject before super.onCreate. For Fragments, inject at the required attach point before code or superclass behavior that needs the graph. Service/receiver/view injection requires its own lifecycle analysis; do not apply one Activity recipe blindly to every Android class. Constructor execution precedes later members injection.

## Lifecycle-aware ViewModel factories

Remove Hilt factory integration only when the new path is installed in every caller, including default Activity/Fragment delegates and test/screenshot hosts.

1. Identify the existing store owner, explicit/default key, default arguments and saved-state registry owner for each request.
2. Obtain dependencies or assisted creators through Dagger; defer constructing the ViewModel until AndroidX asks the factory.
3. Use the owner's CreationExtras. For supported AndroidX versions, derive SavedStateHandle via createSavedStateHandle from those extras; do not allocate an empty handle or reuse a handle across entries.
4. Pass runtime arguments to existing assisted factories. Preserve argument names/types and IDs that distinguish multiple instances of the same ViewModel class.
5. Keep the existing navigation library's owner/decorators; a DI migration does not require replacing Navigation, changing back stacks or hoisting every feature ViewModel to the Activity.
6. If ViewModelScoped dependencies exist, create/select a graph for each ViewModel's lifetime when its factory is invoked. If ActivityRetainedScoped dependencies exist, share them through the retained owner across those ViewModels as before. Do not put either into a short-lived Activity graph by convenience.
7. Tie any new owner-owned resources to its disposal contract. Retaining a component does not automatically close resources; do not cancel a shared application scope when one ViewModel clears.

Dagger can provide direct typed creators or a registry. Use a registry when features need independent contributions, not as a mandatory pattern for a single ViewModel. Preserve assisted injection where useful; assisted types are obtained through their generated AssistedFactory and are not scoped directly.

### Optional registry primitive

This example supplies a factory contract, not navigation ownership or feature bindings. Adapt it only if map assembly fits the target design. It deliberately uses exact class lookup and passes CreationExtras through unchanged.

```kotlin
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import javax.inject.Inject
import javax.inject.Provider

fun interface ViewModelCreator {
    fun create(extras: CreationExtras): ViewModel
}

class GraphViewModelFactory @Inject constructor(
    private val creators:
        Map<Class<out ViewModel>, @JvmSuppressWildcards Provider<ViewModelCreator>>,
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(
        modelClass: Class<T>,
        extras: CreationExtras,
    ): T {
        val creator = checkNotNull(creators[modelClass]) {
            "No creator registered for " + modelClass.name
        }
        val instance = creator.get().create(extras)
        check(modelClass.isInstance(instance)) {
            "Creator returned an incompatible ViewModel"
        }
        return modelClass.cast(instance)
    }
}
```

Contribute creators with ordinary IntoMap/ClassKey or a suitable custom MapKey. Build saved-state handles inside the deferred creator, not when the creator registry is assembled. For an existing assisted ViewModel, capture its AssistedFactory in the creator and invoke it with runtime values at create time. Ensure unique map keys; handle Kotlin wildcard signatures at the actual injection boundary.

Check the pinned lifecycle factory API: older versions may require a different override/delegate. Do not replace inherited extras with CreationExtras.Empty or make a fallback factory silently construct an unsupported class. Dagger processing of the consuming component verifies the registry bindings; the snippet alone is not a complete application graph.

## WorkManager and other unmanaged callers

Retain Context/WorkerParameters as invocation-time values. An AssistedFactory can combine them with graph dependencies. A worker factory returns a fresh worker for a recognized class; return null for genuinely unrecognized classes so WorkManager can delegate. Do not hide a recognized class's construction error by returning null.

If the application already has a delegating wrapper, preserve that architecture unless changing it is authorized and separately tested. Persisted worker class names, wrapper names, routing/input keys and custom request names are compatibility data. Changing these can break requests queued before the upgrade.

If installing a custom WorkManager configuration, inspect the merged manifest and actual initialization mechanism. Configure the WorkerFactory before any caller initializes WorkManager. Custom/on-demand initialization commonly requires removing the default WorkManager initializer metadata; do not remove unrelated App Startup initializers or leave two initialization paths.

Preserve unique-work policy, constraints, backoff, retry/cancellation, foreground/expedited behavior and scheduler timing. Test ordinary production-root startup as well as a test graph. A worker test using fakes does not verify backend delivery, scheduling by a live push message or real network retry.

For services/receivers/providers and third-party callbacks, prefer narrow graph-owner access contracts or explicitly supplied factories. Keep existing filters, payload validation and trigger policy intact. Check any separate Android processes: each process has its own Application and component instances.

## Test graph composition

Choose explicit production and test component configurations. Share genuinely common infrastructure while selecting real/fake storage, repositories, dispatchers, clocks and workers intentionally. Avoid attempting binding replacement by subclassing a concrete Dagger module/provider.

Translate every TestInstallIn/UninstallModules/BindValue test case into its intended module set or factory-bound fake, including map/set contributions. If one test needs a different value, bind it before graph creation rather than mutating a global after an Activity launches.

A graph rule/fixture should install the test graph before launch rules and cancel/close only resources it owns afterward. Test and UI must retrieve the same fake instance; verify identity and cross-test storage/state isolation where migration changes that boundary.

Update runners, manifests, Robolectric applications, shared test source sets and screenshot hosts together. Graph bootstrap can be selected by separate test Application classes or other existing test seams; do not start production network/schedulers accidentally in tests. Retire Hilt helper activities/modules only after every consumer has a replacement.

## Build/module integration

Use ordinary com.google.dagger:dagger and dagger-compiler at compatible aligned versions. Match the existing processing backend unless a genuine compatibility constraint requires a separate authorized change. KSP visibility of types generated only by a different processor backend can affect component compilation; include this in failure diagnosis.

Declare processing for each source set that defines generated graph/factory inputs, including test variants. Do not add duplicate processors merely because their dependency names differ. Keep unrelated processors/plugins intact.

Explicit graph interfaces expose dependency types across module boundaries. If a component signature/generated implementation references another module's public type, ensure the consuming compilation has that type on its classpath; do not rely on accidental transitive visibility. Use public module facades for internal implementation bindings where appropriate. Avoid making implementations public unnecessarily or introducing test-support-to-application cycles.

Remove obsolete Hilt convention registrations/plugin aliases, compiler flags, helper modules, coverage/generated-code filters and dependency baselines only after their consumers are gone. Audit shrinker/consumer rules before deleting them; ordinary Dagger and libraries may still need other rules.

## Provenance and version sensitivity

These locally authored summaries were checked against official Dagger basic usage, subcomponents, multibindings, assisted injection, testing and KSP guidance; official Hilt component, entry-point, ViewModel and testing guidance; and Android lifecycle ViewModel-factory, Hilt/Jetpack and WorkManager initialization guidance. They are not copied manuals or an officially supported reverse-migration recipe.

The bundle does not require those sites to be available. Check actual APIs/toolchain compatibility in the target checkout rather than hardcoding a release number from this guide. If the target uses an unfamiliar custom Hilt extension, record the unresolved behavior and inspect its implementation; do not guess a replacement from a generic example.
