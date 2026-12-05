# Native migration decisions

Check the selected Metro release before using any API or interop flag below. Treat mappings as design guidance, not a global search-and-replace recipe.

## Roots, ownership and binding composition

Dagger components/subcomponents become explicit Metro dependency graphs and graph extensions, with factories or creation APIs appropriate to the release. Model parent-child ownership and supplied instances deliberately. Importing legacy module bindings through interop does not automatically translate a Dagger component hierarchy into a native graph.

Keep one authoritative parent graph per intended owner. A compatibility bridge must reuse graph-owned objects rather than create a second independently scoped graph. Child factories must obtain parent dependencies from the intended parent and accept owner-specific inputs without retaining shorter-lived owners globally.

Convert modules/includes into native binding containers and explicit graph composition. Convert provider and binds declarations using the selected release's syntax; native binds declarations may use receiver-based forms rather than Dagger's implementation parameter. Preserve provider return types, visibility, side effects, flavor selection and callable behavior.

When a graph cannot resolve an upstream binding, investigate compiler plugin application, source-set processing, compiled binding metadata, visibility and JVM naming before changing architecture. Do not relax encapsulation or add bridges without identifying the actual cause.

## Scopes and qualifiers

Translate scope definitions and graph lifetime declarations together with their bindings. Native scope tokens and lifetime annotations must agree across parent graphs, extensions, providers and injected classes. Verify actual sharing and isolation with observable identities.

Qualifiers identify bindings; they do not create lifetimes. A qualifier on a coroutine scope or context must not accidentally become a graph scope. Preserve targets, use-site annotations and any Java-facing compatibility requirements.

Graph-generated caching must remain local to the intended owner, including test graphs. Explicitly choose production or fake compositions; do not import both and depend on accidental binding precedence.

## Deferred dependencies and collections

Replace Dagger Lazy and javax Provider according to semantics:

- A native provider function or provider abstraction must defer creation and preserve per-call behavior for unscoped bindings.
- Kotlin Lazy caches its value; it is not interchangeable with an unscoped Provider.
- A map of creators must not become a map of eagerly constructed objects.
- Preserve timing of expensive or side-effecting initialization such as clients, loaders, instrumentation and framework access.

Convert multibinding contributions and consumer types coherently. Verify whether the release uses Kotlin KClass keys or Java Class keys, and whether provider-valued maps are synthesized as needed. Keep Java conversion at a deliberate boundary. Test actual lookups and deferred creators, not only map compilation. A compatibility flag used to preserve old keys belongs in the temporary register.

## Assisted and member injection

Map each assisted constructor parameter to its factory parameter by identity, type and name. Dagger's explicit assisted identifiers can differ from Kotlin parameter names; native matching rules must be checked, especially for multiple parameters of the same type. Preserve call-site behavior when changing names or annotations.

Retain handwritten factory interfaces unless a supported alternative is needed and authorized. Replace generated implementation/bootstrap references with native creation APIs without changing application contracts.

For member injection, retain injection-before-first-use ordering, inheritance behavior and framework construction constraints. Verify startup paths that can access dependencies before normal application or Activity initialization finishes.

## Android boundaries, when present

Keep AndroidX ViewModelStore ownership, keys, CreationExtras, saved-state creation/restoration and navigation arguments intact. DI construction does not replace lifecycle ownership. Assisted creators must still receive runtime arguments from the same owner. Verify repeated lookup and recreation.

Keep worker factory dispatch, delegated worker class names, persisted input keys, unique-work identities/policies, constraints and scheduling behavior. Do not rename a persisted worker route as incidental cleanup. Check framework-created workers and earliest factory access.

Preserve application/service/Activity access contracts and scoped disposal. Do not introduce a global service locator as a shortcut. Keep storage schemas and installed data unchanged unless the user explicitly authorizes a separate data migration.

## Build cutover and removal

Apply the selected Metro plugin and runtime integration consistently in every module/source set that needs compilation or binding metadata. Verify production and test roots, not only the first successful module.

Keep legacy Dagger processing only while actual consumers require it. Remove temporary Dagger interop and options after native conversion. Remove unused Dagger compiler/runtime declarations, generated references, convention registrations and catalog aliases according to the agreed scope.

Do not remove KSP/kapt globally when unrelated processors still need it. Avoid adding binary plugin dependencies to convention compile classpaths if applying a plugin ID is sufficient.

Audit source and resolved classpaths across production, tests, processors and included builds. Trace retained SDK artifacts and tooling injection separately. A required SDK transitive does not imply remaining project-owned DI; conversely, removing a direct declaration does not prove runtime absence. If the user requires zero artifacts and an SDK needs one, surface the conflict before excluding it or replacing the SDK.

Review dependency guard changes from actual resolved deltas. Do not regenerate baselines blindly.

## Diagnose and verify

Compile a small but real integration slice, then the owning application/test graphs. When a failure appears, compare baseline evidence and investigate the narrow cause before broadening changes.

Check graph identity, child isolation, fake sharing, deferred initialization, map lookup, assisted inputs and framework lifecycle contracts. Exercise affected applications after each stage. Record any temporary workaround with an owner and removal test; remove experiments that failed or are no longer needed.

A successful graph compile is necessary evidence, not proof of runtime ownership, saved state, persisted routing or complete dependency removal.

## Official sources

Select the matching release/tag before relying on these pages:

- [Metro repository, releases and tagged documentation](https://github.com/ZacSweers/metro)
- [Installation](https://zacsweers.github.io/metro/latest/installation/)
- [Compatibility](https://zacsweers.github.io/metro/latest/compatibility/)
- [Dependency graphs](https://zacsweers.github.io/metro/latest/dependency-graphs/)
- [Bindings](https://zacsweers.github.io/metro/latest/bindings/)
- [Injection types](https://zacsweers.github.io/metro/latest/injection-types/)
- [Interop](https://zacsweers.github.io/metro/latest/interop/)

If documentation and the chosen artifact disagree, use tagged source/tests and a focused compile experiment. Record the evidence instead of inventing an API.
