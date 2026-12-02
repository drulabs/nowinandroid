# Phase 5 migration report — complete within the agreed scope

## Status and scope

2026-12-02, experiment/metro. The user authorized Phase 5 after committing/pushing Phase 4; clean starting HEAD bc878f55d61fdedccd2f0b9bf496d972ea3b5660. Native implementation, selected automated/device checks and both-app runnable smoke are verified. Three previously recorded ForYou screenshot failures remain failures; the broad invocation was not fully successful. The user explicitly passed all six Phase 5 manual journeys: 0 failed, 0 pending, 0 skipped. Phase 5 is complete within the agreed scope; excluded checks and historical automated failures retain their status. No Phase 6, commit/push or reusable skill work.

Firebase Performance 21.0.3 and required SDK dependencies remain unchanged. Live messaging, forced backend retry, full process-death and performance checks remain excluded and unverified.

## Changes and architecture

Six feature ViewModels and their creator containers, MainActivityViewModel, AppViewModelsModule, framework member injection, ProfileVerifierLogger, JankStatsModule, Activity scope marker and SyncWorker/NiaWorkerFactory/SyncWorkerModule now use native Metro. No new Kotlin files or runtime graph owners.

- Native ClassKey producers provide Map<KClass<*>, NiaViewModelCreator>; core:navigation converts Android ViewModelProvider's requested Java class with modelClass.kotlin for lookup. Existing map-literal tests use KClass too.
- Ordinary ViewModels use deferred () -> ViewModel providers invoked only inside creator callbacks. Assisted interfaces and exact constructor/factory parameter names remain handwritten and unchanged, including topicId, savedStateHandle/key and worker appContext/workerParams.
- AndroidX ViewModelStore ownership, keys, CreationExtras, saved-state handling and navigation arguments remain intact. No MetroX/navigation migration or optional generated-assisted-factory feature.
- App image loader and Activity JankStats use Kotlin Lazy.value. Existing injection/startup timing and Activity child ownership remain unchanged. ActivityScope is a marker used by GraphExtension; JankStats stays Activity-owned.
- SyncWorker's work logic, persisted DelegatingWorker class/input route, unique-work scheduling, constraints and retry behavior are unchanged. Only DI annotations/binding syntax changed.
- AndroidFeatureImplConventionPlugin now applies Metro. App/sync Dagger convention applications and includeDagger blocks, plus app's Class/KClass compatibility flag, were removed after their last foreign consumers converted. This integration retirement keeps the converted compilations native; unused convention/registration/catalog deletion remains Phase 6.
- Room KSP/proto, storage/schema, toolchain/compiler declarations, Firebase versions and source-set fake/production selection remain unchanged. New imports were placed directly in alphabetical project order; no later import-reordering pass was needed.

Changed implementation/build/test files:

