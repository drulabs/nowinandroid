# Metro guide — Phase 1 selection

## Phase 7 — complete within the agreed scope

Authorized 2026-12-03 after accepted/committed/pushed Phase 6, clean starting HEAD ad47764a15f2ab5887ebed89f6c8197719dd3093. Final local matrix completed with the same three historical ForYou screenshot failures; other selected suites/builds/app screenshot verification/guards/formatting passed or were up-to-date as recorded. Fresh Activity recreation (1), delegated sync (1), in-memory Room (12) tests and both-app startup/core smoke passed on API 37. The user explicitly reported all six Phase 7 journeys PASS: 6 passed, 0 failed, 0 pending, 0 skipped. Results are specific to Phase 7; Phase 6 acceptance is not inherited. Phase 7 and the code migration are complete within the agreed scope. Phase 6 removal/628-classpath audit and temporary closure are carried from unchanged application/build inputs, not new Phase 7 executions. Phase 8 is deferred. See [Phase 7 report](../reports/Phase7_migration.report.md) and [final migration report](../reports/Final_migration.report.md). Earlier phase entries below are historical.

## Phase 6 — complete within the agreed scope

Authorized on 2026-12-03 from clean HEAD 7fe4a7caf2d5e96248ae5661eb33ca95fa9a6ab3. Unused Dagger convention/registration/catalog aliases removed; README/AGENTS DI metadata reconciled. Fresh metadata audit covers 628 compile/runtime/processor classpaths, including the convention build. No Dagger compiler/Hilt/Metro interop match; app SDK-owned Dagger runtime remains, Room KSP and Gradle javax service injection remain. The known app prod Android-test futures limitation persists. Normal builds, app/navigation tests, both guards/formatting, selected real-device recreation/delegated sync and fresh both-app runnable smoke passed. Common tests were up-to-date, not freshly executed. All temporary DI entries are closed with removal/native or never-activated evidence. The user explicitly reported all six Phase 6 manual journeys PASS: 6 passed, 0 failed, 0 pending, 0 skipped. Phase 6 is complete within the agreed scope. Results are specific to Phase 6; Phase 5 acceptance is not inherited. Historical ForYou failures and excluded checks retain their status. Phase 7 and skill creation are not started. See [Phase 6 report](../reports/Phase6_migration.report.md). Earlier phase entries below are historical.

## Phase 5 — complete within the agreed scope

Native feature/framework route: BindingContainer + Provides/IntoMap/ClassKey; Map<KClass<*>, NiaViewModelCreator> consumed with modelClass.kotlin at the AndroidX factory boundary. Ordinary ViewModels use deferred () -> ViewModel provider parameters invoked only within creator callbacks. Existing assisted factory interfaces retain exact constructor/factory parameter names with native Assisted/AssistedInject/AssistedFactory; no optional generated-factory feature enabled. Framework properties use native Inject; image loader/JankStats use Kotlin Lazy.value. ActivityScope is a lifetime marker used by GraphExtension, with the same child ownership. SyncWorkerModule uses native receiver-based Binds. App/sync includeDagger and map compatibility flags are removed; feature convention applies Metro. Initial compilation/navigation tests passed; later evidence belongs to the Phase 5 report.

Authorized from clean committed HEAD bc878f55d61fdedccd2f0b9bf496d972ea3b5660. Native feature/framework/worker conversion and coordinated KClass creator-map changes are implemented. App demo/prod and Catalog builds, selected tests, both guards and formatting passed; real-device recreation/delegated sync and both-app runnable smoke passed. Three historical ForYou screenshot failures remain failures. The user explicitly reported all six Phase 5 manual journeys PASS: 0 failed, 0 pending, 0 skipped. Phase 5 is complete within the agreed scope; excluded checks and historical screenshot failures remain unverified/failed respectively. Phase 6 deletion/audit and reusable skill creation are not started. See [Phase 5 report](../reports/Phase5_migration.report.md). Earlier phase descriptions below are historical.


Selected release for implementation: **Metro 1.6.0**, published release reviewed on 2026-12-01. No dependency added during discovery.

Current environment: Kotlin compiler 2.3.0; AGP 9.3.2; KSP 2.3.4; Gradle 9.7.1; Gradle daemon JDK 21.0.1. Gradle's embedded Kotlin is 2.4.0, distinct from the application compiler.

## Official evidence

