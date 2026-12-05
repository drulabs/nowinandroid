# Dagger usage inventory — Phase 1

## Phase 7 — complete within the agreed scope

Authorized 2026-12-03 after accepted/committed/pushed Phase 6, clean starting HEAD ad47764a15f2ab5887ebed89f6c8197719dd3093. Final local matrix completed with the same three historical ForYou screenshot failures; other selected suites/builds/app screenshot verification/guards/formatting passed or were up-to-date as recorded. Fresh Activity recreation (1), delegated sync (1), in-memory Room (12) tests and both-app startup/core smoke passed on API 37. The user explicitly reported all six Phase 7 journeys PASS: 6 passed, 0 failed, 0 pending, 0 skipped. Results are specific to Phase 7; Phase 6 acceptance is not inherited. Phase 7 and the code migration are complete within the agreed scope. Phase 6 removal/628-classpath audit and temporary closure are carried from unchanged application/build inputs, not new Phase 7 executions. Phase 8 is deferred. See [Phase 7 report](../reports/Phase7_migration.report.md) and [final migration report](../reports/Final_migration.report.md). Earlier phase entries below are historical.

## Phase 6 — complete within the agreed scope

Authorized on 2026-12-03 from clean HEAD 7fe4a7caf2d5e96248ae5661eb33ca95fa9a6ab3. Unused Dagger convention/registration/catalog aliases removed; README/AGENTS DI metadata reconciled. Fresh metadata audit covers 628 compile/runtime/processor classpaths, including the convention build. No Dagger compiler/Hilt/Metro interop match; app SDK-owned Dagger runtime remains, Room KSP and Gradle javax service injection remain. The known app prod Android-test futures limitation persists. Normal builds, app/navigation tests, both guards/formatting, selected real-device recreation/delegated sync and fresh both-app runnable smoke passed. Common tests were up-to-date, not freshly executed. All temporary DI entries are closed with removal/native or never-activated evidence. The user explicitly reported all six Phase 6 manual journeys PASS: 6 passed, 0 failed, 0 pending, 0 skipped. Phase 6 is complete within the agreed scope. Results are specific to Phase 6; Phase 5 acceptance is not inherited. Historical ForYou failures and excluded checks retain their status. Phase 7 and skill creation are not started. See [Phase 6 report](../reports/Phase6_migration.report.md). Earlier phase entries below are historical. Stable D014 convention file is deleted; D015/D016 remain Gradle service injection (E02). D088 Metro convention remains permanent; D089/D090 stay deleted and D091 recreation test stays. No new Kotlin IDs/files; audit artifacts are verification tooling.

## Phase 5 — complete within the agreed scope

Current source reconciliation: D001–D004, D007–D010 and D064–D075 now use native Metro/Kotlin Lazy; D013 applies Metro for feature implementations; D081/D084/D085 use native worker binding/constructor/assisted annotations. D014's obsolete Dagger convention remains a Phase 6 deletion candidate. D015/D016 retain Gradle service javax injection (E02). Core:navigation factory/test and InterestsListDetailScreenTest changed Class map literals to KClass; these existing helper/test files are integration edits, not new production graph owners. No new Kotlin files or stable IDs introduced. Native compilation/navigation passed in shell-140; feature/app tests/builds and formatting ran in shell-141, with only the three historical ForYou failures and reviewed guard mismatch. Updated graph/device tests and both guards passed in shell-143/144; both-app smoke passed. Final source search leaves only unused Dagger convention/registration and accepted Gradle javax service injection; comprehensive deletion audit remains Phase 6.

Authorized from clean committed HEAD bc878f55d61fdedccd2f0b9bf496d972ea3b5660. Native feature/framework/worker conversion and coordinated KClass creator-map changes are implemented. App demo/prod and Catalog builds, selected tests, both guards and formatting passed; real-device recreation/delegated sync and both-app runnable smoke passed. Three historical ForYou screenshot failures remain failures. The user explicitly reported all six Phase 5 manual journeys PASS: 0 failed, 0 pending, 0 skipped. Phase 5 is complete within the agreed scope; excluded checks and historical screenshot failures remain unverified/failed respectively. Phase 6 deletion/audit and reusable skill creation are not started. See [Phase 5 report](../reports/Phase5_migration.report.md). Earlier phase descriptions below are historical.


Baseline: experiment/metro, d9af375c07ee2124c33c13a3f0a13f5b33ea8233. IDE search found 183 matching lines in 87 Kotlin files, all fully read. Counts are files/search lines, not annotation totals or coverage. Stable IDs below identify files; site lines identify declarations and generated/runtime references. Imports establish framework origin; snippets include enclosing declarations where adjacent.

Scope: project source including demo/prod, test/testDemo/testShared/androidTest and included build. Generated/build/cache/binary/Git internals excluded. IDE policy blocks build-output inventory; no bypass attempted. Searches also checked annotation constructs and configuration files. Historical .daggering and documentation content are not active DI. Remaining final removal audit must repeat searches after implementation.

## Summary

Five @Component roots (AppComponent, TestAppComponent, TestSyncComponent, ProductionCommonComponent, TestCommonComponent) plus one Activity @Subcomponent. Seven ClassKey creator entries. Five assisted factory declarations (four feature ViewModels and SyncWorker). No Reusable, LazyClassKey, BindsOptionalOf, custom assisted string identifiers, IntoSet or custom MapKey declaration found in source searches.

App context, Dispatcher and ApplicationScope are qualifiers; ApplicationScope is NOT a DI lifetime scope. Singleton and ActivityScope are lifetime annotations. Do not infer singleton lifetime for unscoped repository/creator types.

## Per-file inventory

### D001 — [app/src/main/kotlin/com/google/samples/apps/nowinandroid/MainActivity.kt](../../app/src/main/kotlin/com/google/samples/apps/nowinandroid/MainActivity.kt)

