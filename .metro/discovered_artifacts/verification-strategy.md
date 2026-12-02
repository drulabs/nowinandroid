# Verification strategy

## Phase 8 — reusable skill complete

Explicitly authorized 2026-12-03 after accepted/committed Phase 7, starting from clean HEAD ec0204ea948b288d27def2a49c327fe31196b681. Created the generic [Dagger-to-Metro migration skill](../skills/dagger-to-metro-migration/SKILL.md), two references and four reporting templates. Structural validation, relative links, generic-content scan and local scenario review passed; no independent trial migration is claimed. See [Phase 8 report](../reports/Phase8_migration.report.md) and [final addendum](../reports/Final_migration.report.md). Only documentation/skill files changed: Phase 7 runnable evidence and Phase 6 removal audit/temporary closure are carried, not rerun. No new temporary DI entry or application manual pass. Prior failures, exclusions and unresolved audit branches remain unchanged. Earlier phase sections below are historical.

## Phase 7 final verification — accepted within the agreed scope

Started 2026-12-03 from clean committed HEAD ad47764a15f2ab5887ebed89f6c8197719dd3093. Final shared/feature/app matrix ran in shell-197: only the same three historical ForYou screenshot failures; app verifyRoborazzi, other selected tests/builds/guards/formatting passed or were up-to-date as detailed in the report. Fresh Activity recreation (1), delegated sync (1), in-memory Room (12) checks and both-app startup/core smoke passed on API 37. Common/navigation test tasks and specified packaging tasks were up-to-date; no fresh execution inferred. No baseline updates, storage clear, performance or other excluded checks. The user explicitly reported all six Phase 7 journeys PASS: 6 passed, 0 failed, 0 pending, 0 skipped. Results are specific to Phase 7; Phase 6 acceptance is not inherited. Phase 7 and the code migration are complete within the agreed scope. The Phase 6 628-classpath audit is carried only with unchanged application/build inputs, not called a new execution. See [Phase 7 report](../reports/Phase7_migration.report.md) and [final migration report](../reports/Final_migration.report.md).

## Phase 6 — complete within the agreed scope

Authorized on 2026-12-03 from clean HEAD 7fe4a7caf2d5e96248ae5661eb33ca95fa9a6ab3. Unused Dagger convention/registration/catalog aliases removed; README/AGENTS DI metadata reconciled. Fresh metadata audit covers 628 compile/runtime/processor classpaths, including the convention build. No Dagger compiler/Hilt/Metro interop match; app SDK-owned Dagger runtime remains, Room KSP and Gradle javax service injection remain. The known app prod Android-test futures limitation persists. Normal builds, app/navigation tests, both guards/formatting, selected real-device recreation/delegated sync and fresh both-app runnable smoke passed. Common tests were up-to-date, not freshly executed. All temporary DI entries are closed with removal/native or never-activated evidence. The user explicitly reported all six Phase 6 manual journeys PASS: 6 passed, 0 failed, 0 pending, 0 skipped. Phase 6 is complete within the agreed scope. Results are specific to Phase 6; Phase 5 acceptance is not inherited. Historical ForYou failures and excluded checks retain their status. Phase 7 and skill creation are not started. See [Phase 6 report](../reports/Phase6_migration.report.md). Earlier phase entries below are historical. The user reported a minor lag on one fresh launch that could not be reproduced and considered it isolated and unrelated to DI migration. Emulator involvement and the cause/relationship to DI remain unconfirmed. This is a qualitative observation, not performance verification; performance checks remain excluded.

## Phase 5 — complete within the agreed scope

Authorized from clean committed HEAD bc878f55d61fdedccd2f0b9bf496d972ea3b5660. Native feature/framework/worker conversion and coordinated KClass creator-map changes are implemented. App demo/prod and Catalog builds, selected tests, both guards and formatting passed; real-device recreation/delegated sync and both-app runnable smoke passed. Three historical ForYou screenshot failures remain failures. The user explicitly reported all six Phase 5 manual journeys PASS: 0 failed, 0 pending, 0 skipped. Phase 5 is complete within the agreed scope; excluded checks and historical screenshot failures remain unverified/failed respectively. Phase 6 deletion/audit and reusable skill creation are not started. See [Phase 5 report](../reports/Phase5_migration.report.md). Earlier phase descriptions below are historical.


Historical Phase 1 baseline and current Phase 5 evidence are recorded separately. Metro implementation, selected automated/device checks and both-app runnable smoke have run through Phase 5; all six Phase 5 user journeys explicitly passed (0 failed, 0 pending, 0 skipped); excluded checks and existing automated failures retain their status. Manual scope is agreed: the six standard journeys below. Live messaging, backend retry, full process-death and performance checks are excluded by explicit user direction.

## Mandatory runnable-app gate after every phase