- [app/src/main/kotlin/com/google/samples/apps/nowinandroid/MainActivity.kt](../../app/src/main/kotlin/com/google/samples/apps/nowinandroid/MainActivity.kt)
- [app/src/main/kotlin/com/google/samples/apps/nowinandroid/MainActivityViewModel.kt](../../app/src/main/kotlin/com/google/samples/apps/nowinandroid/MainActivityViewModel.kt)
- [app/src/main/kotlin/com/google/samples/apps/nowinandroid/NiaApplication.kt](../../app/src/main/kotlin/com/google/samples/apps/nowinandroid/NiaApplication.kt)
- [app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/ActivityComponent.kt](../../app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/ActivityComponent.kt)
- [app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/AppViewModelsModule.kt](../../app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/AppViewModelsModule.kt)
- [app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/JankStatsModule.kt](../../app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/JankStatsModule.kt)
- [app/src/main/kotlin/com/google/samples/apps/nowinandroid/util/ProfileVerifierLogger.kt](../../app/src/main/kotlin/com/google/samples/apps/nowinandroid/util/ProfileVerifierLogger.kt)
- [build-logic/convention/src/main/kotlin/AndroidFeatureImplConventionPlugin.kt](../../build-logic/convention/src/main/kotlin/AndroidFeatureImplConventionPlugin.kt)
- [feature/bookmarks/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/bookmarks/impl/BookmarksViewModel.kt](../../feature/bookmarks/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/bookmarks/impl/BookmarksViewModel.kt)
- [feature/bookmarks/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/bookmarks/impl/BookmarksViewModelModule.kt](../../feature/bookmarks/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/bookmarks/impl/BookmarksViewModelModule.kt)
- [feature/foryou/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/foryou/impl/ForYouViewModel.kt](../../feature/foryou/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/foryou/impl/ForYouViewModel.kt)
- [feature/foryou/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/foryou/impl/ForYouViewModelModule.kt](../../feature/foryou/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/foryou/impl/ForYouViewModelModule.kt)
- [feature/interests/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/interests/impl/InterestsViewModel.kt](../../feature/interests/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/interests/impl/InterestsViewModel.kt)
- [feature/interests/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/interests/impl/InterestsViewModelModule.kt](../../feature/interests/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/interests/impl/InterestsViewModelModule.kt)
- [feature/search/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/search/impl/SearchViewModel.kt](../../feature/search/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/search/impl/SearchViewModel.kt)
- [feature/search/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/search/impl/SearchViewModelModule.kt](../../feature/search/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/search/impl/SearchViewModelModule.kt)
- [feature/settings/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/settings/impl/SettingsViewModel.kt](../../feature/settings/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/settings/impl/SettingsViewModel.kt)
- [feature/settings/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/settings/impl/SettingsViewModelModule.kt](../../feature/settings/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/settings/impl/SettingsViewModelModule.kt)
- [feature/topic/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/topic/impl/TopicViewModel.kt](../../feature/topic/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/topic/impl/TopicViewModel.kt)
- [feature/topic/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/topic/impl/TopicViewModelModule.kt](../../feature/topic/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/topic/impl/TopicViewModelModule.kt)
- [sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/di/SyncWorkerModule.kt](../../sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/di/SyncWorkerModule.kt)
- [sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/NiaWorkerFactory.kt](../../sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/NiaWorkerFactory.kt)
- [sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/SyncWorker.kt](../../sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/SyncWorker.kt)
- [app/build.gradle.kts](../../app/build.gradle.kts)
- [sync/work/build.gradle.kts](../../sync/work/build.gradle.kts)
- [app/dependencies/prodReleaseRuntimeClasspath.txt](../../app/dependencies/prodReleaseRuntimeClasspath.txt)
- [core/navigation/src/main/kotlin/com/google/samples/apps/nowinandroid/core/navigation/NiaViewModelFactory.kt](../../core/navigation/src/main/kotlin/com/google/samples/apps/nowinandroid/core/navigation/NiaViewModelFactory.kt)
- [core/navigation/src/test/kotlin/com/google/samples/apps/nowinandroid/core/navigation/NiaViewModelFactoryTest.kt](../../core/navigation/src/test/kotlin/com/google/samples/apps/nowinandroid/core/navigation/NiaViewModelFactoryTest.kt)
- [app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/di/AppGraphTest.kt](../../app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/di/AppGraphTest.kt)
- [feature/interests/impl/src/test/kotlin/com/google/samples/apps/nowinandroid/interests/impl/InterestsListDetailScreenTest.kt](../../feature/interests/impl/src/test/kotlin/com/google/samples/apps/nowinandroid/interests/impl/InterestsListDetailScreenTest.kt)

## Compatibility and temporary solutions

