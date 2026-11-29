# Phase 5 migration report

## Status and baseline

- Baseline: `45f957f6d27f3994d3d2d3c5f0308f272698c6d8`, branch `experiment/pure-dagger`, aligned with origin. The existing user formatting change in the Phase 4 report is preserved.
- Implementation: explicit production application/Activity graphs, worker graph access and separate test graphs are in place. Temporary Hilt adapters and the helper Activity/module wiring are removed.
- Builds: demoDebug and prodDebug app assemblies, both app/sync test APKs and app local tests passed in shell-29; that invocation exited 1 only for formatting issues, subsequently corrected.
- Broader local regression: all requested tasks passed except the same three historically failing ForYou test names. Catalog and benchmark assemblies and final Spotless checks passed. API 31 navigation and delegated-sync tests, app screenshot verification and both dependency-guard checks passed.
- Manual verification: **seven journeys passed, user-confirmed; production messaging skipped at the user's explicit direction**. The user reports the app works exactly as before with no observable changes. Phase 5 is complete within the agreed scope; messaging delivery remains unverified.
- No commit/push performed. Phases 6–7 have not started. Shared unused Hilt catalog declarations remain for Phase 7 approval.

## Assigned scope and final graph

Assigned modules (11 at discovery): app, app-nia-catalog, benchmarks, core:data-test, core:datastore-test, core:testing, core:ui, sync:work, sync:sync-test, ui-test-hilt-manifest and build-logic:convention. Catalog, benchmarks and core:ui require verification rather than DI source changes. Necessary cleanup also touches core:data's earlier adapters and root configuration. The retired helper module is removed from settings and all source consumers.

| Responsibility | Explicit owner/composition |
| --- | --- |
| Process dependencies | NiaApplication lazily owns one Singleton AppComponent and injects its fields before sync/logger use. |
| Activity dependencies | A new ActivityComponent is created for each MainActivity, binds that Activity and includes JankStatsModule. Injection occurs before super.onCreate/field use. The parent does not retain the child. |
| ViewModels | AppViewModelsModule includes the six feature creator modules and adds MainActivityViewModel. AndroidX ViewModelProvider still owns instances; the Activity delegate receives NiaViewModelFactory explicitly. |
| Worker lookup | SyncGraphOwner exposes the graph's WorkerFactory to the unchanged DelegatingWorker wrapper. NiaWorkerFactory dispatches SyncWorker through its Dagger assisted factory and returns null for unknown worker types. |
| Production messaging | SyncNotificationsService resolves SyncManager through the application graph before super.onCreate, preserving callback readiness and the original sender filter. |
| App tests | TestAppComponent selects fake data/store/dispatcher/sync modules instead of their production counterparts. The outer TestAppGraphRule installs a fresh graph before Activity launch and cancels its application scope after Activity teardown. |
| Sync test | A dedicated test application/component supplies fake data, in-memory preferences and test dispatchers; WorkManager exercises the real DelegatingWorker/factory/SyncWorker path. |

### Decisions and behavior preservation

