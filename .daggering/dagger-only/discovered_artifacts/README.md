# Phase 1 discovery index

Inspected 2026-11-29 on `experiment/pure-dagger`, HEAD `2982e63cb691ad49cd009aab43dc206fee6699c2`. Phase 1 is complete and its plan update was approved/applied. The measurements below preserve discovery-time evidence. Phase 2 is complete: automated checks passed and the user confirmed all five manual journeys passed, with equivalent observed behavior and no duplicate content or crashes in either application. See [Phase 2 migration report](../reports/Phase2_migration.report.md).

| Artifact                                                  | Purpose                                                                                                                                                                                   |
|-----------------------------------------------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| [Hilt inventory](hilt-usage-inventory.md)                 | 109 stable file entries, all matching sites and per-file alternatives; includes nine additional feature Gradle verification entries beyond the 100 files matching the initial text search |
| [Reusable Dagger inventory](reusable-dagger-inventory.md) | Exact retained binding/injection annotations and counts                                                                                                                                   |
| [Dependency audit](dependency-audit.md)                   | 7 library aliases, 2 plugin aliases, 3 version keys, direct/inherited consumers, Dagger additions and retention conditions                                                                |
| [Replacement map](pure-dagger-alternatives.md)            | Per-ID plain Dagger route, final graph proposal and intermediate compatibility                                                                                                            |
| [Dagger and Hilt official guides](dagger-guides.md)       | Verified source URLs, retrieval date, notes and inventory mapping                                                                                                                         |
| [Module phase assignments](module-phase-assignments.md)   | All 36 modules, source metrics, complexity, dependencies, groups, test commands and manual journeys                                                                                       |
| [Hilt retention register](hilt-retention-register.md)     | Eight intermediate boundaries and cleanup conditions; R01 adapters implemented during Phase 2                                                                                                     |
| [Findings](findings.md)                                   | Baseline, reconciled counts, behavior obligations, risks and open decisions                                                                                                               |
| [Phase 6 review report](../reports/Phase6_migration.report.md) | Independent concern/dependency ledger, current graph evidence, user decisions and Phase 7 handoff |

## Current migration status

Phases 2–5 are complete within the agreed scope. User-confirmed manual results were five, six, six and seven passes respectively; production messaging was explicitly skipped in Phase 5. Earlier reports preserve the detailed implementation and validation history.

Phase 6 independently reviewed the remaining concerns against current source. All temporary runtime/test adapters and bootstrap paths are removed or replaced, and no cross-module migration blocker remains. Discovery proposal/assignment text is now clearly historical. Targeted graph/build/test/dependency/formatting validation succeeded, with cache reuse disclosed. See the [Phase 6 report and concern ledger](../reports/Phase6_migration.report.md).

Only unused Hilt catalog declarations await Phase 7 approval; the guarded app/Catalog runtime baselines contain ordinary Dagger and no Hilt. Known historical ForYou failures, Android 17 test-input compatibility and the accepted messaging/other verification limits remain recorded. Phase 6 changed documentation only; Phase 7 has not started.

## Counting and inspection scope

309 Kotlin module source files (29,629 whole-file lines) with IDE-reported counts; tests included, generated code excluded. The 310th matched `.kt` file is the root `spotless/copyright.kt` license template (17 lines), not a module source file. Active test methods total 258: 181 local, 62 instrumented, 15 benchmarks/profiles. Parameterization can multiply runtime case counts. No Java files found. There are 35 main Gradle modules plus one included-build convention module; root aggregator projects are not counted as modules.

Inventory IDs identify files; annotations and calls are separate counts and must not be summed as files. Both demo/prod source alternatives count separately. Test-support libraries have main source sets but are classified as test infrastructure. The 317 initial text matches included 54 historical plan lines; filtering those left 263 matching lines in 100 files. Full source inspection supplemented annotations/calls that do not contain the Hilt word. Some initial snippets were truncated, so code entries use full IDE-buffer reads.

The IDE search did not reliably apply requested glob exclusions; results were filtered by actual path. Generated build output and AI-excluded directories were not bypassed. No dependency-resolution/coverage/test freshness claims are made. See findings.md for limitations and historical test baseline. Current app behavior confirmed by the user is the acceptance baseline.
