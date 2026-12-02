# Discovery index — Phase 1

## Phase 8 — reusable skill complete

Explicitly authorized 2026-12-03 after accepted/committed Phase 7, starting from clean HEAD ec0204ea948b288d27def2a49c327fe31196b681. Created the generic [Dagger-to-Metro migration skill](../skills/dagger-to-metro-migration/SKILL.md), two references and four reporting templates. Structural validation, relative links, generic-content scan and local scenario review passed; no independent trial migration is claimed. See [Phase 8 report](../reports/Phase8_migration.report.md) and [final addendum](../reports/Final_migration.report.md). Only documentation/skill files changed: Phase 7 runnable evidence and Phase 6 removal audit/temporary closure are carried, not rerun. No new temporary DI entry or application manual pass. Prior failures, exclusions and unresolved audit branches remain unchanged. Earlier phase sections below are historical.

## Phase 7 — complete within the agreed scope

Authorized 2026-12-03 after accepted/committed/pushed Phase 6, clean starting HEAD ad47764a15f2ab5887ebed89f6c8197719dd3093. Final local matrix completed with the same three historical ForYou screenshot failures; other selected suites/builds/app screenshot verification/guards/formatting passed or were up-to-date as recorded. Fresh Activity recreation (1), delegated sync (1), in-memory Room (12) tests and both-app startup/core smoke passed on API 37. The user explicitly reported all six Phase 7 journeys PASS: 6 passed, 0 failed, 0 pending, 0 skipped. Results are specific to Phase 7; Phase 6 acceptance is not inherited. Phase 7 and the code migration are complete within the agreed scope. Phase 6 removal/628-classpath audit and temporary closure are carried from unchanged application/build inputs, not new Phase 7 executions. Phase 8 is deferred. See [Phase 7 report](../reports/Phase7_migration.report.md) and [final migration report](../reports/Final_migration.report.md). Earlier phase entries below are historical.

## Phase 6 — complete within the agreed scope

Authorized on 2026-12-03 from clean HEAD 7fe4a7caf2d5e96248ae5661eb33ca95fa9a6ab3. Unused Dagger convention/registration/catalog aliases removed; README/AGENTS DI metadata reconciled. Fresh metadata audit covers 628 compile/runtime/processor classpaths, including the convention build. No Dagger compiler/Hilt/Metro interop match; app SDK-owned Dagger runtime remains, Room KSP and Gradle javax service injection remain. The known app prod Android-test futures limitation persists. Normal builds, app/navigation tests, both guards/formatting, selected real-device recreation/delegated sync and fresh both-app runnable smoke passed. Common tests were up-to-date, not freshly executed. All temporary DI entries are closed with removal/native or never-activated evidence. The user explicitly reported all six Phase 6 manual journeys PASS: 6 passed, 0 failed, 0 pending, 0 skipped. Phase 6 is complete within the agreed scope. Results are specific to Phase 6; Phase 5 acceptance is not inherited. Historical ForYou failures and excluded checks retain their status. Phase 7 and skill creation are not started. See [Phase 6 report](../reports/Phase6_migration.report.md). Earlier phase entries below are historical.

## Phase 5 — complete within the agreed scope

Authorized from clean committed HEAD bc878f55d61fdedccd2f0b9bf496d972ea3b5660. Native feature/framework/worker conversion and coordinated KClass creator-map changes are implemented. App demo/prod and Catalog builds, selected tests, both guards and formatting passed; real-device recreation/delegated sync and both-app runnable smoke passed. Three historical ForYou screenshot failures remain failures. The user explicitly reported all six Phase 5 manual journeys PASS: 0 failed, 0 pending, 0 skipped. Phase 5 is complete within the agreed scope; excluded checks and historical screenshot failures remain unverified/failed respectively. Phase 6 deletion/audit and reusable skill creation are not started. See [Phase 5 report](../reports/Phase5_migration.report.md). Earlier phase descriptions below are historical.


Technical discovery and representative baseline work finished on 2026-12-01 at experiment/metro, d9af375c07ee2124c33c13a3f0a13f5b33ea8233. Phase 1 is complete with the six standard journeys as the later manual scope. The user excludes live messaging, backend retry, full process-death and performance checks. Phase 2 complete: implementation, automated checks, both-app smoke and 6/6 user manual journeys passed. See [Phase 2 report](../reports/Phase2_migration.report.md). Phase 3 complete: root cutover, automated/runnable gates and all six user manual journeys passed. See [Phase 3 report](../reports/Phase3_migration.report.md). Phase 4 complete: shared native conversion, automated/runnable gates and all six explicit user manual passes. See [Phase 4 report](../reports/Phase4_migration.report.md). Phase 5 implementation/runnable checks and explicit 6/6 user manual acceptance are complete within the agreed scope. No reusable skill creation.

| Record | Outcome |
|---|---|
| [Dagger usage inventory](dagger-usage-inventory.md) | 87 stable file IDs and exact source sites; generated/cache exclusions explicit |
| [Module assignments](module-phase-assignments.md) | 35 individual modules, primary phases, direct dependency edges and cross-phase work |
| [Native alternatives](metro-alternatives.md) | Explicit Metro graph/container/factory route and concrete dispatcher interop pilot |
| [Metro guide](metro-guide.md) | Selected 1.6.0, tagged sources, current-toolchain compatibility evidence and Phase 2 compile gate |
| [Dependency audit](dependency-audit.md) | Direct/inherited consumers, 19 representative configuration reports, Firebase boundary and prod test constraint limitation |
| [Temporary register](temporary-solution-register.md) | Planned T01–T07; permanent SDK and Gradle exceptions E01/E02 |
| [Findings](findings.md) | Reconciled decisions, risks and remaining acceptance question |
| [Verification strategy](verification-strategy.md) | Actual task names/baselines, runnable-app gate and concrete manual routes |
| [Phase 1 report](../reports/Phase1_migration.report.md) | Commands/logs/cache state, observed runtime smoke, limits and next-phase edits |

Firebase Performance 21.0.3 and any required transitives stay unchanged as explicitly directed by the user. Complete project-owned Dagger DI and Metro interop removal remains the target; zero Dagger bytes/artifacts across SDKs is not a goal.

87 matching Kotlin files and 38 Gradle scripts were fully read; related owner/factory/framework/test/CI/configuration records inspected. Search lines, files, annotation declarations and executed test counts are separate measures. These are Phase 1 counts. Phase 2 additions and actual Metro compilation evidence are recorded in the inventory and Phase 2 report. No coverage percentage or complete every-file byte audit is claimed. Build-output/test-result directories remain AI-excluded; no bypass attempted.