Phase: 3/5. Native graph access/member injection and Kotlin Lazy; preserve injection ordering and Android ownership.

Framework types: javax.inject.Inject

```text
68: @Inject
74: @Inject
75: lateinit var lazyStats: dagger.Lazy<JankStats>
77: @Inject
80: @Inject
83: @Inject
86: @Inject
```

### D002 — [app/src/main/kotlin/com/google/samples/apps/nowinandroid/MainActivityViewModel.kt](../../app/src/main/kotlin/com/google/samples/apps/nowinandroid/MainActivityViewModel.kt)

Phase: 3/5. Native Inject or AssistedInject/AssistedFactory; preserve arguments and store/worker ownership.

Framework types: javax.inject.Inject

```text
33: class MainActivityViewModel @Inject constructor(
```

### D003 — [app/src/main/kotlin/com/google/samples/apps/nowinandroid/NiaApplication.kt](../../app/src/main/kotlin/com/google/samples/apps/nowinandroid/NiaApplication.kt)

Phase: 3/5. Native graph access/member injection and Kotlin Lazy; preserve injection ordering and Android ownership.

Framework types: javax.inject.Inject

```text
27: import com.google.samples.apps.nowinandroid.di.DaggerAppComponent
36: override val appGraph: AppComponent by lazy { DaggerAppComponent.factory().create(this) }
38: @Inject
39: lateinit var imageLoader: dagger.Lazy<ImageLoader>
41: @Inject
```

### D004 — [app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/ActivityComponent.kt](../../app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/ActivityComponent.kt)

Phase: 3/5. DependencyGraph/GraphExtension and native factory/bootstrap; retain graph inputs, modules and test isolation.

Framework types: dagger.BindsInstance, dagger.Subcomponent, javax.inject.Scope

```text
9: @Scope
14: @Subcomponent(modules = [JankStatsModule::class])
18: @Subcomponent.Factory
```

### D005 — [app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/AppComponent.kt](../../app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/AppComponent.kt)

Phase: 3/5. DependencyGraph/GraphExtension and native factory/bootstrap; retain graph inputs, modules and test isolation.

Framework types: dagger.BindsInstance, dagger.Component, javax.inject.Singleton

```text
15: @Singleton
16: @Component(
29: @Component.Factory
```

### D006 — [app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/AppInfrastructureModule.kt](../../app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/AppInfrastructureModule.kt)

Phase: 3/5. Native BindingContainer/Binds receiver declaration/Provides; preserve visibility, flavor selection and scope.

Framework types: dagger.Module

```text
11: @Module(
```

### D007 — [app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/AppViewModelsModule.kt](../../app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/AppViewModelsModule.kt)

Phase: 3/5. Native binding container/map key; defer VM creation, migrate Class/KClass producers and consumer together.

Framework types: dagger.Module, dagger.Provides, dagger.multibindings.ClassKey, dagger.multibindings.IntoMap, javax.inject.Provider

```text
18: @Module(
29: @Provides
34: @Provides
35: @IntoMap
36: @ClassKey(MainActivityViewModel::class)
```

### D008 — [app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/JankStatsModule.kt](../../app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/JankStatsModule.kt)

Phase: 3/5. Native BindingContainer/Binds receiver declaration/Provides; preserve visibility, flavor selection and scope.

Framework types: dagger.Module, dagger.Provides

```text
27: @Module
29: @Provides
38: @Provides
41: @Provides
```

### D009 — [app/src/main/kotlin/com/google/samples/apps/nowinandroid/util/ProfileVerifierLogger.kt](../../app/src/main/kotlin/com/google/samples/apps/nowinandroid/util/ProfileVerifierLogger.kt)

Phase: 3/5. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject

```text
51: class ProfileVerifierLogger @Inject constructor(
```

### D010 — [app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/di/AppGraphTest.kt](../../app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/di/AppGraphTest.kt)

Phase: 3/5. Native graph bootstrap in existing assertions; preserve test behavior.

Framework types: Build/generated-code consumer; see sites.

```text
21: val first = DaggerTestAppComponent.factory().create(context)
22: val second = DaggerTestAppComponent.factory().create(context)
```

### D011 — [app/src/testShared/kotlin/com/google/samples/apps/nowinandroid/di/TestAppComponent.kt](../../app/src/testShared/kotlin/com/google/samples/apps/nowinandroid/di/TestAppComponent.kt)

Phase: 3/5. DependencyGraph/GraphExtension and native factory/bootstrap; retain graph inputs, modules and test isolation.

Framework types: dagger.BindsInstance, dagger.Component, javax.inject.Singleton

```text
22: @Singleton
23: @Component(
43: @Component.Factory
```

### D012 — [app/src/testShared/kotlin/com/google/samples/apps/nowinandroid/di/TestNiaApplication.kt](../../app/src/testShared/kotlin/com/google/samples/apps/nowinandroid/di/TestNiaApplication.kt)

Phase: 3/5. Native graph access/member injection and Kotlin Lazy; preserve injection ordering and Android ownership.

Framework types: Build/generated-code consumer; see sites.

```text
11: DaggerTestAppComponent.factory().create(this).also { appGraph = it }
```

### D013 — [build-logic/convention/src/main/kotlin/AndroidFeatureImplConventionPlugin.kt](../../build-logic/convention/src/main/kotlin/AndroidFeatureImplConventionPlugin.kt)

Phase: 2/6. Metro build convention; retain Dagger KSP only until last compiled consumer.

Framework types: Build/generated-code consumer; see sites.

```text
30: apply(plugin = "nowinandroid.dagger")
```

### D014 — [build-logic/convention/src/main/kotlin/DaggerConventionPlugin.kt](../../build-logic/convention/src/main/kotlin/DaggerConventionPlugin.kt)

