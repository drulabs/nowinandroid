# Findings — Phase 1

## Phase 8 — reusable skill complete

Explicitly authorized 2026-12-03 after accepted/committed Phase 7, starting from clean HEAD ec0204ea948b288d27def2a49c327fe31196b681. Created the generic [Dagger-to-Metro migration skill](../skills/dagger-to-metro-migration/SKILL.md), two references and four reporting templates. Structural validation, relative links, generic-content scan and local scenario review passed; no independent trial migration is claimed. See [Phase 8 report](../reports/Phase8_migration.report.md) and [final addendum](../reports/Final_migration.report.md). Only documentation/skill files changed: Phase 7 runnable evidence and Phase 6 removal audit/temporary closure are carried, not rerun. No new temporary DI entry or application manual pass. Prior failures, exclusions and unresolved audit branches remain unchanged. Earlier phase sections below are historical.

## Phase 7 — complete within the agreed scope

Authorized 2026-12-03 after accepted/committed/pushed Phase 6, clean starting HEAD ad47764a15f2ab5887ebed89f6c8197719dd3093. Final local matrix completed with the same three historical ForYou screenshot failures; other selected suites/builds/app screenshot verification/guards/formatting passed or were up-to-date as recorded. Fresh Activity recreation (1), delegated sync (1), in-memory Room (12) tests and both-app startup/core smoke passed on API 37. The user explicitly reported all six Phase 7 journeys PASS: 6 passed, 0 failed, 0 pending, 0 skipped. Results are specific to Phase 7; Phase 6 acceptance is not inherited. Phase 7 and the code migration are complete within the agreed scope. Phase 6 removal/628-classpath audit and temporary closure are carried from unchanged application/build inputs, not new Phase 7 executions. Phase 8 is deferred. See [Phase 7 report](../reports/Phase7_migration.report.md) and [final migration report](../reports/Final_migration.report.md). Earlier phase entries below are historical.

## Phase 6 — complete within the agreed scope

Authorized on 2026-12-03 from clean HEAD 7fe4a7caf2d5e96248ae5661eb33ca95fa9a6ab3. Unused Dagger convention/registration/catalog aliases removed; README/AGENTS DI metadata reconciled. Fresh metadata audit covers 628 compile/runtime/processor classpaths, including the convention build. No Dagger compiler/Hilt/Metro interop match; app SDK-owned Dagger runtime remains, Room KSP and Gradle javax service injection remain. The known app prod Android-test futures limitation persists. Normal builds, app/navigation tests, both guards/formatting, selected real-device recreation/delegated sync and fresh both-app runnable smoke passed. Common tests were up-to-date, not freshly executed. All temporary DI entries are closed with removal/native or never-activated evidence. The user explicitly reported all six Phase 6 manual journeys PASS: 6 passed, 0 failed, 0 pending, 0 skipped. Phase 6 is complete within the agreed scope. Results are specific to Phase 6; Phase 5 acceptance is not inherited. Historical ForYou failures and excluded checks retain their status. Phase 7 and skill creation are not started. See [Phase 6 report](../reports/Phase6_migration.report.md). Earlier phase entries below are historical. The user reported a minor lag on one fresh launch that could not be reproduced and considered it isolated and unrelated to DI migration. Emulator involvement and the cause/relationship to DI remain unconfirmed. This is a qualitative observation, not performance verification; performance checks remain excluded.

## Phase 5 — complete within the agreed scope

Authorized from clean committed HEAD bc878f55d61fdedccd2f0b9bf496d972ea3b5660. Native feature/framework/worker conversion and coordinated KClass creator-map changes are implemented. App demo/prod and Catalog builds, selected tests, both guards and formatting passed; real-device recreation/delegated sync and both-app runnable smoke passed. Three historical ForYou screenshot failures remain failures. The user explicitly reported all six Phase 5 manual journeys PASS: 0 failed, 0 pending, 0 skipped. Phase 5 is complete within the agreed scope; excluded checks and historical screenshot failures remain unverified/failed respectively. Phase 6 deletion/audit and reusable skill creation are not started. See [Phase 5 report](../reports/Phase5_migration.report.md). Earlier phase descriptions below are historical.


## Baseline and scope

Branch experiment/metro, HEAD d9af375c07ee2124c33c13a3f0a13f5b33ea8233; clean at initial execution, documentation-only edits carried on continuation. No application/build implementation changed.

User resolved the Firebase question: keep Firebase Performance 21.0.3 and any dependencies it needs. The target is native Metro for project-owned DI, removing project Dagger runtime API usage, processors, direct DI wiring and all temporary Metro Dagger interop. Third-party SDK transitives remain allowed. No Firebase replacement or dependency exclusion is authorized or needed.

## Completed technical discovery

- 87 matching Kotlin files fully read and assigned stable D001–D087 IDs; 183 search lines are not annotation counts.
- 38 Gradle scripts read; 34 main modules plus included convention module individually assigned.
- Five Component roots plus one Activity Subcomponent; seven ViewModel map entries; five assisted factories; four dagger.Lazy type sites.
- Fourteen direct Dagger convention applications and six inherited feature consumers; app/common/sync explicit test processors identified.
- Three custom qualifiers: NiaApplicationContext, Dispatcher, ApplicationScope. ApplicationScope qualifies a CoroutineScope, while Singleton and ActivityScope describe DI lifetimes.
- Production and fake bindings are explicitly selected; preserve this composition instead of adding broad auto aggregation.
- Plain Gradle javax injection in RootPlugin/Badging stays; Room KSP/protobuf/serialization remain independent.
- App startup, Activity child and JankStats, graph-local test storage, deferred networking/ImageLoader and typed worker owner contracts are behavior obligations.
- Navigation3 is the current implementation. Do not change it based on older generic instructions.