1. **Separate graph compositions, one active root.** AppInfrastructureModule shares analytics, network, database, notifications, user-news, application scope, ViewModel modules and Activity subcomponent declarations. Production and test components select different data/store/dispatcher/sync binding sets. No production and fake bindings are installed together; test graphs do not invoke production application startup.
2. **Existing scopes and laziness retained.** No blanket Singleton annotations were added to repositories or ViewModels. JankStats remains lazily constructed for its Activity; the existing ImageLoader/HTTP lazy construction remains. The new ActivityScope marks the child lifetime without moving Activity objects into application scope.
3. **Application context and initialization.** AppComponent binds the existing NiaApplication as the project-qualified Context. The remaining sync consumer now uses NiaApplicationContext. The graph can be reached lazily by framework startup; application field injection precedes Sync.initialize and profile logging.
4. **Persisted work compatibility.** DelegatingWorker and SyncWorker class/package identities, RouterWorkerDelegateClassName, SyncWorkName, KEEP scheduling, request constraints, expedited fallback, foreground-info delegation and worker success/retry logic are unchanged. WorkManager's existing initializer/configuration architecture is retained.
5. **Ordinary test modules with public facades.** Four TestInstallIn replacements and the installed test dispatcher module now use ordinary Dagger modules, with explicit facade includes preserving internal implementations. Test graph controls and screen dependencies use the same graph-local preferences store. A new AppGraphTest verifies storage sharing within a graph and isolation between graphs.
6. **Shared app test sources.** TestAppComponent, TestNiaApplication and TestAppGraphRule live in src/testShared/kotlin, registered as Kotlin source roots for local and instrumentation tests. AppTestRunner/SyncTestRunner explicitly select their test applications through the reusable runner base; no Hilt application remains.
7. **Plain render hosts.** Three app screenshot suites use ComponentActivity and an explicit LocalNiaViewModelFactory override. Their assertions, screen-size configurations and screenshot paths are retained. The state-only app test uses plain Application. The dedicated Hilt helper Activity is no longer needed.
8. **Meaningful worker assertion.** SyncWorkerTest now uses targetContext and the explicit graph, and waits for SUCCEEDED through WorkManager instead of only asserting a transient RUNNING state. Its dependencies are deterministic fakes; this does not demonstrate live backend delivery or a forced retry.
9. **Copyright and editing.** New Kotlin files omit AOSP attribution; existing headers are preserved. Source/content edits used IDE-buffer tools. The obsolete read/verified files were deleted via the Studio shell because no file-deletion tool is exposed. No screenshot baselines were generated.