Phase: 2/6. Metro build convention; retain Dagger KSP only until last compiled consumer.

Framework types: Build/generated-code consumer; see sites.

```text
23: class DaggerConventionPlugin : Plugin<Project> {
```

### D015 — [build-logic/convention/src/main/kotlin/RootPlugin.kt](../../build-logic/convention/src/main/kotlin/RootPlugin.kt)

Phase: 2/6. Keep Gradle service javax injection; outside app DI.

Framework types: javax.inject.Inject

```text
25: @get:Inject abstract val buildFeatures: BuildFeatures
```

### D016 — [build-logic/convention/src/main/kotlin/com/google/samples/apps/nowinandroid/Badging.kt](../../build-logic/convention/src/main/kotlin/com/google/samples/apps/nowinandroid/Badging.kt)

Phase: 2/6. Keep Gradle service javax injection; outside app DI.

Framework types: javax.inject.Inject

```text
57: @get:Inject
```

### D017 — [core/analytics/src/demo/kotlin/com/google/samples/apps/nowinandroid/core/analytics/AnalyticsModule.kt](../../core/analytics/src/demo/kotlin/com/google/samples/apps/nowinandroid/core/analytics/AnalyticsModule.kt)

Phase: 4. Native BindingContainer/Binds receiver declaration/Provides; preserve visibility, flavor selection and scope.

Framework types: dagger.Binds, dagger.Module

```text
22: @Module
24: @Binds
28: @Module(includes = [AnalyticsModule::class])
```

### D018 — [core/analytics/src/main/kotlin/com/google/samples/apps/nowinandroid/core/analytics/StubAnalyticsHelper.kt](../../core/analytics/src/main/kotlin/com/google/samples/apps/nowinandroid/core/analytics/StubAnalyticsHelper.kt)

Phase: 4. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject, javax.inject.Singleton

```text
29: @Singleton
30: internal class StubAnalyticsHelper @Inject constructor() : AnalyticsHelper {
```

### D019 — [core/analytics/src/prod/kotlin/com/google/samples/apps/nowinandroid/core/analytics/AnalyticsModule.kt](../../core/analytics/src/prod/kotlin/com/google/samples/apps/nowinandroid/core/analytics/AnalyticsModule.kt)

Phase: 4. Native BindingContainer/Binds receiver declaration/Provides; preserve visibility, flavor selection and scope.

Framework types: dagger.Binds, dagger.Module, dagger.Provides, javax.inject.Singleton

```text
27: @Module
29: @Binds
33: @Provides
34: @Singleton
39: @Module(includes = [AnalyticsModule::class])
```

### D020 — [core/analytics/src/prod/kotlin/com/google/samples/apps/nowinandroid/core/analytics/FirebaseAnalyticsHelper.kt](../../core/analytics/src/prod/kotlin/com/google/samples/apps/nowinandroid/core/analytics/FirebaseAnalyticsHelper.kt)

Phase: 4. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject

```text
26: internal class FirebaseAnalyticsHelper @Inject constructor(
```

### D021 — [core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/di/NiaApplicationContext.kt](../../core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/di/NiaApplicationContext.kt)

Phase: 4. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Qualifier

```text
5: @Qualifier
```

### D022 — [core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/network/NiaDispatchers.kt](../../core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/network/NiaDispatchers.kt)

Phase: 4. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Qualifier

```text
22: @Qualifier
```

### D023 — [core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/network/di/CoroutineScopesModule.kt](../../core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/network/di/CoroutineScopesModule.kt)

Phase: 4. Native BindingContainer/Binds receiver declaration/Provides; preserve visibility, flavor selection and scope.

Framework types: dagger.Module, dagger.Provides, javax.inject.Qualifier, javax.inject.Singleton

```text
30: @Qualifier
33: @Module
35: @Provides
36: @Singleton
```

### D024 — [core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/network/di/DispatchersModule.kt](../../core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/network/di/DispatchersModule.kt)

Phase: 4. Native BindingContainer/Binds receiver declaration/Provides; preserve visibility, flavor selection and scope.

Framework types: dagger.Module, dagger.Provides

```text
27: @Module
29: @Provides
33: @Provides
```

### D025 — [core/common/src/test/kotlin/com/google/samples/apps/nowinandroid/core/common/network/di/CommonGraphTest.kt](../../core/common/src/test/kotlin/com/google/samples/apps/nowinandroid/core/common/network/di/CommonGraphTest.kt)

Phase: 3/4. DependencyGraph/GraphExtension and native factory/bootstrap; retain graph inputs, modules and test isolation.

Framework types: dagger.BindsInstance, dagger.Component, javax.inject.Singleton

```text
38: val graph = DaggerProductionCommonComponent.create()
53: val first = DaggerTestCommonComponent.factory().create(dispatcher)
54: val second = DaggerTestCommonComponent.factory().create(dispatcher)
68: @Singleton
69: @Component(modules = [DispatchersModule::class, CoroutineScopesModule::class])
81: @Singleton
82: @Component(modules = [CoroutineScopesModule::class])
87: @Component.Factory
```

### D026 — [core/data-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/test/AlwaysOnlineNetworkMonitor.kt](../../core/data-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/test/AlwaysOnlineNetworkMonitor.kt)

Phase: 4. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject

```text
24: class AlwaysOnlineNetworkMonitor @Inject constructor() : NetworkMonitor {
```

### D027 — [core/data-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/test/DefaultZoneIdTimeZoneMonitor.kt](../../core/data-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/test/DefaultZoneIdTimeZoneMonitor.kt)

Phase: 4. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject

```text
25: class DefaultZoneIdTimeZoneMonitor @Inject constructor() : TimeZoneMonitor {
```

### D028 — [core/data-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/test/TestDataModule.kt](../../core/data-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/test/TestDataModule.kt)