| Source | Discovery outcome |
|---|---|
| [Release 1.6.0](https://github.com/ZacSweers/metro/releases/tag/1.6.0) | Selected published release; do not silently move to another version |
| [Tagged compatibility](https://github.com/ZacSweers/metro/blob/1.6.0/docs/compatibility.md) | Kotlin 2.3.0 listed; KLIB-default caveat documented |
| [Tagged installation](https://github.com/ZacSweers/metro/blob/1.6.0/docs/installation.md) | Gradle plugin and compiler/runtime wiring |
| [Tagged Gradle build](https://github.com/ZacSweers/metro/blob/1.6.0/gradle-plugin/build.gradle.kts) | Plugin implementation/Gradle attributes; JVM target uses compilerJvmTarget |
| [Tagged catalog](https://github.com/ZacSweers/metro/blob/1.6.0/gradle/libs.versions.toml) | compilerJvmTarget 21; upstream AGP 9.1.1, not this project's 9.3.2 |
| [Tagged plugin implementation](https://github.com/ZacSweers/metro/blob/1.6.0/gradle-plugin/src/main/kotlin/dev/zacsweers/metro/gradle/MetroGradleSubplugin.kt) | Per-compilation integration, JVM/Android support and automatic runtime/interop dependency |
| [Tagged extension](https://github.com/ZacSweers/metro/blob/1.6.0/gradle-plugin/src/main/kotlin/dev/zacsweers/metro/gradle/MetroPluginExtension.kt) | includeDagger is nested in InteropHandler; runtime/annotation recognition flags enabled |
| [Tagged graph guide](https://github.com/ZacSweers/metro/blob/1.6.0/docs/dependency-graphs.md) | DependencyGraph, bindingContainers/includes, GraphExtension and factory ownership |
| [Tagged binding guide](https://github.com/ZacSweers/metro/blob/1.6.0/docs/bindings.md) | Native Binds receiver form and map contributions |
| [Tagged injection guide](https://github.com/ZacSweers/metro/blob/1.6.0/docs/injection-types.md) | Constructor/member injection and name-matched assisted inputs |
| [Tagged scope guide](https://github.com/ZacSweers/metro/blob/1.6.0/docs/scopes.md) | Native scopes and matching graph ownership |
| [Official interop guide](https://zacsweers.github.io/metro/latest/interop/) | Foreign annotations/factories, runtime and Class/KClass limitations |
| [Official adoption guide](https://zacsweers.github.io/metro/latest/adoption/) | Staging and final native conversion |

## Compatibility conclusion and limits

The current JDK meets the selected plugin's JVM target. Tagged docs support the application Kotlin version. The plugin integrates with Kotlin compilations, including tests, and supplies runtime dependencies. Existing repositories already include Maven Central and Gradle Plugin Portal, including in build-logic settings.

**This is a source/documentation compatibility decision, not a compiled Metro/AGP compatibility claim.** Upstream uses a different AGP version. Phase 2 must first resolve the plugin and compile the common JVM pilot plus Android consumers/tests on the unchanged toolchain. Stop on incompatibility; do not upgrade Kotlin/AGP silently or disable checks.

Use the same version for plugin/compiler/runtime. Phase 2 correction: use the plugin alias apply-false at the root and a plugin-ID-only convention. A direct Metro plugin compile dependency fails Java-21 versus Java-17 variant selection in the convention build. Apply the convention only to relevant modules. Keep handwritten assisted factories and intrinsic graph creation calls; no IDE registry changes or optional feature adoption required.

Tagged interop/adoption documentation URLs and guessed standalone InteropHandler source paths were unavailable through browsing; the actual nested implementation in MetroPluginExtension was successfully inspected. Native graphs/containers and interop flags have tagged evidence; actual cross-module behavior is the Phase 2 pilot gate. A terminal source-fetch attempt did not return evidence and was abandoned; no local source was changed.

## Phase 2 compiled evidence

The common JVM main/test pilot compiled on the unchanged compiler/toolchain; Dagger roots and Metro coexist without competing ownership. App demo/prod and Catalog builds and both-app runtime smoke passed. Native Android Metro roots remain a Phase 3 gate. See [Phase 2 report](../reports/Phase2_migration.report.md); user manual acceptance passed (6/6 journeys); Phase 2 complete.

## Chosen route

Use explicit binding-container composition, graph-owned lifetime annotations and existing AndroidX factory contracts. Avoid adding aggregation/dynamic-graph/MetroX APIs merely for migration. Preserve Kotlin 2.3.0, AGP 9.3.2, KSP/Room, navigation, storage and Firebase versions.

## Phase 3 update

Native graph roots use existing javax Singleton/ActivityScope through interop, explicit bindingContainers, Provides factory inputs and GraphExtension.Factory accessors. All six root/child declarations are cut over together. Initial Dagger factory lookup and Provider<Context> code-generation errors were resolved by processing upstream Database/DataStore/Network modules with Metro. Test storage sharing required Metro processing of datastore-test; analytics/testing also process provider metadata. Do not use an unqualified Context alias or broaden provider visibility to hide this issue. No Kotlin/AGP/JDK change.

[Tagged graph API](https://github.com/ZacSweers/metro/blob/1.6.0/docs/dependency-graphs.md), [interop](https://zacsweers.github.io/metro/latest/interop/) and [compiler factory qualifier handling](https://github.com/ZacSweers/metro/blob/1.6.0/compiler/src/main/kotlin/dev/zacsweers/metro/compiler/ir/IrMetroFactory.kt) informed the investigation. The precise compiler defect is not proven by a standalone upstream reproducer; report observed failures and passing integration rather than claiming an upstream fix.

See [Phase 3 report](../reports/Phase3_migration.report.md).

## Phase 4 update

Shared bindings now use BindingContainer/includes, receiver-based Binds functions, native Inject/Provides/Qualifier and SingleIn(AppScope::class). Roots use DependencyGraph(AppScope::class); graph-local scope caches replace former javax Singleton caches. ApplicationScope remains a qualifier for CoroutineScope, not a lifetime token. Explicit production/fake facade composition and all visibility boundaries are retained. Network ImageLoader/Retrofit use Kotlin Lazy.value inside the existing call-factory lambdas; no early HTTP-client construction. No aggregation/MetroX/toolchain change. Native compile gate passed in shell-115; later runtime/acceptance evidence belongs to the Phase 4 report.

See [Phase 4 report](../reports/Phase4_migration.report.md).