Both `:app` and `:app-nia-catalog` must remain buildable, installable and runnable after every phase, with demo/prod app configurations preserved. A broken application blocks phase completion; fixing it cannot be deferred to a later migration phase.

At the end of each implementation phase, build relevant variants, install and launch both applications on a supported device/emulator, and exercise agreed startup/core navigation smoke journeys plus the changed DI path. Record variants, device/API, startup/crashes, journey results and evidence. A successful build alone is insufficient.

For discovery, review and documentation-only phases with unchanged application/build inputs, recent applicable runtime evidence may be carried forward with its original date/checkout and limitations. Never label carried evidence as a new run. If runtime verification is unavailable, the gate remains pending; stop and ask the user for direction.

## Automated evidence

| Area                | Planned evidence                                                                                                                     |
|---------------------|--------------------------------------------------------------------------------------------------------------------------------------|
| Build               | App assembleDemoDebug and assembleProdDebug; Catalog debug/release as applicable; local and Android test graph compilation           |
| Baseline regression | Existing affected local suites; compare known ForYou failures with pre-change evidence                                               |
| Graph identity      | Same app-scoped instance across consumers, distinct Activity child ownership and test graph isolation                                |
| ViewModels          | Existing owner/key behavior, deferred creators, assisted navigation inputs, CreationExtras and saved-state restoration               |
| Work                | Explicit factory construction and delegated sync reaching success on supported device; persisted wrapper/input identity source audit |
| Storage             | Room/DataStore tests and existing-data startup without clearing application storage                                                  |
| UI                  | App verifyRoborazziDemoDebug; supported-device navigation tests; preserve ignored tests honestly                                     |
| Build hygiene       | Relevant dependency guards and formatting checks; no screenshot baselines generated locally                                          |
| Removal             | Source/build audit plus resolved production/test/processor/included-build classpath checks                                           |

## Confirmed baseline task names and results

- `./gradlew :app:assembleDemoDebug :app:assembleProdDebug :app-nia-catalog:assembleDebug :core:common:test :core:navigation:testDemoDebugUnitTest :app:testDemoDebugUnitTest --console=plain` passed; 23s; 1,100 tasks (25 executed, 91 cached, 984 up-to-date).
- `./gradlew :app:assembleDemoDebugAndroidTest :sync:work:assembleDemoDebugAndroidTest :app:verifyRoborazziDemoDebug :app:dependencyGuard :app-nia-catalog:dependencyGuard --console=plain` passed; 4s; 673 tasks (4 executed, 1 cached, 668 up-to-date). Screenshot task up-to-date, not a fresh pixel comparison.
- Common is JVM: use `:core:common:test`, not a flavored Android test task. Initial wrong selection is recorded in the report.
- Runtime smoke passed for demo app and Catalog debug on emulator-5554/API 37 using Android CLI. Documentation-only continuation carries this evidence; no changed application/build inputs.
- No instrumented test execution or assertion-level XML count is claimed. Build/test output directories are AI-excluded. Prod app device-test dependency report has pre-existing unresolved futures constraints, recorded separately from passing demo APK checks.
- Before changing device suites, confirm their actual tasks/device availability. Old API 31 navigation/worker results remain historical, and API 37 CLI input success does not prove Compose instrumentation input compatibility.
- Phase 2 checks the common pilot plus both apps and existing common test graph. Phase 3 adds all root/test compilations and graph identity/isolation. Phases 4/5 add affected shared/feature tests and owner/saved-state/worker checks. Phase 6/7 repeat removal reports and final agreed matrix. Do not run unrelated full suites merely because a phase ended.

Run build/test and device commands sequentially. Detailed commands/logs and configuration coverage are in the Phase 1 report and dependency-audit.md.

Run baseline before edits, focused checks per phase and a final post-cleanup matrix. Record executed/cached/up-to-date counts where meaningful. A cached task is not a fresh execution claim.

## Agreed manual journeys

1. Existing-data launch: follows, bookmarks, preferences and feed persist after upgrade.
2. Navigation/features: For You, Interests, Topic, Search, Bookmarks and Settings work; back-stack behavior remains.
3. Lifecycle/deep links: recreation, destination arguments, Topic ownership and restoration behave as before.
4. Sync/offline recovery: refresh, offline display, reconnection and worker completion.
5. Fresh startup/onboarding: initial graph and first sync work on separate test data/device without destroying existing-data evidence.
6. Catalog: launch and sample components behave as before.
Excluded by explicit user direction: live messaging, backend retry, full process-death and performance checks. Do not run or request these checks, or claim their behavior verified. Activity recreation and targeted saved-state/owner checks remain in scope; they do not establish full process-death equivalence.

At each applicable phase, provide concrete paths and expected behavior, then record individual results and observations. If user feedback is required but missing, acceptance is pending.

## Result handling

