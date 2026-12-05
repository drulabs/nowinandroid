# Phase 7 migration report — complete within the agreed scope

## Status and scope

Authorized 2026-12-03 after user-confirmed Phase 6 validation/commit/push. Started from clean experiment/metro HEAD **ad47764a15f2ab5887ebed89f6c8197719dd3093**. Final automated/device/runnable checks are recorded and the separate [overall report](Final_migration.report.md) is finalized for the accepted code migration. The local matrix retains three historical ForYou failures; it is not fully green. The user explicitly reported all six Phase 7 journeys PASS: 6 passed, 0 failed, 0 pending, 0 skipped. Results are specific to Phase 7; Phase 6 acceptance is not inherited. Phase 7 and the code migration are complete within the agreed scope. No Phase 8/skill creation, commit or push.

Phase 7 changes only migration documentation. No application/build implementation, dependency guard, screenshot baseline, toolchain, SDK, storage/schema or navigation changes. Firebase Performance 21.0.3 and required SDK transitives remain intact. Live messaging, forced backend retry, full process-death and performance checks remain excluded/unverified.

## Final local/build matrix

```sh
./gradlew :core:common:test :core:data:testDemoDebugUnitTest :core:datastore:testDemoDebugUnitTest :core:network:testDemoDebugUnitTest :core:domain:testDemoDebugUnitTest :core:navigation:testDemoDebugUnitTest :feature:bookmarks:impl:testDemoDebugUnitTest :feature:foryou:impl:testDemoDebugUnitTest :feature:interests:impl:testDemoDebugUnitTest :feature:search:impl:testDemoDebugUnitTest :feature:settings:impl:testDemoDebugUnitTest :feature:topic:impl:testDemoDebugUnitTest :app:testDemoDebugUnitTest :app:verifyRoborazziDemoDebug :app:assembleDemoDebug :app:assembleProdDebug :app-nia-catalog:assembleDebug :app:assembleDemoDebugAndroidTest :sync:work:assembleDemoDebugAndroidTest :app:compileProdDebugUnitTestKotlin :app:dependencyGuard :app-nia-catalog:dependencyGuard spotlessCheck --continue --console=plain --max-workers=1 --no-parallel
```

| Evidence | Result / freshness |
|---|---|
| [shell-197](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-197.log) final shared/feature/app matrix | Exit 1 solely for the three historical ForYou screenshot failures; 1m22s; 1,458 tasks: 84 executed, 57 cached, 1,317 up-to-date |
| Shared suites | data, datastore, network and domain unit tasks executed/passed; common and navigation unit tasks were up-to-date, not freshly executed |
| Feature suites | All six feature unit tasks executed. bookmarks/interests/search/settings/topic passed; foryou: 18 tests completed, 3 failed |
| App screenshots/tests | App unit task and explicit verifyRoborazziDemoDebug executed/passed; no baseline updates |
| Packaging/compilation | demo app and Catalog assembly tasks completed; prod app and both demo test APK assembly tasks up-to-date; prod local-test graph compilation passed as up-to-date |
| Hygiene | Both dependency guard tasks executed/passed; spotlessCheck tasks up-to-date; no guard changes |

Freshness is task-level evidence, not inferred per-test counts. Existing ignored tests are not counted as passes. No XML/generated test output was read; build/test-output exclusions were respected.

ForYou failures reproduced at the same names/assertion locations as Phase 5:
- forYouScreenPopulatedAndLoading_dark — AssertionError, line 147
- forYouScreenPopulatedAndLoading — AssertionError, line 140
- forYouScreenPopulatedFeed — AssertionError, line 70

See [Phase 5 evidence](Phase5_migration.report.md) and [pre-Metro Dagger migration evidence](../../.daggering/dagger-only/reports/Phase4_migration.report.md). No newly failing task appeared beyond that known ForYou task. Matching names/locations do not prove identical pixel differences; no assertion or baseline was modified to force a pass. These three remain failures, not skipped/passed checks.

## Fresh device verification

Commands ran sequentially on emulator-5554, Pixel_10_Pro_XL / Android 17 (API 37):

```sh
./gradlew :app:connectedDemoDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.google.samples.apps.nowinandroid.di.ActivityGraphTest --console=plain --max-workers=1 --no-parallel
./gradlew :sync:work:connectedDemoDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.google.samples.apps.nowinandroid.sync.workers.SyncWorkerTest --console=plain --max-workers=1 --no-parallel
./gradlew :core:database:connectedDemoDebugAndroidTest --console=plain --max-workers=1 --no-parallel
```

| Evidence | Actual result |
|---|---|
| [shell-198](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-198.log) ActivityGraphTest | 1 test passed; 12s; 581 tasks: 1 executed, 580 up-to-date. Real Activity recreation preserves app graph/store ownership |
| [shell-199](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-199.log) SyncWorkerTest | 1 test passed; 4s; 247 tasks: 1 executed, 246 up-to-date. Persisted DelegatingWorker route constructed with native graph and reached SUCCEEDED |
| [shell-200](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-200.log) Room device tests | 12 tests passed; 12s; 62 tasks: 27 executed, 8 cached, 27 up-to-date. Existing tests create/close in-memory Room databases |

