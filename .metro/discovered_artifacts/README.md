# Discovery index — Phase 1

Technical discovery and representative baseline work finished on 2026-12-01 at experiment/metro, d9af375c07ee2124c33c13a3f0a13f5b33ea8233. Phase 1 is complete with the six standard journeys as the later manual scope. The user excludes live messaging, backend retry, full process-death and performance checks. Phase 2 complete: implementation, automated checks, both-app smoke and 6/6 user manual journeys passed. See [Phase 2 report](../reports/Phase2_migration.report.md). Phase 3 complete: root cutover, automated/runnable gates and all six user manual journeys passed. See [Phase 3 report](../reports/Phase3_migration.report.md). Phase 4 complete: shared native conversion, automated/runnable gates and all six explicit user manual passes. See [Phase 4 report](../reports/Phase4_migration.report.md). No Phase 5 or reusable skill creation.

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