Phase: 4. Native BindingContainer/Binds receiver declaration/Provides; preserve visibility, flavor selection and scope.

Framework types: dagger.Binds, dagger.Module

```text
34: @Module
36: @Binds
41: @Binds
46: @Binds
51: @Binds
56: @Binds
61: @Binds
66: @Binds
70: @Module(includes = [TestDataModule::class])
```

### D029 — [core/data-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/test/repository/FakeNewsRepository.kt](../../core/data-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/test/repository/FakeNewsRepository.kt)

Phase: 4. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject

```text
39: class FakeNewsRepository @Inject constructor(
```

### D030 — [core/data-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/test/repository/FakeRecentSearchRepository.kt](../../core/data-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/test/repository/FakeRecentSearchRepository.kt)

Phase: 4. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject

```text
28: internal class FakeRecentSearchRepository @Inject constructor() : RecentSearchRepository {
```

### D031 — [core/data-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/test/repository/FakeSearchContentsRepository.kt](../../core/data-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/test/repository/FakeSearchContentsRepository.kt)

Phase: 4. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject

```text
28: internal class FakeSearchContentsRepository @Inject constructor() : SearchContentsRepository {
```

### D032 — [core/data-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/test/repository/FakeTopicsRepository.kt](../../core/data-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/test/repository/FakeTopicsRepository.kt)

Phase: 4. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject

```text
39: internal class FakeTopicsRepository @Inject constructor(
```

### D033 — [core/data-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/test/repository/FakeUserDataRepository.kt](../../core/data-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/test/repository/FakeUserDataRepository.kt)

Phase: 4. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject

```text
33: class FakeUserDataRepository @Inject constructor(
```

### D034 — [core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/DataModule.kt](../../core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/DataModule.kt)

Phase: 4. Native BindingContainer/Binds receiver declaration/Provides; preserve visibility, flavor selection and scope.

Framework types: dagger.Binds, dagger.Module

```text
36: @Module
39: @Binds
44: @Binds
49: @Binds
54: @Binds
59: @Binds
64: @Binds
69: @Binds
```

### D035 — [core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/UserNewsResourceRepositoryModule.kt](../../core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/UserNewsResourceRepositoryModule.kt)

Phase: 4. Native BindingContainer/Binds receiver declaration/Provides; preserve visibility, flavor selection and scope.

Framework types: dagger.Binds, dagger.Module

```text
24: @Module
26: @Binds
32: @Module(includes = [UserNewsResourceRepositoryModule::class])
```

### D036 — [core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/repository/CompositeUserNewsResourceRepository.kt](../../core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/repository/CompositeUserNewsResourceRepository.kt)

Phase: 4. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject

```text
33: class CompositeUserNewsResourceRepository @Inject constructor(
```

### D037 — [core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/repository/DefaultRecentSearchRepository.kt](../../core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/repository/DefaultRecentSearchRepository.kt)

Phase: 4. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject

```text
28: internal class DefaultRecentSearchRepository @Inject constructor(
```

### D038 — [core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/repository/DefaultSearchContentsRepository.kt](../../core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/repository/DefaultSearchContentsRepository.kt)

Phase: 4. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject

```text
39: internal class DefaultSearchContentsRepository @Inject constructor(
```

### D039 — [core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/repository/OfflineFirstNewsRepository.kt](../../core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/repository/OfflineFirstNewsRepository.kt)

Phase: 4. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject

```text
48: internal class OfflineFirstNewsRepository @Inject constructor(
```

### D040 — [core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/repository/OfflineFirstTopicsRepository.kt](../../core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/repository/OfflineFirstTopicsRepository.kt)

Phase: 4. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject

```text
37: internal class OfflineFirstTopicsRepository @Inject constructor(
```

### D041 — [core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/repository/OfflineFirstUserDataRepository.kt](../../core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/repository/OfflineFirstUserDataRepository.kt)

Phase: 4. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject

```text
28: internal class OfflineFirstUserDataRepository @Inject constructor(
```

### D042 — [core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/util/ConnectivityManagerNetworkMonitor.kt](../../core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/util/ConnectivityManagerNetworkMonitor.kt)

Phase: 4. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject

```text
39: internal class ConnectivityManagerNetworkMonitor @Inject constructor(
```

### D043 — [core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/util/TimeZoneMonitor.kt](../../core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/util/TimeZoneMonitor.kt)

Phase: 4. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject, javax.inject.Singleton

```text
55: @Singleton
56: internal class TimeZoneBroadcastMonitor @Inject constructor(
```

### D044 — [core/database/src/main/kotlin/com/google/samples/apps/nowinandroid/core/database/di/DaosModule.kt](../../core/database/src/main/kotlin/com/google/samples/apps/nowinandroid/core/database/di/DaosModule.kt)

Phase: 4. Native BindingContainer/Binds receiver declaration/Provides; preserve visibility, flavor selection and scope.

Framework types: dagger.Module, dagger.Provides

```text
28: @Module
30: @Provides
35: @Provides
40: @Provides
45: @Provides
50: @Provides
```

### D045 — [core/database/src/main/kotlin/com/google/samples/apps/nowinandroid/core/database/di/DatabaseModule.kt](../../core/database/src/main/kotlin/com/google/samples/apps/nowinandroid/core/database/di/DatabaseModule.kt)

Phase: 4. Native BindingContainer/Binds receiver declaration/Provides; preserve visibility, flavor selection and scope.

Framework types: dagger.Module, dagger.Provides, javax.inject.Singleton

```text
27: @Module
29: @Provides
30: @Singleton
40: @Module(includes = [DatabaseModule::class, DaosModule::class])
```

### D046 — [core/datastore-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/datastore/test/TestDataStoreModule.kt](../../core/datastore-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/datastore/test/TestDataStoreModule.kt)