Recreation is not full process-death verification. Fake-graph worker checks do not establish production backend retry or live messaging. Selected non-Compose-input device tests do not establish broad API 37 Compose test-input compatibility. Existing application data was not cleared.

## Runnable-app gate — passed for both apps

Fresh Phase 7 deployment/layout/input observations on the same API 37 emulator:

| Application | Build/install/launch | Observed core smoke | Result |
|---|---|---|---|
| :app demoDebug | Matrix shell-197; [shell-203](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-203.log) Android CLI deploy/launch exit 0, unchanged APK delta reinstall reported after device-test deployment | Feed populated; tapped Saved (672,2800), selected Saved displayed existing checked bookmark “Jetpack Compose Composition Tracing” | Passed native startup/core navigation |
| :app prodDebug | Assembly up-to-date in shell-197, consistent with unchanged inputs | Not deployed; live backend/service behavior unclaimed | Build only |
| :app-nia-catalog debug | Matrix shell-197; [shell-207](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-207.log) Android CLI deploy/launch exit 0 | Controls loaded; first enabled chip at (150,2199) changed from unchecked to CHECKED | Passed startup/core interaction |

Explicit built APK paths were used with android run; UI read with android layout --device=emulator-5554 and input through adb shell input tap. No screenshot generated, app storage clear, follow/bookmark/settings mutation or comparison of every stored pre-phase value. These agent observations are distinct from final user manual acceptance.

## Removal audit and temporary closure — carried evidence reconciled

Phase 6 source/configuration review, 628-classpath audit, SDK dependencyInsight and convention plugin validation are **carried evidence**, not new Phase 7 executions. Git comparison of Phase 6's starting HEAD 7fe4a7c with committed ad47764a confirms the recorded removal patch: convention deletion/registration and catalog alias cleanup, with no application-source changes. Git comparison of this Phase 7 working tree with ad47764a is empty for app/core/feature/sync/gradle/build-logic/root build settings/properties. That preserves audit applicability.

Fresh Phase 7 Kotlin/catalog search again finds only Gradle RootPlugin/Badging javax service injection and literal Hilt fixture text, with no DI catalog match. Both runtime guards freshly passed. No dependency/build inputs changed, so the opt-in metadata audit was not rerun merely to obtain a new timestamp.

[Phase 6 classpath audit](../discovered_artifacts/phase6-classpath-audit.md): 624 main-module plus 4 convention compile/runtime/processor classpaths; no Dagger compiler/Hilt/Metro interop match, eight Room KSP configurations retained. SDK path firebase-perf:21.0.3 → dagger:2.43.2 and SDK-owned javax requirements remain E01; Gradle API service injection remains E02. No zero-Dagger-byte claim.

T01–T09 remain technically closed through removal/native replacement or non-activation, per the [register](../discovered_artifacts/temporary-solution-register.md). No bridge reintroduced. Known unresolved futures constraints in app prodDebugAndroidTestRuntimeClasspath remain; no complete-resolution/absence claim for unresolved branches.

## Phase 7 — User manual acceptance results

Results explicitly supplied by the user for Phase 7.

| Journey | Expected result | User result | Observations |
|---|---|---|---|
| Existing data | Upgrade/relaunch retains follows, bookmarks and Settings without clearing storage. | PASS | — |
| Features/navigation | For you, Interests/Topic/back, Search/result, Saved and Settings work. | PASS | — |
| Lifecycle/deep link | Recreation and supported Topic link retain ownership/arguments/state. | PASS | — |
| Sync/offline recovery | Normal sync/cache/offline/reconnection work; forced backend retry excluded. | PASS | — |
| Fresh startup | Separate fresh profile/install completes onboarding/feed; preserve existing-data evidence. | PASS | — |
| Catalog | Launch, toggle chip and scroll components without crash. | PASS | — |

**6 passed, 0 failed, 0 pending, 0 skipped. Overall manual acceptance: PASSED.**

These results are specific to Phase 7; Phase 6 acceptance is not inherited. Only the six explicitly reported journeys are counted as passes. Live messaging, forced backend retry, full process-death verification and performance checks remain **excluded, unverified and not counted as passes**.

Manual acceptance completes the agreed behavioral gate alongside the recorded automated/device/runnable evidence. It does not resolve the three historical ForYou screenshot failures, the prod Android-test futures constraint conflict, ignored/navigation-input limits or unresolved metadata branches, and does not change test freshness or temporary-register closure evidence. Phase 6's non-reproducible launch-lag observation remains historical with cause unconfirmed; it is not a Phase 7 observation or performance result.

**Phase 7 and the code migration are complete within the agreed scope. Phase 8 is not started and requires explicit user authorization.** No build, device or performance checks were rerun for this documentation update.

## Final report and handoff

[Final_migration.report.md](Final_migration.report.md) now records initial/final architecture, each phase's runnable/manual status, source/dependency/temporary closure, fresh versus carried final checks, user decisions and limitations. It now includes the six explicit Phase 7 manual passes and code-migration acceptance within the agreed scope, with failures/exclusions and evidence freshness retained.

No migration regression was identified beyond the documented historical failures/limits. Phase 7 and the code migration are complete within the agreed scope. Phase 8 may create the reusable skill and report/addendum only after separate explicit user authorization; it has not started. No skill-creator workflow has started.