## Decisions and implementation handoff

| ID | Resolution |
|---|---|
| D01 | Metro 1.6.0 selected from published/tagged evidence; current JDK 21 meets plugin target, Kotlin 2.3.0 listed; actual AGP 9.3.2 compile is Phase 2 gate |
| D02 | Explicit DependencyGraph/GraphExtension and BindingContainer composition; preserve facade/module boundaries |
| D03 | common dispatcher pilot with legacy providers consumed by Metro and temporary Dagger-facing adapter; no scoped application service in pilot graph |
| D04 | Preserve existing Class map under temporary compatibility only if needed; coordinated native KClass conversion in Phase 5; keep creators deferred |
| D05 | Five assisted factories already have matching constructor/factory names; keep handwritten factories and AndroidX owner/extras contract |
| D06 | Direct/inherited conventions and test processors enumerated; source/read/dependency audit limitations disclosed |
| D07 | Representative automated baseline and both-app runtime smoke passed; manual scope agreed: six standard journeys; four extended checks excluded |

## Verification and limits

Prior baseline: app demo/prod + Catalog debug and common/navigation/app local tasks passed (23s; 1,100 tasks, 25 executed/91 cached/984 up-to-date). App/sync demo device-test APK, app screenshot and both guards passed (4s; 673 tasks, 4 executed/1 cached/668 up-to-date). App screenshot task was up-to-date; no fresh visual comparison claimed.

Both applications deployed/launched and responded to smoke interaction on Pixel_10_Pro_XL/API 37. This continuation changed docs only, so that runtime evidence remains applicable. Prod app compiled but was not runtime/backend-tested.

Representative resolved reports include production, test and processor configurations; prod app device-test futures constraints are unresolved BEFORE migration. No new code introduced the conflict. Report command exit 0 is not dependency resolution success. Full detail in dependency-audit.md.

Historical ForYou failures, ignored navigation test and prior Android 17 test-input reflection issue are carried historical evidence only, not independently reproduced here. API 37 CLI smoke worked; that does not prove Compose test-input compatibility. No SDK delivery, actual retry, full process death, performance or coverage-percentage claim.

## Phase 1 acceptance and exclusions

The user explicitly directed: “NO live messaging, NO backend retry, NO full process-death, and NO performance checks.” The six standard journeys in verification-strategy.md remain the manual scope for subsequent phases. Phase 1 is complete within this scope; excluded behavior remains unverified. The user also instructed not to start the next phase. No Phase 2 work or skill creation started.

## Phase 2 update

The user subsequently authorized Phase 2 from committed HEAD 57f59137ce8f60df2b002d57a85b72b93b889d39. The dispatcher pilot now exercises actual Metro Dagger interop without a second scoped service graph. Common tests, app demo/prod and Catalog builds, app unit tests, plugin validation, formatting and both guards passed. Both apps passed API 37 runtime smoke. Initial Java variant failure was corrected with root apply-false/plugin-ID-only convention; D8 OOM was resolved by command-only --max-workers=1 --no-parallel, without changing project memory settings. Interop runtime version selections are T08. The user reported all six manual journeys PASS, with no noticeable change, lag, jank or crashes. Phase 2 complete; no Phase 3 or skill work. These are qualitative user observations, not performance measurements.

See [Phase 2 report](../reports/Phase2_migration.report.md) for commands, evidence and remaining acceptance.

## Phase 3 update

Phase 3 authorized from clean HEAD 733dc4ae5869ae2241f576578549161816f9a14d. Production/test roots and Activity child are Metro-generated; existing application/worker/Activity ownership contracts remain. New active Class/KClass compatibility flag T05 preserves existing deferred creator semantics. Temporary T09 stable JVM name was attempted and removed; upstream plugin integration resolves the compile boundary. A genuine fake-storage sharing regression was caught by the existing graph test and resolved by Metro processing of the test provider module. Automated/runnable gates passed, and the user explicitly reported 6/6 manual journeys PASS on 2026-12-02 (0 failed, pending or skipped). Phase 3 complete within the agreed scope. Forced backend retry and all other previously excluded checks remain unverified. Detailed evidence is in the Phase 3 report; Phase 4 has not started.

See [Phase 3 report](../reports/Phase3_migration.report.md).

## Phase 4 update

Shared native conversion and root AppScope reconciliation passed automated/runnable gates. T06 dispatcher graph/legacy module removed; direct native dispatchers and graph scope/isolation tests pass. Core Kotlin source contains no Dagger/javax injection references. Native shared modules no longer apply Dagger or Metro interop; Room processor remains and 12 real-device in-memory DAO tests passed.

Both app variants/Catalog/test APKs and shared/app suites/screenshots passed; final guard delta is native Catalog cleanup. Activity recreation and delegated sync passed on API 37. Both apps passed fresh startup/core interaction without clearing data. All six Phase 4 user journeys explicitly passed on 2026-12-02 (0 failed, 0 pending, 0 skipped); Phase 4 is complete within the agreed scope. Excluded checks remain unverified. Automatic review rejected worker-area NiaWorkerFactory/SyncWorkerModule edits as Phase 5 scope; retaining those unchanged avoids crossing the boundary. Phase 5 has not started; temporary app/sync/feature compatibility still active. User feedback: insert new imports directly in correct alphabetical order; record this as an execution preference for subsequent work.

See [Phase 4 report](../reports/Phase4_migration.report.md) for exact commands, logs, cache state and scope.