Metro 1.6.0 with existing Kotlin compiler 2.3.0, AGP 9.3.2 and KSP 2.3.4. Native syntax checked against tagged [injection](https://github.com/ZacSweers/metro/blob/1.6.0/docs/injection-types.md), [bindings](https://github.com/ZacSweers/metro/blob/1.6.0/docs/bindings.md) and [scopes](https://github.com/ZacSweers/metro/blob/1.6.0/docs/scopes.md), then compiled on this project.

T01 active interop consumers and T03/T04/T05 compatibility sites are retired/native. T02 active processor applications are retired, but its unused convention/registration/catalog definitions remain Phase 6 cleanup candidates; comprehensive processor/included-build audit is still Phase 6. T08 interop-selected runtime versions are retired after reviewed resolution/guard changes. T06/T09 remain removed; T07 remains reserved/inactive. No new adapter or workaround. E01 SDK transitives and E02 Gradle service injection are permanent accepted boundaries.

The previous Phase 4 worker deferral is historical and was superseded by explicit Phase 5 authorization. Worker edits succeeded in this phase; no approval bypass.

## Automated evidence

| Evidence | Result / freshness |
|---|---|
| [shell-140](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-140.log) navigation tests + demo app/local-test/worker-test graph compilation | Passed, 1m29s; 399 tasks: 280 executed, 112 cached, 7 up-to-date |
| [shell-141](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-141.log) broad matrix below | Failed only ForYou's three historical screenshot tests and expected app guard delta; all other selected tests/builds/formatting passed. 5m53s; 1,426 tasks: 791 executed, 247 cached, 388 up-to-date |
| [shell-142](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-142.log) app prodRelease Dagger dependencyInsight | Passed, 2s; 5 tasks: 1 executed, 4 up-to-date; retained SDK path confirmed |
| [shell-143](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-143.log) updated AppGraphTest + both guards + selected ActivityGraphTest | Passed, 32s; 613 tasks: 6 executed, 607 up-to-date; 1 device recreation test passed |
| [shell-144](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-144.log) selected SyncWorkerTest | Passed, 6s; 251 tasks: 1 executed, 250 up-to-date; 1 device test passed, real DelegatingWorker request reached SUCCEEDED |
| [shell-165](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-165.log) app/sync/topic demo runtime reports + final source formatting | Passed, 2s; 197 tasks: 3 executed, 194 up-to-date; all formatting tasks up-to-date after broad matrix |

Broad matrix:

```sh
./gradlew :core:navigation:testDemoDebugUnitTest :feature:bookmarks:impl:testDemoDebugUnitTest :feature:foryou:impl:testDemoDebugUnitTest :feature:interests:impl:testDemoDebugUnitTest :feature:search:impl:testDemoDebugUnitTest :feature:settings:impl:testDemoDebugUnitTest :feature:topic:impl:testDemoDebugUnitTest :app:testDemoDebugUnitTest :app:assembleDemoDebug :app:assembleProdDebug :app-nia-catalog:assembleDebug :app:assembleDemoDebugAndroidTest :sync:work:assembleDemoDebugAndroidTest :app:compileProdDebugUnitTestKotlin :app:dependencyGuard :app-nia-catalog:dependencyGuard spotlessCheck --continue --console=plain --max-workers=1 --no-parallel
```

Navigation and all six feature unit tasks executed. App unit tests executed, including existing screenshot checks. App demo/prod, Catalog debug, both demo test APKs and prod app local-test graph compilation passed. The added Topic native-graph integration test was then compiled/executed in the selected AppGraphTest rerun (shell-143). Full MainActivity local recreation was not retried; real Android ActivityGraphTest verifies it.

NiaViewModelFactoryTest now counts creations to verify zero at factory resolution, two for distinct keys, no new instance for a repeated key and a third for another owner. Existing tests retain saved-state restoration, onCleared and missing-creator diagnostics. AppGraphTest checks uninitialized JankStats Lazy before access, stable per-Lazy identity and distinct child ownership. Its new native-map Topic test confirms changed arguments do not replace a stored ViewModel, while a different destination key gets a distinct instance with its own argument.

ForYou: 18 tests completed, 3 failed with AssertionErrors:
- forYouScreenPopulatedAndLoading_dark (line 147)
- forYouScreenPopulatedAndLoading (line 140)
- forYouScreenPopulatedFeed (line 70)

These names match the pre-Metro [Dagger migration Phase 4 evidence](../../.daggering/dagger-only/reports/Phase4_migration.report.md). Identical pixel differences have not been independently established. No screenshot assertion/baseline was changed, and these failures are not counted as passes or fixed regressions.

Generated/test-output directories remain AI-excluded; no XML test-count claims. Prior prod Android-test futures-resolution limitation, existing ignored navigation test and API 37 Compose input reflection limitation remain unclaimed/unfixed. Successful CLI smoke and selected non-Compose-input device tests do not establish broad instrumentation compatibility. Build warnings include existing lint/manifest/AGP-disabled-test warnings and Metro constructor-placement/annotation-target advisories; no suppression/toolchain change introduced.

## Dependency and source reconciliation

App guard delta was reviewed and applied surgically, then both guards passed:
- remove interop-dagger/interop-jakarta/interop-javax 1.6.0 and jakarta.inject-api 2.0.1;
- stdlib/common 2.4.20 → 2.3.0;
- Dagger runtime 2.60.1 → 2.43.2; native Metro runtime/runtime-jvm 1.6.0 and javax.inject:1 remain.

[shell-142](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-142.log) confirms prodReleaseRuntimeClasspath retains **firebase-perf:21.0.3 → dagger:2.43.2**. No direct app-DI path or dependency exclusion was introduced. Catalog guard was unchanged.

Full [shell-165](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-165.log) reports show no Metro interop in app/sync/topic demo runtime classpaths. Sync and Topic have no Dagger or injection API entries; app demo retains Firebase Performance's Dagger 2.43.2/required javax transitives too. No FAILED dependency entries in these reports. This is representative evidence, not the complete Phase 6 audit.

Kotlin/source-build search finds no project application Dagger/javax DI annotations, dagger.Lazy, generated Dagger bootstrap, includeDagger or map compatibility flag. Remaining matches are the unused DaggerConventionPlugin/registration and Gradle's RootPlugin/Badging javax service injection. Broad build logs show only database KSP tasks, not app/sync/feature Dagger processing. Final declaration/task/configuration/included-build cleanup remains Phase 6.

Reviewed saved source/build/test diff in [shell-166](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-166.log). git diff --check passed before final documentation reconciliation; no storage clear, application follow/bookmark/settings mutation or screenshot baseline update.

## Runnable-app gate — passed for both apps

Fresh Phase 5 evidence, emulator-5554, Pixel_10_Pro_XL / Android 17 (API 37). Existing application data retained.

| App / variant | Build/install/launch | Agent-observed smoke | Result |
|---|---|---|---|
| :app demoDebug | Built in shell-141; [shell-145](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-145.log) Android CLI deploy/launch exit 0; CLI reported unchanged APK delta reinstall after device-test deployment | Feed loaded; Saved selected with existing checked Pixel Watch bookmark; Compose topic displayed FOLLOWING and returned to Saved; Interests, Search and Settings opened | Passed startup/native creator/member-injection/core navigation |
| :app prodDebug | Built in shell-141 | Not deployed; live backend behavior unclaimed | Build only |
| :app-nia-catalog debug | Built in shell-141; Android CLI deploy/launch exit 0 | Catalog controls loaded; first enabled chip changed from unchecked to CHECKED | Passed startup/core interaction |

Deployment commands used explicit built APKs:
```sh
android run --apks=app/build/outputs/apk/demo/debug/app-demo-debug.apk --device=emulator-5554
android run --apks=app-nia-catalog/build/outputs/apk/debug/app-nia-catalog-debug.apk --device=emulator-5554
```

UI inspection used android layout --device=emulator-5554; [shell-146](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-146.log) shows feed, [shell-148](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-148.log) shows Saved. Subsequent tool observations: Compose tag tap (682,2117), Topic back (72,231), Interests (1128,2800), Search (84,255), Search back (72,291), Settings (1260,255); Catalog chip tap (150,2199) then CHECKED. No screenshot generated. Settings were observed without modification. No claim that every pre-phase data value was independently compared or that all six user journeys passed.

## Phase 5 — User manual acceptance results

Results explicitly supplied by the user for Phase 5.

| Journey | Expected result | User result | Observations |
|---|---|---|---|
| Existing data | Upgrade/relaunch preserves follows, bookmarks and Settings without clearing storage. | PASS | — |
| Features/navigation | For you, Interests/Topic/back, Search/result, Saved and Settings behave correctly. | PASS | — |
| Lifecycle/deep link | Recreation and supported Topic link retain correct ownership/arguments/state. | PASS | — |
| Sync/offline recovery | Normal sync/cache/offline/reconnection work; forced backend retry excluded. | PASS | — |
| Fresh startup | Separate fresh test profile/install completes onboarding/feed; keep existing-data evidence. | PASS | — |
| Catalog | Launch, toggle chip and scroll components without crash. | PASS | — |

Summary: **6/6 passed, 0 failed, 0 pending, 0 skipped. Overall manual acceptance: PASSED.**

Scope limitation explicitly confirmed by the user: **Forced backend retry is excluded from manual acceptance.** Live messaging, full process-death and performance checks also remain excluded under the standing agreement. None is marked passed.

These are explicit Phase 5 results, not inherited acceptance or inferred passes for pending/skipped checks. The three historical ForYou screenshot failures and all automated-evidence limitations remain unchanged. Phase 5 is complete within the agreed scope; Phase 6 has not started.

## Next-phase handoff

Phase 5 manual acceptance is complete. Only after explicit Phase 6 authorization: delete unused DaggerConventionPlugin, its registration, version/library/plugin aliases and any stale metadata/references; audit actual production/test/processor/included-build classpaths and task wiring; reconcile every temporary entry. Preserve E01/E02 and Room KSP. Do not interpret SDK-owned Dagger as unfinished project DI. Final acceptance/report is Phase 7 and reusable skill is Phase 8, last.
