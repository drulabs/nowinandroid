# Phase 1 discovery index

Inspected 2026-11-29 on `experiment/pure-dagger`, HEAD `2982e63cb691ad49cd009aab43dc206fee6699c2`. Discovery artifacts are prepared; plan update awaits user review. No migration phase, build, test or device action was executed.

| Artifact                                                  | Purpose                                                                                                                                                                                   |
|-----------------------------------------------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| [Hilt inventory](hilt-usage-inventory.md)                 | 109 stable file entries, all matching sites and per-file alternatives; includes nine additional feature Gradle verification entries beyond the 100 files matching the initial text search |
| [Reusable Dagger inventory](reusable-dagger-inventory.md) | Exact retained binding/injection annotations and counts                                                                                                                                   |
| [Dependency audit](dependency-audit.md)                   | 7 library aliases, 2 plugin aliases, 3 version keys, direct/inherited consumers, Dagger additions and retention conditions                                                                |
| [Replacement map](pure-dagger-alternatives.md)            | Per-ID plain Dagger route, final graph proposal and intermediate compatibility                                                                                                            |
| [Dagger and Hilt official guides](dagger-guides.md)       | Verified source URLs, retrieval date, notes and inventory mapping                                                                                                                         |
| [Module phase assignments](module-phase-assignments.md)   | All 36 modules, source metrics, complexity, dependencies, groups, test commands and manual journeys                                                                                       |
| [Hilt retention register](hilt-retention-register.md)     | Eight planned intermediate boundaries and cleanup conditions; no adapters implemented                                                                                                     |
| [Findings](findings.md)                                   | Baseline, reconciled counts, behavior obligations, risks and open decisions                                                                                                               |

## Counting and inspection scope

309 Kotlin module source files (29,629 whole-file lines) with IDE-reported counts; tests included, generated code excluded. The 310th matched `.kt` file is the root `spotless/copyright.kt` license template (17 lines), not a module source file. Active test methods total 258: 181 local, 62 instrumented, 15 benchmarks/profiles. Parameterization can multiply runtime case counts. No Java files found. There are 35 main Gradle modules plus one included-build convention module; root aggregator projects are not counted as modules.

Inventory IDs identify files; annotations and calls are separate counts and must not be summed as files. Both demo/prod source alternatives count separately. Test-support libraries have main source sets but are classified as test infrastructure. The 317 initial text matches included 54 historical plan lines; filtering those left 263 matching lines in 100 files. Full source inspection supplemented annotations/calls that do not contain the Hilt word. Some initial snippets were truncated, so code entries use full IDE-buffer reads.

The IDE search did not reliably apply requested glob exclusions; results were filtered by actual path. Generated build output and AI-excluded directories were not bypassed. No dependency-resolution/coverage/test freshness claims are made. See findings.md for limitations and historical test baseline. Current app behavior confirmed by the user is the acceptance baseline.