Phase: 4. Native BindingContainer/Binds receiver declaration/Provides; preserve visibility, flavor selection and scope.

Framework types: dagger.Module, dagger.Provides, javax.inject.Singleton

```text
26: @Module
28: @Provides
29: @Singleton
35: @Module(includes = [TestDataStoreModule::class])
```

### D047 — [core/datastore/src/main/kotlin/com/google/samples/apps/nowinandroid/core/datastore/NiaPreferencesDataSource.kt](../../core/datastore/src/main/kotlin/com/google/samples/apps/nowinandroid/core/datastore/NiaPreferencesDataSource.kt)

Phase: 4. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject

```text
29: class NiaPreferencesDataSource @Inject constructor(
```

### D048 — [core/datastore/src/main/kotlin/com/google/samples/apps/nowinandroid/core/datastore/UserPreferencesSerializer.kt](../../core/datastore/src/main/kotlin/com/google/samples/apps/nowinandroid/core/datastore/UserPreferencesSerializer.kt)

Phase: 4. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject

```text
29: class UserPreferencesSerializer @Inject constructor() : Serializer<UserPreferences> {
```

### D049 — [core/datastore/src/main/kotlin/com/google/samples/apps/nowinandroid/core/datastore/di/DataStoreModule.kt](../../core/datastore/src/main/kotlin/com/google/samples/apps/nowinandroid/core/datastore/di/DataStoreModule.kt)

Phase: 4. Native BindingContainer/Binds receiver declaration/Provides; preserve visibility, flavor selection and scope.

Framework types: dagger.Module, dagger.Provides, javax.inject.Singleton

```text
36: @Module
39: @Provides
40: @Singleton
```

### D050 — [core/domain/src/main/kotlin/com/google/samples/apps/nowinandroid/core/domain/GetFollowableTopicsUseCase.kt](../../core/domain/src/main/kotlin/com/google/samples/apps/nowinandroid/core/domain/GetFollowableTopicsUseCase.kt)

Phase: 4. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject

```text
31: class GetFollowableTopicsUseCase @Inject constructor(
```

### D051 — [core/domain/src/main/kotlin/com/google/samples/apps/nowinandroid/core/domain/GetRecentSearchQueriesUseCase.kt](../../core/domain/src/main/kotlin/com/google/samples/apps/nowinandroid/core/domain/GetRecentSearchQueriesUseCase.kt)

Phase: 4. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject

```text
27: class GetRecentSearchQueriesUseCase @Inject constructor(
```

### D052 — [core/domain/src/main/kotlin/com/google/samples/apps/nowinandroid/core/domain/GetSearchContentsUseCase.kt](../../core/domain/src/main/kotlin/com/google/samples/apps/nowinandroid/core/domain/GetSearchContentsUseCase.kt)

Phase: 4. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject

```text
33: class GetSearchContentsUseCase @Inject constructor(
```

### D053 — [core/network/src/demo/kotlin/com/google/samples/apps/nowinandroid/core/network/di/FlavoredNetworkModule.kt](../../core/network/src/demo/kotlin/com/google/samples/apps/nowinandroid/core/network/di/FlavoredNetworkModule.kt)

Phase: 4. Native BindingContainer/Binds receiver declaration/Provides; preserve visibility, flavor selection and scope.

Framework types: dagger.Binds, dagger.Module

```text
24: @Module
27: @Binds
```

### D054 — [core/network/src/main/kotlin/com/google/samples/apps/nowinandroid/core/network/demo/DemoNiaNetworkDataSource.kt](../../core/network/src/main/kotlin/com/google/samples/apps/nowinandroid/core/network/demo/DemoNiaNetworkDataSource.kt)

Phase: 4. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject

```text
39: class DemoNiaNetworkDataSource @Inject constructor(
```

### D055 — [core/network/src/main/kotlin/com/google/samples/apps/nowinandroid/core/network/di/NetworkModule.kt](../../core/network/src/main/kotlin/com/google/samples/apps/nowinandroid/core/network/di/NetworkModule.kt)

Phase: 4. Native BindingContainer/Binds receiver declaration/Provides; preserve visibility, flavor selection and scope.

Framework types: dagger.Module, dagger.Provides, javax.inject.Singleton

```text
35: @Module
38: @Provides
39: @Singleton
44: @Provides
45: @Singleton
50: @Provides
51: @Singleton
72: @Provides
73: @Singleton
76: okHttpCallFactory: dagger.Lazy<Call.Factory>,
94: @Module(includes = [NetworkModule::class, FlavoredNetworkModule::class])
```

### D056 — [core/network/src/main/kotlin/com/google/samples/apps/nowinandroid/core/network/retrofit/RetrofitNiaNetwork.kt](../../core/network/src/main/kotlin/com/google/samples/apps/nowinandroid/core/network/retrofit/RetrofitNiaNetwork.kt)

Phase: 4. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject, javax.inject.Singleton

```text
74: @Singleton
75: internal class RetrofitNiaNetwork @Inject constructor(
77: okhttpCallFactory: dagger.Lazy<Call.Factory>,
```

### D057 — [core/network/src/prod/kotlin/com/google/samples/apps/nowinandroid/core/network/di/FlavoredNetworkModule.kt](../../core/network/src/prod/kotlin/com/google/samples/apps/nowinandroid/core/network/di/FlavoredNetworkModule.kt)

Phase: 4. Native BindingContainer/Binds receiver declaration/Provides; preserve visibility, flavor selection and scope.

Framework types: dagger.Binds, dagger.Module

```text
24: @Module
27: @Binds
```

### D058 — [core/notifications/src/demo/kotlin/com/google/samples/apps/nowinandroid/core/notifications/NotificationsModule.kt](../../core/notifications/src/demo/kotlin/com/google/samples/apps/nowinandroid/core/notifications/NotificationsModule.kt)

