# Discovery and phasing

Use this guide before proposing graph changes or assigning batches. Populate the bundled discovery template in the target checkout. Inventory observed usage, including indirect consumers; do not assume an application has every integration listed here.

## Inspection scope

Record module includes, included convention builds, variants/flavors, source sets, generated-source boundaries and excluded/inaccessible paths. Include test-support libraries whose fake bindings live in main sources. Inspect build logic, catalogs, dependency locks/baselines, manifests, resources, CI, documentation and test bootstraps.

Use indexed searches plus actual file reads. Large or abbreviated results, ignored paths, unsuccessful exclusion filters and editor/file synchronization can invalidate a supposedly exhaustive count. State these limits. Generated Hilt code can explain behavior but is not a handwritten call site.

Start with case-insensitive Hilt searches, then search symbols that do not contain that word:

| Category | Search terms / relationships to inspect |
| --- | --- |
| Bootstrap/framework | HiltAndroidApp, AndroidEntryPoint, generated base-class assumptions, Android lifecycle callbacks, Application/onCreate, attachBaseContext, startup providers/initializers, manifest process attributes. |
| Assembly/lifetimes | dagger.hilt, androidx.hilt, InstallIn, DefineComponent, EntryPoint, EntryPoints, EntryPointAccessors, EarlyEntryPoint/EarlyEntryPoints, CustomInject, OptionalInject, scope aliases, Hilt components/scopes/default bindings. |
| Context/default bindings | ApplicationContext, ActivityContext, Application, Activity, Fragment, SavedStateHandle, SavedStateRegistryOwner, ViewModelLifecycle and injection-site expectations. |
| ViewModels/UI | HiltViewModel, hiltViewModel, assisted creation callbacks, by viewModels, activityViewModels, navGraphViewModels, default factories, Navigation entry owners/keys/arguments and Compose locals. |
| Work/background | HiltWorker, HiltWorkerFactory, worker delegation/lookup, assisted Context/WorkerParameters, Configuration.Provider, WorkManager initializers and persisted requests. |
| Tests | HiltAndroidTest, HiltAndroidRule, HiltTestApplication, CustomTestApplication, TestInstallIn, UninstallModules, BindValue/BindValueIntoSet/BindValueIntoMap, test runners, Robolectric application config and helper activities/manifests. |
| Build/config | Hilt plugin IDs, catalogs/accessor aliases, convention registrations, compiler dependencies in all source sets, Hilt flags, generated-class/R8/coverage filters and dependency baselines. |
| Ordinary Dagger to retain | javax.inject or the project's inject namespace, Module, Inject, Binds, Provides, BindsInstance, Component, Subcomponent, Assisted/AssistedInject/AssistedFactory, Provider, Lazy, qualifiers, scopes, Reusable, MapKey and multibindings. |

Search imports, qualified names and references as well as annotations. Existing helpers may hide entry-point access without Hilt in the caller's filename. Trace a consumer to its generated graph responsibility before proposing its replacement.

## Counting and stable identity

Use stable inventory IDs. A file-level entry is acceptable only if it lists every matching declaration/call/configuration location in that file and maps each responsibility to a replacement.

Separate:

- Files, declarations, annotation occurrences, API call sites, dependency declarations and affected modules.
- Production, flavor alternatives, shared-test, local-test, instrumented-test and build logic.
- Unique test methods, parameterized cases, executed cases and measured code coverage.
- Historical documentation/news/fixture strings versus active DI/configuration.

State the counting rule and reconcile totals. Do not sum overlapping categories into an invented total. Keep original locations as historical evidence after files move; add current status/new paths instead of renumbering IDs.

## Dependency audit

For each candidate, record coordinates/plugin ID, declaration, catalog key/version reference, every direct or inherited consumer, target source set and safe-removal condition.

Common candidates include Dagger Hilt runtime/core/compiler/testing, the Hilt Android Gradle plugin, AndroidX Hilt ViewModel/Compose/Work integrations and their processors, and project-owned Hilt conventions. Discover actual coordinates rather than copying an assumed catalog.

Check:

- Root apply-false aliases, included builds, buildscript classpaths and generated convention accessors.
- Indirect library dependencies and plugin-injected dependencies.
- Production, local-test, instrumented-test and processor configurations.
- Version keys shared with ordinary Dagger or other libraries. Split a shared key before removal if needed; align ordinary Dagger runtime/compiler.
- Other KSP/KAPT processors. Removing Hilt does not justify removing the processing plugin globally.
- Dependency guards/locks and release shrinker rules. Update only evidence-backed changes using the target repository's mechanism.

Unused catalog entries may not appear in a resolved graph. Conversely, no source imports does not prove a Hilt artifact is absent transitively.

## Reconstruct the graph

Make an owner/lifetime table before choosing components. For each Hilt component actually used, list bindings, scope, parent visibility, Android default values, creation trigger and disposal trigger.

Distinguish application-singleton, configuration-retained, Activity, Fragment, view, service and ViewModel owners. An Activity and its retained ViewModel do not share a lifetime. A parent cannot request a child's bindings. Configuration-retained objects must not retain the destroyed Activity.

Map normal module assembly, flavor selection, entry points, assisted parameters, framework injection and fake test graphs together. Preserve current instance identity and lazy construction where observable. Record the selected Dagger alternative and why it preserves the owner, not just an annotation substitution.

## Group modules by migration risk

A useful score is the sum of four observed factors, each 0–2:

| Factor | 0 | 1 | 2 |
| --- | --- | --- | --- |
| Hilt responsibility | None | Binding/qualifier assembly | Lifecycle/factory/entry point/custom integration |
| Graph connectivity | Isolated/verification-only | Several known consumers | Root, widely shared or cross-boundary dependencies |
| Environment variation | One composition | Flavor or test variants | Both, custom runners or multiple fake replacements |
| Runtime state | No new owner/state handling | Scoped object/stateful service | Saved state, retained scope, persisted work or early startup |

Use scores to explain risk, not to force equal batch sizes. Source-file/line counts can inform review size but do not substitute for graph complexity. Record unknown factors as unknown, not zero.

Order by dependency feasibility. Suggested cohorts are foundations, shared services, features and Android/root/test integration, with verification-only modules assigned once. Move a prerequisite earlier when necessary, or define a temporary adapter. A small app can cut over atomically if that is safer and authorized.

## Intermediate compatibility and retention

For each converted module still consumed by Hilt, choose:

- Explicit inclusion from the active graph; or
- A narrow Hilt module that installs/includes the ordinary Dagger module in the original component.

Keep replacement-sensitive groups separate: one giant adapter can make a fake data module accidentally replace unrelated bindings. Place replacement targets where tests can reach them without a Gradle dependency cycle.

Do not make one graph return objects from a separately constructed singleton component to simulate sharing. Include the same ordinary bindings in the active graph until its root changes.

Assign each temporary bridge/dependency an ID, file, consumer, reason, introduction batch, cleanup owner, removal condition and verification. Track adapters as real new inventory sites. Delete them together with affected TestInstallIn targets when explicit roots are ready.

## Discovery completion

Before implementation, every discovered responsibility needs a replacement or explicit open decision; every module needs an owner batch or verification assignment. The discovery output must state validation limits, behavioral acceptance paths and unresolved decisions.

A plan is concrete enough when another agent can identify the next files, graph boundary, prerequisite, validation commands and completion gate without depending on an unrecorded conversation. Keep later batches provisional where upstream choices are unresolved.