Design references: [Dagger component testing](https://dagger.dev/dev-guide/testing), [subcomponents and lifetimes](https://dagger.dev/dev-guide/subcomponents.html), [Android application/Activity injection](https://developer.android.com/training/dependency-injection/dagger-android). Shared Kotlin root registration follows [AGP built-in Kotlin source-set guidance](https://developer.android.com/build/migrate-to-built-in-kotlin). These references support the design; the project-specific graph split is this migration's implementation.

## Files affected

### Created

- [app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/AppInfrastructureModule.kt](/Users/dru/gitbase/nowinandroid/app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/AppInfrastructureModule.kt)
- [sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/NiaWorkerFactory.kt](/Users/dru/gitbase/nowinandroid/sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/NiaWorkerFactory.kt)
- [app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/ActivityComponent.kt](/Users/dru/gitbase/nowinandroid/app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/ActivityComponent.kt)
- [sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/di/SyncGraph.kt](/Users/dru/gitbase/nowinandroid/sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/di/SyncGraph.kt)
- [app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/AppViewModelsModule.kt](/Users/dru/gitbase/nowinandroid/app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/AppViewModelsModule.kt)
- [app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/AppComponent.kt](/Users/dru/gitbase/nowinandroid/app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/AppComponent.kt)
- [app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/ApplicationGraph.kt](/Users/dru/gitbase/nowinandroid/app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/ApplicationGraph.kt)
- [sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/di/SyncWorkerModule.kt](/Users/dru/gitbase/nowinandroid/sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/di/SyncWorkerModule.kt)
- [app/src/testShared/kotlin/com/google/samples/apps/nowinandroid/di/TestAppComponent.kt](/Users/dru/gitbase/nowinandroid/app/src/testShared/kotlin/com/google/samples/apps/nowinandroid/di/TestAppComponent.kt)
- [app/src/testShared/kotlin/com/google/samples/apps/nowinandroid/di/TestNiaApplication.kt](/Users/dru/gitbase/nowinandroid/app/src/testShared/kotlin/com/google/samples/apps/nowinandroid/di/TestNiaApplication.kt)
- [app/src/testShared/kotlin/com/google/samples/apps/nowinandroid/di/TestAppGraphRule.kt](/Users/dru/gitbase/nowinandroid/app/src/testShared/kotlin/com/google/samples/apps/nowinandroid/di/TestAppGraphRule.kt)
- [app/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/di/AppTestRunner.kt](/Users/dru/gitbase/nowinandroid/app/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/di/AppTestRunner.kt)
- [sync/work/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/sync/workers/SyncTestApplication.kt](/Users/dru/gitbase/nowinandroid/sync/work/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/sync/workers/SyncTestApplication.kt)
- [sync/work/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/sync/workers/TestSyncComponent.kt](/Users/dru/gitbase/nowinandroid/sync/work/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/sync/workers/TestSyncComponent.kt)
- [sync/work/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/sync/workers/SyncTestRunner.kt](/Users/dru/gitbase/nowinandroid/sync/work/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/sync/workers/SyncTestRunner.kt)
- [app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/di/AppGraphTest.kt](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/di/AppGraphTest.kt)

### Modified

- [app/dependencies/prodReleaseRuntimeClasspath.txt](/Users/dru/gitbase/nowinandroid/app/dependencies/prodReleaseRuntimeClasspath.txt)
- [app-nia-catalog/dependencies/releaseRuntimeClasspath.txt](/Users/dru/gitbase/nowinandroid/app-nia-catalog/dependencies/releaseRuntimeClasspath.txt)
- [app/src/main/kotlin/com/google/samples/apps/nowinandroid/NiaApplication.kt](/Users/dru/gitbase/nowinandroid/app/src/main/kotlin/com/google/samples/apps/nowinandroid/NiaApplication.kt)
- [app/src/main/kotlin/com/google/samples/apps/nowinandroid/MainActivityViewModel.kt](/Users/dru/gitbase/nowinandroid/app/src/main/kotlin/com/google/samples/apps/nowinandroid/MainActivityViewModel.kt)
- [app/src/main/kotlin/com/google/samples/apps/nowinandroid/MainActivity.kt](/Users/dru/gitbase/nowinandroid/app/src/main/kotlin/com/google/samples/apps/nowinandroid/MainActivity.kt)
- [sync/work/src/prod/kotlin/com/google/samples/apps/nowinandroid/sync/services/SyncNotificationsService.kt](/Users/dru/gitbase/nowinandroid/sync/work/src/prod/kotlin/com/google/samples/apps/nowinandroid/sync/services/SyncNotificationsService.kt)
- [sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/SyncWorker.kt](/Users/dru/gitbase/nowinandroid/sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/SyncWorker.kt)
- [app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/JankStatsModule.kt](/Users/dru/gitbase/nowinandroid/app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/JankStatsModule.kt)
- [sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/status/WorkManagerSyncManager.kt](/Users/dru/gitbase/nowinandroid/sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/status/WorkManagerSyncManager.kt)
- [core/datastore-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/datastore/test/TestDataStoreModule.kt](/Users/dru/gitbase/nowinandroid/core/datastore-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/datastore/test/TestDataStoreModule.kt)
- [sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/DelegatingWorker.kt](/Users/dru/gitbase/nowinandroid/sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/DelegatingWorker.kt)
- [core/testing/src/main/kotlin/com/google/samples/apps/nowinandroid/core/testing/di/TestDispatchersModule.kt](/Users/dru/gitbase/nowinandroid/core/testing/src/main/kotlin/com/google/samples/apps/nowinandroid/core/testing/di/TestDispatchersModule.kt)
- [sync/work/src/prod/kotlin/com/google/samples/apps/nowinandroid/sync/di/SyncModule.kt](/Users/dru/gitbase/nowinandroid/sync/work/src/prod/kotlin/com/google/samples/apps/nowinandroid/sync/di/SyncModule.kt)
- [sync/sync-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/sync/test/TestSyncModule.kt](/Users/dru/gitbase/nowinandroid/sync/sync-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/sync/test/TestSyncModule.kt)
- [core/testing/src/main/kotlin/com/google/samples/apps/nowinandroid/core/testing/di/TestDispatcherModule.kt](/Users/dru/gitbase/nowinandroid/core/testing/src/main/kotlin/com/google/samples/apps/nowinandroid/core/testing/di/TestDispatcherModule.kt)
- [core/testing/src/main/kotlin/com/google/samples/apps/nowinandroid/core/testing/NiaTestRunner.kt](/Users/dru/gitbase/nowinandroid/core/testing/src/main/kotlin/com/google/samples/apps/nowinandroid/core/testing/NiaTestRunner.kt)
- [sync/work/src/demo/kotlin/com/google/samples/apps/nowinandroid/sync/di/SyncModule.kt](/Users/dru/gitbase/nowinandroid/sync/work/src/demo/kotlin/com/google/samples/apps/nowinandroid/sync/di/SyncModule.kt)
- [core/data-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/test/TestDataModule.kt](/Users/dru/gitbase/nowinandroid/core/data-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/test/TestDataModule.kt)
- [core/data/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/data/build.gradle.kts)
- [core/data-test/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/data-test/build.gradle.kts)
- [app/build.gradle.kts](/Users/dru/gitbase/nowinandroid/app/build.gradle.kts)
- [core/datastore-test/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/datastore-test/build.gradle.kts)
- [core/testing/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/testing/build.gradle.kts)
- [sync/work/build.gradle.kts](/Users/dru/gitbase/nowinandroid/sync/work/build.gradle.kts)
- [sync/sync-test/build.gradle.kts](/Users/dru/gitbase/nowinandroid/sync/sync-test/build.gradle.kts)
- [build.gradle.kts](/Users/dru/gitbase/nowinandroid/build.gradle.kts)
- [build-logic/convention/build.gradle.kts](/Users/dru/gitbase/nowinandroid/build-logic/convention/build.gradle.kts)
- [settings.gradle.kts](/Users/dru/gitbase/nowinandroid/settings.gradle.kts)
- [app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/NiaAppScreenSizesScreenshotTests.kt](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/NiaAppScreenSizesScreenshotTests.kt)
- [app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/SnackbarScreenshotTests.kt](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/SnackbarScreenshotTests.kt)
- [app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/SnackbarInsetsScreenshotTests.kt](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/SnackbarInsetsScreenshotTests.kt)
- [app/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/ui/NavigationTest.kt](/Users/dru/gitbase/nowinandroid/app/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/ui/NavigationTest.kt)
- [app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/NiaAppStateTest.kt](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/NiaAppStateTest.kt)
- [sync/work/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/sync/workers/SyncWorkerTest.kt](/Users/dru/gitbase/nowinandroid/sync/work/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/sync/workers/SyncWorkerTest.kt)
- [build-logic/convention/src/main/kotlin/com/google/samples/apps/nowinandroid/Jacoco.kt](/Users/dru/gitbase/nowinandroid/build-logic/convention/src/main/kotlin/com/google/samples/apps/nowinandroid/Jacoco.kt)
- [AGENTS.md](/Users/dru/gitbase/nowinandroid/AGENTS.md)
- [AGENT.md](/Users/dru/gitbase/nowinandroid/AGENT.md)
- [.google/packaging.yaml](/Users/dru/gitbase/nowinandroid/.google/packaging.yaml)
- [README.md](/Users/dru/gitbase/nowinandroid/README.md)

AGENT.md reflects the same architecture update as AGENTS.md; its attempted independent edit hit the IDE's concurrency guard, and rereading showed the updated content already present. No safety check was bypassed.

### Deleted

- `core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/ApplicationContextHiltModule.kt`
- `core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/CoroutineScopesHiltModule.kt`
- `core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/DataHiltModule.kt`
- `core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/DataStoreHiltModule.kt`
- `core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/DispatchersHiltModule.kt`
- `core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/SharedBindingsHiltModule.kt`
- `app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/FeatureViewModelsHiltModule.kt`
- `build-logic/convention/src/main/kotlin/HiltConventionPlugin.kt`
- `ui-test-hilt-manifest/src/main/kotlin/com/google/samples/apps/nowinandroid/uitesthiltmanifest/HiltComponentActivity.kt`
- `ui-test-hilt-manifest/src/main/AndroidManifest.xml`
- `ui-test-hilt-manifest/build.gradle.kts`
- `ui-test-hilt-manifest/README.md`

Migration records: this report, PLAN.md and discovery status/retention records. Original discovery counts and source locations remain historical. The user's Phase 4 report formatting is unrelated and preserved.

## Dependency and configuration changes

- Remaining Hilt module conventions switch to nowinandroid.dagger. App and sync test source sets explicitly configure dagger-compiler with KSP. Room and other KSP processing remain.
- Removed Hilt runtime/testing/WorkManager integrations and processors from module consumers, root plugin application, project convention registration/class and obsolete Jacoco filters.
- Removed helper-module inclusion and app dependency; datastore-test no longer depends on core:data merely to name an adapter. Core:data's temporary missing-InstallIn processor flag is gone.
- Explicit component compilation requires graph types on the root classpath: app declares core:navigation/core:domain, metrics, OkHttp and production Firebase Messaging; sync's test graph declares JSON/Coil/OkHttp and its selected test modules. These are existing pinned libraries, not version upgrades.
- Sync exposes WorkManager as API because SyncGraph publicly exposes WorkerFactory. Core:testing exposes the test runner dependency because its reusable runner inherits AndroidJUnitRunner. Core:data explicitly declares AndroidX Core after removal of the Hilt-transitive dependency.
- Architecture/testing documentation and packaging metadata now reflect plain Dagger.
- Version-catalog Hilt library/plugin aliases and version keys are deliberately retained, unused, for the planned Phase 7 review/approval. They must not be confused with active runtime dependencies.

## Automated verification

### Compilation and app local verification

```text
./gradlew :app:assembleDemoDebug :app:assembleProdDebug :app:testDemoDebugUnitTest :sync:work:assembleDemoDebugAndroidTest :app:assembleDemoDebugAndroidTest spotlessCheck --continue --console=plain
```

Shell-29: both app flavors, app/sync test APKs and app local tests passed, including the new graph-isolation test. Exit 1 solely for five Spotless checks (four extra EOF blank lines and a missing separator before an annotated provision method). These were fixed using IDE edits.

Earlier attempts are not passes: shell-25 exposed the missing AndroidX Core dependency and was stopped; shell-26/27 exposed explicit component classpath requirements (WorkerFactory, JSON, OkHttp, domain and production Messaging types). Shell-26 also logged a Kotlin daemon-session failure/fallback. Shell-28 compiled production graphs and sync test APK but showed the shared app Kotlin directory registered in the Java source set; this was corrected to AndroidSourceSet.kotlin. No dependency versions were changed and no assertions were weakened to make compilation pass.

### Broader regression and final formatting

```text
./gradlew testDemoDebugUnitTest :core:common:test :lint:test :app-nia-catalog:assembleDebug :benchmarks:assemble spotlessCheck --continue --console=plain
```

Shell-30 exited 1 after 1m 21s solely for feature:foryou:impl's three previously recorded failing test names: forYouScreenPopulatedAndLoading_dark, forYouScreenPopulatedAndLoading and forYouScreenPopulatedFeed (18 cases, 15 passed/three failed). All other requested local test tasks, core:common and lint tests, Catalog assembly, benchmark assemblies and Spotless passed. Identical pixel differences were not independently established; no baseline/assertion was changed. Benchmark builds compile/package consumers; no performance benchmark or profile-generation run is claimed.

### Device verification

Executed sequentially on the API 31 Gradle-managed Pixel 6:

```text
./gradlew :app:pixel6api31aospDemoDebugAndroidTest --console=plain
./gradlew :sync:work:pixel6api31aospDemoDebugAndroidTest --console=plain
```

Shell-31: exit 0, BUILD SUCCESSFUL in 45s; app navigation had 11 passed and one existing ignored multiple-back-stack test. Shell-32: exit 0, BUILD SUCCESSFUL in 16s; the delegated sync test passed and reached SUCCEEDED. This validates the explicit test/application/Activity factory path and the real wrapper/factory/worker integration against fakes. The earlier Android 17 AndroidX input-reflection issue remains a separately recorded testing limitation; no new skip was added.

### Normal application startup smoke test

Android Studio deployed and launched `com.google.samples.apps.nowinandroid.demo.debug` on `emulator-5554` over the existing installation. No uninstall or data clear was performed. UI inspection showed MainActivity's populated For You feed with images and the normal three top-level destinations. Recent application logs showed ImageLoader cache successes, JankStats frames and `Worker result SUCCESS` for DelegatingWorker through the production AppComponent path. No fatal application/injection crash was observed in that inspected startup window.

This is separate from tests using TestNiaApplication. Firebase logs reported invalid placeholder configuration/settings requests; Firebase configuration files were not changed, and live Firebase/backend/message delivery remains unverified. Startup frame/jank messages were not used to claim performance equivalence. The user subsequently confirmed seven manual journeys passed with no observable behavioural changes and explicitly requested skipping production messaging; see the results below.

### Dependency baselines and residue checks

```text
./gradlew :app:verifyRoborazziDemoDebug :app:dependencyGuardBaseline :app-nia-catalog:dependencyGuardBaseline --continue --console=plain
./gradlew :app:dependencyGuard :app-nia-catalog:dependencyGuard --console=plain
```

Shell-33: exit 0, BUILD SUCCESSFUL in 20s. App screenshot comparisons passed; only dependency baselines were regenerated, not screenshot images. Shell-34: exit 0, BUILD SUCCESSFUL in 1s. Both runtime baselines contain ordinary Dagger 2.59 and zero Hilt entries. The app baseline drops AndroidX Hilt integrations and Dagger Hilt runtime/lint artifacts; Catalog also drops their now-unused transitive fragment/viewpager/support entries. No version upgrades were introduced.

IDE searches: zero Hilt API matches in Kotlin, zero case-insensitive Hilt matches in Gradle scripts, and zero matches in app/src and sync. The only Kotlin text matches are two unchanged news-fixture values. Remaining workspace text is unused catalog declarations, migration history and news/fixture content. Removed helper directory names can still appear because ignored build artifacts/empty directories are retained locally; they are unregistered and not tracked source. Generated/build outputs and Git internals were not bypassed. Runtime resolution checks cover the guarded app prodRelease and Catalog release configurations, not every possible test/processor configuration.

`git diff --check` passed. IDE deletion handling had staged the removed files; only this phase's listed deletions were unstaged again, preserving their working-tree deletion and all user edits. No commit/push or unrelated index change was made.

No coverage percentage, live backend/message delivery, device-wide process-death equivalence or performance result is claimed. Known historical ForYou failures must be listed separately from new failures. No commit, push, baseline-image generation or phase advancement is authorized by this verification.

## Manual verification — passed with an accepted messaging exclusion

Run the newly built demoDebug app over existing data. Do not uninstall or clear its storage merely to test. Use a separate test device/profile for a fresh installation. Use prodDebug only with a configured environment.

| Journey                            | Actions                                                                                                                                                     | Expected result                                                                                                |
|------------------------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------|----------------------------------------------------------------------------------------------------------------|
| Existing-data startup              | Relaunch the updated app with existing followed topics, bookmarks and preferences; inspect feed and images.                                                 | No injection crash, missing data, duplicate content or loading stall; preferences and images behave as before. |
| All feature factories              | For You/onboarding if shown → Interests → topic A → Back → topic B; bookmark/remove/Undo; Search → result → Back; Settings from each top-level destination. | Correct topic IDs, normal navigation/undo/search/settings behavior and no duplicate screens.                   |
| Recreation and deep link           | Rotate with Search/query and topic detail open; background/return; follow a valid existing notification/deep link.                                          | Equivalent query, selected item, restored destination and back stack.                                          |
| Background sync                    | Background/relaunch the app and observe the ordinary startup/sync path; repeat launch.                                                                      | Feed updates settle normally, no worker-construction crash or duplicate unique sync work.                      |
| Offline and recovery               | Disconnect/reconnect; inspect cached feed and offline indication. Where a configured backend permits it, observe retry/recovery in WorkManager/logs.        | Normal cached experience and recovery; report whether a real retry was actually exercised.                     |
| Fresh startup                      | On a separate test device/profile, install and launch demoDebug, complete onboarding.                                                                       | Initial graph, data sync and onboarding complete normally without touching the existing-data installation.     |
| Catalog                            | Launch Nia Catalog and browse component examples.                                                                                                           | Same rendering and interaction; no dependency/class-loading failure.                                           |
| Production messaging, if available | In the normal configured prod environment, exercise an authorized sync-topic message.                                                                       | Original sender filtering and sync scheduling behavior; record unavailable coverage explicitly.                |

### User-reported results

| Journey | Result |
| --- | --- |
| Existing-data startup | Pass |
| All feature factories | Pass |
| Recreation and deep link | Pass |
| Background sync | Pass; user verified no noticeable changes |
| Offline and recovery | Pass |
| Fresh startup | Pass |
| Catalog | Pass |
| Production messaging | Skipped at the user's explicit direction |

The user reports: **“Works exactly as before, no observable changes.”**

The user explicitly requested skipping production messaging because they were unsure how to exercise it and did not consider it necessary. This is an accepted Phase 5 validation exclusion, not a pass or evidence of production message delivery. Preserve this decision and the unverified service/message-delivery path for the Phase 6 review and final reporting; do not treat it as a request to remove the messaging feature.

Device-wide process death, live backend/message delivery and performance equivalence remain unclaimed. The offline/recovery pass does not establish that a forced backend retry was exercised.

## Retention and concerns

- R01–R04 adapters are deleted; production/test components explicitly compose their replacements.
- R05 application/Activity/ViewModel and R06 worker/service infrastructure use plain Dagger contracts.
- R07 rules, applications, runner selection and fake binding composition are explicit. App UI assertions and the existing ignored navigation test are retained.
- R08 has no active module/convention consumers; unused catalog entries remain for Phase 7 approval. Both guarded runtime baselines are Hilt-free and dependency checks passed. Phase 7 still owns the final comprehensive audit.
- The user confirmed seven manual journeys passed with no observable behavioural changes. Production messaging was explicitly skipped by user direction and remains unverified. Phase 5 is complete within the agreed scope; automated evidence, historical failures and validation limits remain recorded above.
- Any newly observed migration regression must be resolved or paused for user direction. Phase 6 will review actual residues/concerns after this phase; Phase 7 owns final dependency cleanup approval and final reporting.

## Completion gates

- [x] Explicit application/Activity/worker/test graphs implemented; temporary adapters removed.
- [x] Both app flavors and test APKs compile; app local tests passed.
- [x] Broader regression and final formatting reviewed; the three historical ForYou failures remain recorded.
- [x] Device tests, app screenshot verification and dependency/residue audit reviewed; final comprehensive audit remains Phase 7.
- [x] User reported seven manual passes and explicitly requested skipping production messaging; no observable behavioural changes.
- [x] Phase 5 complete within the agreed scope; known failures, the accepted messaging exclusion and Phase 7 cleanup targets remain recorded. Phase 6 has not started.