Phase: 4. Native BindingContainer/Binds receiver declaration/Provides; preserve visibility, flavor selection and scope.

Framework types: dagger.Binds, dagger.Module

```text
22: @Module
24: @Binds
30: @Module(includes = [NotificationsModule::class])
```

### D059 — [core/notifications/src/main/kotlin/com/google/samples/apps/nowinandroid/core/notifications/NoOpNotifier.kt](../../core/notifications/src/main/kotlin/com/google/samples/apps/nowinandroid/core/notifications/NoOpNotifier.kt)

Phase: 4. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject

```text
25: internal class NoOpNotifier @Inject constructor() : Notifier {
```

### D060 — [core/notifications/src/main/kotlin/com/google/samples/apps/nowinandroid/core/notifications/SystemTrayNotifier.kt](../../core/notifications/src/main/kotlin/com/google/samples/apps/nowinandroid/core/notifications/SystemTrayNotifier.kt)

Phase: 4. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject, javax.inject.Singleton

```text
55: @Singleton
56: internal class SystemTrayNotifier @Inject constructor(
```

### D061 — [core/notifications/src/prod/kotlin/com/google/samples/apps/nowinandroid/core/notifications/NotificationsModule.kt](../../core/notifications/src/prod/kotlin/com/google/samples/apps/nowinandroid/core/notifications/NotificationsModule.kt)

Phase: 4. Native BindingContainer/Binds receiver declaration/Provides; preserve visibility, flavor selection and scope.

Framework types: dagger.Binds, dagger.Module

```text
22: @Module
24: @Binds
30: @Module(includes = [NotificationsModule::class])
```

### D062 — [core/testing/src/main/kotlin/com/google/samples/apps/nowinandroid/core/testing/di/TestDispatcherModule.kt](../../core/testing/src/main/kotlin/com/google/samples/apps/nowinandroid/core/testing/di/TestDispatcherModule.kt)

Phase: 4. Native BindingContainer/Binds receiver declaration/Provides; preserve visibility, flavor selection and scope.

Framework types: dagger.Module, dagger.Provides, javax.inject.Singleton

```text
25: @Module
27: @Provides
28: @Singleton
```

### D063 — [core/testing/src/main/kotlin/com/google/samples/apps/nowinandroid/core/testing/di/TestDispatchersModule.kt](../../core/testing/src/main/kotlin/com/google/samples/apps/nowinandroid/core/testing/di/TestDispatchersModule.kt)

Phase: 4. Native BindingContainer/Binds receiver declaration/Provides; preserve visibility, flavor selection and scope.

Framework types: dagger.Module, dagger.Provides

```text
27: @Module
29: @Provides
33: @Provides
40: @Module(includes = [TestDispatchersModule::class, TestDispatcherModule::class])
```

### D064 — [feature/bookmarks/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/bookmarks/impl/BookmarksViewModel.kt](../../feature/bookmarks/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/bookmarks/impl/BookmarksViewModel.kt)

Phase: 3/5. Native Inject or AssistedInject/AssistedFactory; preserve arguments and store/worker ownership.

Framework types: javax.inject.Inject

```text
37: class BookmarksViewModel @Inject constructor(
```

### D065 — [feature/bookmarks/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/bookmarks/impl/BookmarksViewModelModule.kt](../../feature/bookmarks/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/bookmarks/impl/BookmarksViewModelModule.kt)

Phase: 3/5. Native binding container/map key; defer VM creation, migrate Class/KClass producers and consumer together.

Framework types: dagger.Module, dagger.Provides, dagger.multibindings.ClassKey, dagger.multibindings.IntoMap, javax.inject.Provider

```text
10: @Module
12: @Provides
13: @IntoMap
14: @ClassKey(BookmarksViewModel::class)
```

### D066 — [feature/foryou/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/foryou/impl/ForYouViewModel.kt](../../feature/foryou/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/foryou/impl/ForYouViewModel.kt)

Phase: 3/5. Native Inject or AssistedInject/AssistedFactory; preserve arguments and store/worker ownership.

Framework types: dagger.assisted.Assisted, dagger.assisted.AssistedFactory, dagger.assisted.AssistedInject

```text
46: class ForYouViewModel @AssistedInject constructor(
47: @Assisted private val savedStateHandle: SavedStateHandle,
53: @Assisted private val key: ForYouNavKey,
151: @AssistedFactory
```

### D067 — [feature/foryou/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/foryou/impl/ForYouViewModelModule.kt](../../feature/foryou/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/foryou/impl/ForYouViewModelModule.kt)

Phase: 3/5. Native binding container/map key; defer VM creation, migrate Class/KClass producers and consumer together.

Framework types: dagger.Module, dagger.Provides, dagger.multibindings.ClassKey, dagger.multibindings.IntoMap

```text
12: @Module
14: @Provides
15: @IntoMap
16: @ClassKey(ForYouViewModel::class)
```

### D068 — [feature/interests/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/interests/impl/InterestsViewModel.kt](../../feature/interests/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/interests/impl/InterestsViewModel.kt)

Phase: 3/5. Native Inject or AssistedInject/AssistedFactory; preserve arguments and store/worker ownership.

Framework types: dagger.assisted.Assisted, dagger.assisted.AssistedFactory, dagger.assisted.AssistedInject

```text
36: class InterestsViewModel @AssistedInject constructor(
37: @Assisted private val savedStateHandle: SavedStateHandle,
41: @Assisted val key: InterestsNavKey,
76: @AssistedFactory
```

### D069 — [feature/interests/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/interests/impl/InterestsViewModelModule.kt](../../feature/interests/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/interests/impl/InterestsViewModelModule.kt)

Phase: 3/5. Native binding container/map key; defer VM creation, migrate Class/KClass producers and consumer together.

Framework types: dagger.Module, dagger.Provides, dagger.multibindings.ClassKey, dagger.multibindings.IntoMap