Separate migration regressions from reproducible baseline failures. Do not weaken assertions, ignore new failures, reset storage or rewrite visual baselines to pass. An unavailable device/backend remains a limitation requiring an explicit acceptance decision.

Maintain exact command, checkout, variant, device/API, exit code, result counts, log path, warnings and cache state. Audit exclusions must be named. Historical reports are prior evidence and never a substitute for claimed Metro execution.

## Concrete acceptance routes

| Journey | Route and expected behavior | Evidence required later |
|---|---|---|
| 1 Existing data | Upgrade/relaunch existing demo install; previously followed topics, bookmarks and Settings survive | Record original values before phase; compare without clearing storage |
| 2 Features/navigation | For you → Interests → topic detail → back; Search → result; Saved; Settings | Correct destinations/data, back stack and no crash |
| 3 Lifecycle/deep link | Open a topic, recreate Activity, reopen supported topic link; return to Search | Topic ID/key and restored query/state consistent; no wrong-owner VM |
| 4 Sync/offline recovery | Launch/refresh online, inspect populated data; disconnect/reconnect and request sync | Cached content usable and sync completes; no duplicate work |
| 5 Fresh start | Separate fresh test install/profile, onboarding selection → feed | Initial bindings/storage/sync work; preserve existing-data evidence separately |
| 6 Catalog | Launch Catalog, toggle a chip and scroll components | Visible state responds, no crash |

Each implementation phase requires both-app startup/core smoke and its changed DI path; broader journeys are applied according to changed behavior and the final accepted scope. Provide expected results before requesting user feedback.

Scope confirmed by the user after Phase 1 discovery: use the six journeys above and targeted owner/saved-state/worker checks. Exclude live messaging, backend retry, full process-death and performance checks throughout the migration. This is scope agreement, not a claim that future journeys have already passed. Firebase Performance 21.0.3 and its required dependencies remain unchanged.

## Phase 2 update

Common pilot tests, app demo/prod and Catalog builds, app unit tests, plugin validation, both dependency guards and root formatting passed. Both apps installed/launched and responded to core interaction on API 37 without clearing data. The user reported all six journeys PASS: 0 failed, 0 pending, 0 skipped. Phase 2 acceptance is complete. Qualitative observations of no lag/jank are not performance checks. Prod runtime, excluded checks and unchanged historical instrumentation limitations are not claimed verified.

See [Phase 2 report](../reports/Phase2_migration.report.md) for commands, evidence and remaining acceptance.

## Phase 3 update

Both app flavors and Catalog built; common/navigation/storage/app local checks and screenshots passed. Both demo device-test APKs and prod local test graph compile passed. Final app tests/test APK, both guards and root formatting passed in shell-91. Real Android Activity recreation (1 test, shell-93) and delegated SyncWorker completion (1 test, shell-94) passed on API 37. Full-Activity Robolectric recreation stalled and was moved to real-device instrumentation; no local recreation pass claimed.

Both apps passed Phase 3 deployment/core interaction without clearing storage: demo feed/followed topics/Saved content and Catalog chip toggle. Catalog interaction completed on 2026-12-02 after tool-limit interruption; its expired deployment session metadata is disclosed. The user explicitly reported all six Phase 3 journeys PASS on 2026-12-02: 0 failed, 0 pending, 0 skipped. Manual acceptance PASSED; Phase 3 complete within the agreed scope. Forced backend retry remains explicitly excluded. No broader navigation-instrumentation/input compatibility, prod backend, excluded behavior or screenshot-baseline update claimed.

See [Phase 3 report](../reports/Phase3_migration.report.md).

## Phase 4 update

shell-115 native common graph tests and demo root/test Kotlin compilation passed. shell-116 executed shared data/datastore/network/domain and app suites/screenshots; common/navigation were up-to-date, database local task NO-SOURCE. App demo/prod, Catalog, both demo test APKs, prod app local graph compile and formatting passed; only Catalog guard initially differed. Reviewed guard update plus both guards and real Activity recreation passed shell-118. Delegated sync passed shell-119. Existing in-memory Room DAO device suite passed shell-120: 12 tests, no installed-data reset.

Fresh demo/Catalog deployment and layout/input observations on API 37 passed: populated followed-topic feed, Saved checked bookmark content and responsive Catalog chip. No prod deployment/backend or broad instrumentation navigation/input compatibility claim. No live messaging, forced backend retry, full process-death or performance checks. The user explicitly reported all six Phase 4 manual journeys PASS on 2026-12-02: 0 failed, 0 pending, 0 skipped. Overall manual acceptance PASSED; Phase 4 complete within the agreed scope. These are Phase 4 results, not inherited Phase 3 passes. Forced backend retry remains explicitly excluded.

See [Phase 4 report](../reports/Phase4_migration.report.md) for exact commands, logs, cache state and scope.