```text
12: @Module
14: @Provides
15: @IntoMap
16: @ClassKey(InterestsViewModel::class)
```

### D070 — [feature/search/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/search/impl/SearchViewModel.kt](../../feature/search/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/search/impl/SearchViewModel.kt)

Phase: 3/5. Native Inject or AssistedInject/AssistedFactory; preserve arguments and store/worker ownership.

Framework types: dagger.assisted.Assisted, dagger.assisted.AssistedFactory, dagger.assisted.AssistedInject

```text
43: class SearchViewModel @AssistedInject constructor(
49: @Assisted private val savedStateHandle: SavedStateHandle,
136: @AssistedFactory
```

### D071 — [feature/search/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/search/impl/SearchViewModelModule.kt](../../feature/search/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/search/impl/SearchViewModelModule.kt)

Phase: 3/5. Native binding container/map key; defer VM creation, migrate Class/KClass producers and consumer together.

Framework types: dagger.Module, dagger.Provides, dagger.multibindings.ClassKey, dagger.multibindings.IntoMap

```text
10: @Module
12: @Provides
13: @IntoMap
14: @ClassKey(SearchViewModel::class)
```

### D072 — [feature/settings/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/settings/impl/SettingsViewModel.kt](../../feature/settings/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/settings/impl/SettingsViewModel.kt)

Phase: 3/5. Native Inject or AssistedInject/AssistedFactory; preserve arguments and store/worker ownership.

Framework types: javax.inject.Inject

```text
34: class SettingsViewModel @Inject constructor(
```

### D073 — [feature/settings/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/settings/impl/SettingsViewModelModule.kt](../../feature/settings/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/settings/impl/SettingsViewModelModule.kt)

Phase: 3/5. Native binding container/map key; defer VM creation, migrate Class/KClass producers and consumer together.

Framework types: dagger.Module, dagger.Provides, dagger.multibindings.ClassKey, dagger.multibindings.IntoMap, javax.inject.Provider

```text
10: @Module
12: @Provides
13: @IntoMap
14: @ClassKey(SettingsViewModel::class)
```

### D074 — [feature/topic/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/topic/impl/TopicViewModel.kt](../../feature/topic/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/topic/impl/TopicViewModel.kt)

Phase: 3/5. Native Inject or AssistedInject/AssistedFactory; preserve arguments and store/worker ownership.

Framework types: dagger.assisted.Assisted, dagger.assisted.AssistedFactory, dagger.assisted.AssistedInject

```text
41: class TopicViewModel @AssistedInject constructor(
45: @Assisted val topicId: String,
87: @AssistedFactory
```

### D075 — [feature/topic/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/topic/impl/TopicViewModelModule.kt](../../feature/topic/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/topic/impl/TopicViewModelModule.kt)

Phase: 3/5. Native binding container/map key; defer VM creation, migrate Class/KClass producers and consumer together.

Framework types: dagger.Module, dagger.Provides, dagger.multibindings.ClassKey, dagger.multibindings.IntoMap

```text
10: @Module
12: @Provides
13: @IntoMap
14: @ClassKey(TopicViewModel::class)
```

### D076 — [sync/sync-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/sync/test/NeverSyncingSyncManager.kt](../../sync/sync-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/sync/test/NeverSyncingSyncManager.kt)

Phase: 4. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject

```text
24: internal class NeverSyncingSyncManager @Inject constructor() : SyncManager {
```

### D077 — [sync/sync-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/sync/test/TestSyncModule.kt](../../sync/sync-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/sync/test/TestSyncModule.kt)

Phase: 4. Native BindingContainer/Binds receiver declaration/Provides; preserve visibility, flavor selection and scope.

Framework types: dagger.Binds, dagger.Module

```text
25: @Module
27: @Binds
32: @Binds
38: @Module(includes = [TestSyncModule::class])
```

### D078 — [sync/work/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/sync/workers/SyncWorkerTest.kt](../../sync/work/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/sync/workers/SyncWorkerTest.kt)

Phase: 3/5. Native graph bootstrap in existing assertions; preserve test behavior.

Framework types: Build/generated-code consumer; see sites.

```text
40: application.syncGraph = DaggerTestSyncComponent.factory().create(application)
```

### D079 — [sync/work/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/sync/workers/TestSyncComponent.kt](../../sync/work/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/sync/workers/TestSyncComponent.kt)

Phase: 3/5. DependencyGraph/GraphExtension and native factory/bootstrap; retain graph inputs, modules and test isolation.

Framework types: dagger.BindsInstance, dagger.Component, javax.inject.Singleton

```text
18: @Singleton
19: @Component(
32: @Component.Factory
```

### D080 — [sync/work/src/demo/kotlin/com/google/samples/apps/nowinandroid/sync/di/SyncModule.kt](../../sync/work/src/demo/kotlin/com/google/samples/apps/nowinandroid/sync/di/SyncModule.kt)

Phase: 3/5. Native BindingContainer/Binds receiver declaration/Provides; preserve visibility, flavor selection and scope.

Framework types: dagger.Binds, dagger.Module

```text
26: @Module
28: @Binds
33: @Binds
```

### D081 — [sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/di/SyncWorkerModule.kt](../../sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/di/SyncWorkerModule.kt)

Phase: 3/5. Native BindingContainer/Binds receiver declaration/Provides; preserve visibility, flavor selection and scope.

Framework types: dagger.Binds, dagger.Module

```text
8: @Module
10: @Binds
```

### D082 — [sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/status/StubSyncSubscriber.kt](../../sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/status/StubSyncSubscriber.kt)

Phase: 3/5. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject

```text
27: class StubSyncSubscriber @Inject constructor() : SyncSubscriber {
```

### D083 — [sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/status/WorkManagerSyncManager.kt](../../sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/status/WorkManagerSyncManager.kt)

Phase: 3/5. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject

```text
36: internal class WorkManagerSyncManager @Inject constructor(
```

### D084 — [sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/NiaWorkerFactory.kt](../../sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/NiaWorkerFactory.kt)

Phase: 3/5. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject

```text
9: class NiaWorkerFactory @Inject internal constructor(
```

### D085 — [sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/SyncWorker.kt](../../sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/SyncWorker.kt)

Phase: 3/5. Native Inject or AssistedInject/AssistedFactory; preserve arguments and store/worker ownership.

Framework types: dagger.assisted.Assisted, dagger.assisted.AssistedFactory, dagger.assisted.AssistedInject

```text
50: internal class SyncWorker @AssistedInject constructor(
51: @Assisted private val appContext: Context,
52: @Assisted workerParams: WorkerParameters,
95: @AssistedFactory
```

### D086 — [sync/work/src/prod/kotlin/com/google/samples/apps/nowinandroid/sync/di/SyncModule.kt](../../sync/work/src/prod/kotlin/com/google/samples/apps/nowinandroid/sync/di/SyncModule.kt)

Phase: 3/5. Native BindingContainer/Binds receiver declaration/Provides; preserve visibility, flavor selection and scope.

Framework types: dagger.Binds, dagger.Module, dagger.Provides, javax.inject.Singleton

```text
31: @Module
33: @Binds
38: @Binds
44: @Provides
45: @Singleton
```

### D087 — [sync/work/src/prod/kotlin/com/google/samples/apps/nowinandroid/sync/status/FirebaseSyncSubscriber.kt](../../sync/work/src/prod/kotlin/com/google/samples/apps/nowinandroid/sync/status/FirebaseSyncSubscriber.kt)

Phase: 3/5. Native injection/qualifier/scope/provider types; preserve construction and lifetime.

Framework types: javax.inject.Inject

```text
27: internal class FirebaseSyncSubscriber @Inject constructor(
```

## Additional integration sites without Dagger imports

ApplicationGraph/Owner and SyncGraph/Owner: retain typed contracts through cutover. NiaViewModelFactory and owner/saved-state tests: preserve Class-key lookup until coordinated KClass change. TestAppGraphRule: graph installed before Activity and scope cancelled last. SyncInitializer/WorkHelpers/DelegatingWorker: preserve SyncWorkName, KEEP, connected constraint, expedited fallback and RouterWorkerDelegateClassName. SyncNotificationsService: graph lookup before superclass onCreate, sender filter and requestSync. AppTestRunner/SyncTestRunner and test applications: install test graphs before launch. Manifests keep framework class names and initialization. These are required cross-file integration, not extra annotation matches.

Build integration is enumerated separately in dependency-audit.md and the module matrix, including the 38 fully read Gradle scripts and catalog. Two Gradle files using javax injection (RootPlugin and Badging) remain legitimate Gradle API consumers.

## Phase 2 inventory additions

Phase 1 IDs/counts above are preserved as the baseline. New files:

| ID | File | Ownership / cleanup |
|---|---|---|
| D088 | build-logic/convention/src/main/kotlin/MetroConventionPlugin.kt | Permanent plugin-ID convention; root apply-false supplies classpath |
| D089 | core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/network/di/MetroDispatchersGraph.kt | T06 unscoped Metro dispatcher pilot; retire standalone bridge in Phase 3/4 |
| D090 | core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/network/di/LegacyDispatchersModule.kt | T03/T06 legacy Dagger providers; native replacement Phase 4 |

Existing DispatchersModule now forwards into the Metro pilot; CommonGraphTest adds direct Metro qualifier and Dagger graph scope-isolation checks. Existing roots/factories remain Dagger-owned. Build integration and resolved runtime deltas are in the dependency audit and [Phase 2 report](../reports/Phase2_migration.report.md).

## Phase 3 update

Existing IDs retained; no new production Kotlin files. AppComponent, ActivityComponent, TestAppComponent, ProductionCommonComponent, TestCommonComponent and TestSyncComponent now use DependencyGraph/GraphExtension factories. NiaApplication, TestNiaApplication, AppGraphTest, CommonGraphTest and SyncWorkerTest use createGraph/createGraphFactory. AppInfrastructureModule no longer declares a Dagger subcomponent. Source audit finds no Component/Subcomponent declarations or generated Dagger bootstrap calls. DaggerConventionPlugin remains intentionally.

Metro/interop is newly applied to app, sync:work, core:database, core:datastore, core:network, core:analytics, core:datastore-test and core:testing. Legacy providers/constructors/assisted types remain foreign; plugin application is not native annotation conversion. No T09 JVM-name bridge remains. AppGraphTest adds real Activity child construction. New D091: app/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/di/ActivityGraphTest.kt verifies real Activity recreation retains the application graph and ViewModelStore. The full-Activity Robolectric recreation attempt stalled and was moved to instrumentation; it is not claimed as a local pass.

See [Phase 3 report](../reports/Phase3_migration.report.md).

## Phase 4 update

Stable baseline IDs retained. D089 MetroDispatchersGraph.kt and D090 LegacyDispatchersModule.kt deleted; public DispatchersModule now provides Dispatchers.IO/Default directly as a native BindingContainer. CommonGraphTest checks native qualified outputs and graph-local scopes. Shared Module/Includes/Binds/Provides/Inject/qualifier/scope sites and two shared dagger.Lazy sites converted; no new production Kotlin files. Core Kotlin source search now has no dagger.* or javax.inject references. AppInfrastructureModule and application/test roots receive necessary native-container/AppScope integration edits. SyncWorkerModule, NiaWorkerFactory and SyncWorker remain foreign Phase 5 sites; native shared conversion is not complete project-wide Dagger removal.

See [Phase 4 report](../reports/Phase4_migration.report.md).
