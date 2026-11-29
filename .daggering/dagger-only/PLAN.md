# Pure Dagger conversion and Hilt removal

**✅ Migration complete — all seven phases completed within the agreed verification scope.** Automated checks and all six final user manual journeys passed. Production messaging remains skipped; actual backend retry, device-wide process death, unverified backend/message delivery and performance are not claimed. See the [final migration report](reports/Final_migration.report.md) and [Phase 7 report](reports/Phase7_migration.report.md).

## Purpose

Create a working, explicit Dagger implementation of Now in Android on `experiment/pure-dagger`. This establishes a plain Dagger baseline for learning and experimenting with a later Dagger-to-Metro migration. Removing Hilt first separates Android integration work from the later DI framework migration and makes component ownership, scopes, factories, and graph assembly visible.

This is an educational experiment, not a claim that the upstream project's use of Hilt should change. Preserve application behavior, feature boundaries, demo/prod bindings, lifecycle semantics, and testability. Metro adoption is outside this plan's current scope.

## Execution agreement

- This file is a plan only. Creating it does not authorize executing any phase.
- Execute a phase only when the user requests it. Do not automatically advance to another phase.
- Phases 2–5 define four module migration groups. Phase 1 will supply concrete module assignments and implementation details; do not execute migration while planning or discovering.
- Update this plan after each authorized phase with evidence, artifact links, decisions, unresolved questions, and any changes needed for later work.
- Keep application and build code in the existing project modules. Store migration records under `.daggering/dagger-only/`.
- Retain useful plain Dagger and `javax.inject` constructs; distinguish them from Hilt-specific infrastructure before proposing removal.
- Preserve the current working app as the behavioral acceptance baseline. Navigation, features, state restoration, persistence, lifecycle behavior, deep links, and background sync must remain equivalent. Resolve migration regressions before declaring completion; compilation alone is insufficient.

## Phase overview

| Phase | Scope                                                                                                           | Status                                                            |
|-------|-----------------------------------------------------------------------------------------------------------------|-------------------------------------------------------------------|
| 1     | Discovery: inventoried Hilt, mapped plain Dagger alternatives, collected official guidance and assigned modules | ✅ Complete; discovery only                                       |
| 2     | Module migration group 1: low-complexity foundations (8 modules)                                                | ✅ Complete; automated and manual verification passed             |
| 3     | Module migration group 2: shared data and service bindings (6 modules)                                          | ✅ Complete; automated and manual verification passed |
| 4     | Module migration group 3: feature and lifecycle integration (11 modules)                                        | ✅ Complete; manual checks passed; known test limitations recorded |
| 5     | Module migration group 4: application integration and remaining module migration (11 modules)                   | ✅ Complete; seven manual passes; production messaging skipped by user |
| 6     | Review reports, resolve residues and cross-phase dependency bottlenecks                                         | ✅ Complete; no active migration blocker; limits and Phase 7 cleanup recorded |
| 7     | Workspace verification, approved remaining dependency cleanup, and final reporting | ✅ Complete; approved cleanup, automated checks and all six final manual journeys passed; limits recorded |

## Phase 1: Discovery ✅

### Objective and boundaries

Produce an auditable inventory of all Hilt usage and the work required to replace it with plain Dagger. Phase 1 is read-only with respect to application source, build configuration, manifests, dependencies, and tests. Its writes are limited to discovery documents and updates to this plan. Do not remove dependencies, change annotations, introduce components, fix tests, or migrate call sites during discovery.

Create `discovered_artifacts/` when Phase 1 executes. Its planned documents are listed below; links describe intended outputs and do not indicate existing findings.

### 1. Establish the inspected baseline

- Record branch, commit, date, working-tree state, and relevant toolchain/DI dependency versions.
- Respect unsaved IDE buffers and existing user changes when inspecting sources.
- Enumerate Gradle modules, source sets, flavors, test-support modules, included build logic, and relevant repository instructions.
- Treat earlier conversational counts as preliminary context; revalidate against the checkout inspected during Phase 1.
- Record inspection limitations, excluded paths, generated-source boundaries, and anything that could not be verified.
- Do not rerun tests solely to rediscover the earlier baseline unless the user requests it or a later phase requires it.

### 2. Identify and log every Hilt usage site

Search production, flavor-specific, local-test, instrumented-test, test-support, build-logic, manifest, resource, CI, configuration, and documentation files. Inspect indirect usage through convention plugins and helper functions as well as direct imports.

For each site, record a stable inventory ID, category, module, source set/flavor, file path and line or symbol, exact API/annotation/configuration, current responsibility, related sites, proposed plain Dagger replacement, lifecycle/scope requirements, and migration or validation considerations. Use one entry per site, or an explicit list of every location where grouping repeated sites is clearer. Do not substitute representative examples for a complete inventory.

Categorize at least:

- Application bootstrap: `@HiltAndroidApp`, generated base-class expectations, application injection timing.
- Android entry points: `@AndroidEntryPoint`, activities, services, test activities, and any other framework components found.
- Graph assembly: `@InstallIn`, standard/custom Hilt components, entry-point interfaces/accessors, Hilt scopes, context qualifiers, and module visibility across Gradle boundaries.
- ViewModels: `@HiltViewModel`, `hiltViewModel`, default activity factories, assisted factories/callbacks, runtime navigation arguments, keys, owner selection, and saved-state integration.
- Background work: `@HiltWorker`, `HiltWorkerFactory`, delegated worker lookup, worker parameters, initialization/configuration, and worker testing.
- Tests: `@HiltAndroidTest`, rules, test applications/runners, `@TestInstallIn`, replacement modules, bind-value/uninstall/custom-test annotations if present, Robolectric configuration, helper activities, and manifest wiring.
- Build integration: Hilt convention plugins, compiler configurations, AndroidX integrations, version catalog aliases, root/module plugin declarations, and dependency baselines or generated-artifact exclusions.
- Remaining references: documentation, workflow scripts, report filters, and any usages outside these categories.

Separately inventory reusable Dagger facilities (`@Inject`, `@Module`, `@Binds`, `@Provides`, scopes, qualifiers, assisted injection, `Provider`, `Lazy`, and multibindings). Explain which remain unchanged so they are not incorrectly counted as Hilt removals. Exclude generated code from handwritten-site counts, but document relevant generated behavior that must be replaced.

### 3. Audit dependency and plugin removal

Inspect `gradle/libs.versions.toml` and all consumers, including convention plugins and test configurations.

- List every Hilt-specific library alias, plugin alias, and version key proposed for removal, with its coordinates and usage locations.
- Cover Dagger Hilt runtime/core/compiler/testing, AndroidX Hilt ViewModel/Compose and WorkManager integrations, their processors, and the project-owned Hilt convention plugin.
- Check whether version keys or ancillary dependencies have other consumers before suggesting deletion. Do not remove KSP globally: other processors may still require it.
- Separate removal candidates from dependencies to retain and plain Dagger runtime/compiler additions or replacements.
- Record variant-specific and test-specific requirements and the condition under which each removal becomes safe.
- Do not edit the version catalog or build configuration in this phase.

### 4. Map each usage site to a plain Dagger alternative

Each inventory entry must have a proposed replacement or an explicitly documented open decision. Connect related sites into coherent replacement flows rather than suggesting isolated annotation substitutions.

Evaluate:

- An explicit application component and factory with bound application/context instances and deliberate initialization order.
- Activity subcomponents or equivalent graph boundaries, activity instance bindings, and safe component ownership without retaining destroyed activities.
- Explicit framework member injection and correct injection timing.
- Project-owned context qualifiers and scopes where needed, while retaining standard singleton semantics.
- Explicit module inclusion and demo/prod selection; public facade modules or other appropriate solutions for cross-module visibility.
- Lifecycle-aware ViewModel factories, multibinding where useful, existing Dagger assisted factories, navigation-entry keys/owners, and saved-state restoration.
- A Dagger-backed worker factory and application graph access contract; preserve delegated-work behavior or document an alternative for later review.
- Explicit test components/factories, fake bindings, runner/application setup, and replacement of Hilt rules and helper activities.
- Dagger compiler wiring and convention-plugin changes needed to process all relevant production and test source sets.

Explain why each alternative fits the existing architecture, which behavior it must preserve, and what later validation would demonstrate equivalence. Do not add `dagger.android` by default; if discovery reveals a reason to consider it, document the tradeoff for a later decision.

### 5. Collect relevant official Dagger and Hilt guidance

During execution, retrieve and verify current primary sources from official Dagger and Hilt documentation and relevant official Android documentation. Select Dagger guides based on the discovered sites, including core graph construction, component factories/bound instances, scopes/subcomponents, module assembly, assisted injection, multibindings, members injection, and Android/ViewModel integration where relevant.

Include official Hilt documentation covering generated components and their lifetimes, default bindings, scopes, module installation, Android entry points and injection timing, entry-point accessors, ViewModels and assisted creation, WorkManager integration, testing, and migration guidance where relevant. Use these sources to identify the responsibilities Hilt currently handles and map them to explicit plain Dagger replacements while preserving behavior. Check the direction and applicability of migration guides: do not assume guidance for adopting Hilt is a supported reverse-migration procedure. Document project-specific Hilt-to-Dagger steps as proposed design, supported by the relevant official sources.

Store the Hilt guide links and summarized findings alongside the Dagger guidance in `discovered_artifacts/dagger-guides.md`, cross-referenced to the usage inventory and replacement map.

Save a local guide index and concise topic notes under `discovered_artifacts/`. For each source, record its title, canonical URL, retrieval date, relevant sections, inventory IDs it informs, and a project-specific explanation. Prefer summarized guidance and short attributed excerpts over copying entire guides. Clearly distinguish documentation statements from proposed project design. Record inaccessible or version-sensitive guidance as unresolved rather than guessing.

### 6. Categorize modules into migration Phases 2–5

- Build a complete module matrix, including modules without direct Hilt usage, test-support modules, and build conventions. Record each module's source-file count, source lines where useful, Hilt site counts/categories, dependency relationships, and test coverage available for validation. Source metrics must exclude generated code and build outputs.
- Rate complexity as low, medium, or high with a short rationale. Prioritize Hilt surface area, Android lifecycle/assisted creation, graph connectivity, flavor differences, and test replacement complexity over raw size. State the counting rules; do not imply an unmeasured metric is exact.
- Assign every module to exactly one primary phase among 2–5. Mark modules needing no DI changes as verification-only in their assigned phase. Balance achievable migration batches rather than forcing equal module counts.
- Use the group themes below as an initial ordering, then adjust based on actual graph dependencies. Document why any complex prerequisite must move earlier.
- Account for the intermediate app graph: removing `@InstallIn` can disconnect bindings still consumed by Hilt. Specify explicit Dagger graph wiring or a narrow, temporary compatibility module for each affected boundary so the app remains functional after every phase.
- For shared build logic/catalog changes, assign a primary owning phase and list any prerequisite edits needed in earlier phases. Cross-phase wiring changes are permitted only when necessary to integrate that phase's modules; record them explicitly rather than silently expanding scope.
- Track each planned temporary Hilt dependency/bridge with its location, reason, consuming modules, removal condition, owning cleanup phase, and verification needed. Target removal during Phases 2–5; carry any unresolved cross-phase dependencies into Phase 6 with explicit evidence. Phase 7 audits the final state and requests approval for remaining Hilt dependency removal.
- Populate the module assignment, prerequisites, scope, automated test targets, and manual journeys for Phases 2–5 in this plan using the discovered evidence. Do not perform the migrations.

### 7. Write discovery artifacts

Planned outputs relative to this file:

| Document                                                                         | Contents                                                                                  |
|----------------------------------------------------------------------------------|-------------------------------------------------------------------------------------------|
| [Discovery index](discovered_artifacts/README.md)                                | Baseline, inspection scope, counts and counting rules, document index, limitations        |
| [Hilt usage inventory](discovered_artifacts/hilt-usage-inventory.md)             | Complete categorized site inventory, including tests and build configuration              |
| [Dependency audit](discovered_artifacts/dependency-audit.md)                     | Catalog/plugin removal candidates, consumers, retained dependencies, Dagger replacements  |
| [Plain Dagger replacement map](discovered_artifacts/pure-dagger-alternatives.md) | Alternatives linked to every inventory ID, graph/lifecycle relationships, open decisions  |
| [Official guide notes](discovered_artifacts/dagger-guides.md)                    | Verified primary-source links, retrieval dates, concise notes mapped to project needs     |
| [Module phase assignments](discovered_artifacts/module-phase-assignments.md) | Complete module matrix, complexity rationale, Phase 2–5 ownership, graph prerequisites, verification-only modules |
| [Temporary Hilt retention register](discovered_artifacts/hilt-retention-register.md) | Planned and later actual Hilt dependencies/bridges, justification, consumers, cleanup phase and removal conditions |
| [Findings and open questions](discovered_artifacts/findings.md)                  | Key findings, migration constraints, risks, decisions needed, proposed validation targets |

Create additional topic documents if needed for readability and link them from the discovery index. Keep artifact links relative and source locations navigable. Preserve inventory IDs as the plan evolves.

### 8. Reconcile and update this plan

- Cross-check imports, annotations, API calls, catalog consumers, convention plugins, and test/manifest wiring so indirect usage is accounted for.
- Reconcile per-category totals with the inventory and explicitly distinguish declarations, call sites, source files, modules, flavor alternatives, and generated artifacts.
- Ensure every usage site has a replacement or a named unresolved decision; identify reusable Dagger code separately.
- Mark Phase 1 complete only when its deliverables and cross-checks are finished, or record the precise incomplete portions and blockers.
- Replace the pending summary below with verified counts, affected modules, dependency changes proposed, principal replacement decisions, inspection limitations, and links to completed artifacts.
- Stop after reporting discovery results and the concrete four-group assignment. Await an explicit request to execute a migration phase.

### Completion criteria

- [x] Baseline and inspection scope recorded.
- [x] All discovered Hilt sites logged and categorized with source locations.
- [x] Version catalog, plugins, processors, and indirect consumers audited.
- [x] Every site mapped to a plain Dagger alternative or explicit open decision.
- [x] Relevant official guides verified and summarized locally with attribution.
- [x] Every module assigned to Phase 2, 3, 4, or 5 with complexity rationale, prerequisites, and validation targets.
- [x] Intermediate graph wiring and temporary Hilt retention/removal conditions documented.
- [x] Phases 2–5 refined from discovery evidence without executing migrations.
- [x] Discovery documents created and cross-linked.
- [x] Counts reconciled and limitations documented.
- [x] Plan updated with verified findings and artifact links.
- [x] Application, build, manifest, and test files remain unchanged by Phase 1.

## Phase 1 findings summary

Discovery inspected `experiment/pure-dagger` at `2982e63cb691ad49cd009aab43dc206fee6699c2` on 2026-11-29. Application, build, manifest and test files were not changed; no builds, tests or device actions were run. The existing plan had staged/unstaged changes, preserved during discovery.

- 36 build modules: 35 main modules plus included build-logic:convention. 309 Kotlin module source files (29,629 whole-file lines), plus a root Spotless copyright template. 258 active test methods are source counts, not executed results or coverage.
- Hilt inventory: 1 application, 3 Android entry-point classes (one test helper), 7 ViewModels, 1 worker, 1 entry-point interface, 19 InstallIn declarations, 4 TestInstallIn replacements, 8 ApplicationContext uses, 7 HiltAndroidTest classes, and 7 hiltViewModel call sites. Counts overlap by file/category.
- Dependency candidates: 7 Hilt library aliases, 2 plugin aliases, and 3 version keys. Preserve ordinary Dagger bindings/assisted injection/Lazy, javax.inject, and Room KSP. Current official setup examples can be newer than pinned dependencies; validate versions during implementation.
- Module groups: Phase 2 has 8 foundations; Phase 3 has 6 data modules; Phase 4 has 11 feature modules; Phase 5 has 11 application/sync/test/build modules. Necessary cross-phase wiring is explicit in the module matrix.
- Preserve the single active application graph during intermediate phases using narrow compatibility adapters. Fake module replacement, Navigation3 owner/saved-state behavior, persisted worker identity, and injection timing are the main migration constraints. News/fixture text mentioning Hilt stays unchanged.

Artifacts: [discovery index](discovered_artifacts/README.md), [Hilt inventory](discovered_artifacts/hilt-usage-inventory.md), [reusable Dagger inventory](discovered_artifacts/reusable-dagger-inventory.md), [dependency audit](discovered_artifacts/dependency-audit.md), [replacement map](discovered_artifacts/pure-dagger-alternatives.md), [official Dagger/Hilt guides](discovered_artifacts/dagger-guides.md), [module assignments and validation journeys](discovered_artifacts/module-phase-assignments.md), [retention register](discovered_artifacts/hilt-retention-register.md), and [findings/limitations](discovered_artifacts/findings.md).

Exact edit sequences and final factory/facade design choices remain for concrete migration planning. Phases 2–7 are not executed.

## Phases 2–5: Module migration

Phase 1 supplies the module assignments, dependency boundaries, planned test targets and manual journeys in [module-phase-assignments.md](discovered_artifacts/module-phase-assignments.md). The scopes below are assigned but exact edit sequences remain for concrete migration planning. Execute only the phase explicitly requested. Phase 2 is complete. Phase 3 is complete with automated and user-confirmed manual verification passed; Phases 4–7 have not started.

### Shared requirements for every migration phase

**Scope and implementation**

- Before execution, identify assigned modules, inventory IDs, prerequisites, necessary cross-module integration edits, and validation targets from Phase 1. Refresh discovery if source changes have made it stale.
- Migrate Hilt usage in the assigned modules to the documented plain Dagger equivalents, including production, flavor, test, manifest, and Gradle usage. Retain reusable Dagger facilities and preserve existing behavior and lifetimes.
- Remove module Hilt runtime/testing/compiler dependencies and plugin applications when safe, including dependencies added indirectly by convention plugins. Preserve processors required by other libraries.
- If a Hilt dependency or compatibility bridge is still needed for the intermediate app to function, keep the minimum required surface and record its exact location, reason, consumer, cleanup phase, and removal condition in both the phase report and retention register. Do not describe such a module as fully Hilt-free.
- Remove catalog aliases/version keys and shared configuration only after their remaining consumers have been eliminated. Phase 5 owns module integration cleanup; Phase 6 resolves cross-phase residues and Phase 7 owns the final audit and approval for any remaining Hilt dependency removal.

**Migration report**

Create `reports/PhaseN_migration.report.md` during execution, where N is 2, 3, 4, or 5. Create the reports directory as needed. Include:

- Baseline commit/date, assigned modules and inventory IDs, actual scope, and completion status.
- Files **modified**, **deleted**, and **created**, with links and a short purpose for each; distinguish pre-existing user changes from migration changes.
- Design decisions, graph/lifecycle changes, alternatives considered where material, and necessary edits outside the assigned modules.
- Dependencies/plugins removed, added, or retained; all temporary Hilt bridges and their cleanup conditions.
- Concerns requiring later review, their affected behavior, owner/target phase, and how they will be resolved.
- Automated and manual test plans and results, exact commands/variants, pass/failure/skipped status, known baseline failures, blockers, and evidence/report locations. Never count planned or unrun tests as passing.
- Final grep verification: patterns, search paths, exclusions, results, and an explanation for every remaining match.

**Automated test plan**

- Compile the assigned modules and consuming application graph, covering demo/prod differences with relevant build targets. A successful isolated module compilation alone does not prove graph integration.
- Run affected local tests and relevant DI graph/factory tests. Run affected instrumented or screenshot tests when applicable and the required environment is available. Do not generate or commit screenshot baselines from the workstation.
- Add or adapt meaningful tests for changed graph ownership, injected instances, scopes, assisted arguments, ViewModel owner/key and saved-state behavior, or worker creation as appropriate to the phase.
- Compare failures with the recorded baseline; diagnose new failures. Record unavailable device/report access or other limitations precisely. Preserve unrelated baseline failures as explicit unresolved evidence rather than silently fixing them.

**Manual test plan**

- Include a concrete navigation guide in each phase report: build/flavor and device setup, launch state, destination, taps/actions, expected result, and the affected classes or injection paths exercised.
- Cover the relevant user journeys and lifecycle transitions: for example following a topic, opening topic details with different IDs, bookmarks, search, settings, rotation/recreation, or background sync when those paths are affected. Tailor the journeys to actual assigned modules rather than requiring unrelated checks.
- After automated checks and implementation are ready, ask the user to run the documented journeys and report results. Mark manual validation as pending until the user responds; distinguish implementation complete from fully validated. Do not automatically execute the next phase while awaiting feedback.

**Final grep verification**

- Search all files of assigned modules, including Gradle scripts, test sources, manifests, resources, and configuration. Also search touched root/catalog/convention files and check the remaining repository-wide Hilt inventory for unexpected new or overlooked references.
- Cover case-insensitive `hilt` references, `dagger.hilt` / `androidx.hilt` APIs, plugin IDs and catalog aliases, Hilt-specific annotations, entry-point accessors, test runners/rules, and generated-base-class names. Follow discovered aliases/helpers so renaming cannot hide a retained dependency.
- Exclude generated/build output, Git internals, and historical planning/report text from the code-removal pass; record those exclusions and classify documentation references separately. Do not require removal of ordinary Dagger or `javax.inject` imports.
- Require zero unexplained matches. In Phases 2–4, every necessary retained Hilt match must link to an active retention-register entry. By Phase 5, record all remaining project-wide Hilt usage and unresolved retention entries for Phase 6 review; do not hide or mark them resolved merely to close a module group. Phase 7 establishes the final verified removal state; explain purely historical documentation matches separately.

**Phase closeout**

- Update inventory statuses, retention register, report, phase summary, and the next phase's prerequisites using actual findings.
- Mark implementation, automated verification, manual verification, and open concerns separately. Do not mark the phase fully complete while required validation remains pending or blocked.
- Stop and report the outcome; later phases require a separate execution request.

### Phase 2: Migration group 1 — low-complexity foundations ✅

- **Modules (8):** `:core:common`, `:core:datastore-proto`, `:core:designsystem`, `:core:domain`, `:core:model`, `:core:navigation`, `:core:screenshot-testing`, `:lint`.
- **Intent:** Start with low-risk bindings/constructor-injected foundations and establish the plain Dagger build and graph conventions needed by the first group.
- **Prerequisites:** Phase 1 inventory, module matrix, replacement map, and intermediate graph wiring design.
- **Integration focus:** Keep current consumers resolvable while introducing explicit module inclusion and any minimal temporary Hilt adapter required by the app.
- **Testing focus:** Affected binding/factory tests, scoped instance behavior where applicable, consuming app compilation, and manual journeys reaching the migrated dependencies.
- **Report:** [Phase 2 migration report](reports/Phase2_migration.report.md), created only during execution.
- **Validation details:** See [Phase 2 prerequisites, planned commands and manual journeys](discovered_artifacts/module-phase-assignments.md#phase-2--foundations-8-modules). Commands are planned and task/device availability must be confirmed during execution.
- **Execution outcome:** Added the Dagger convention; converted common modules; removed Hilt plugins from navigation/screenshot support and Hilt applications from design-system render tests. Temporary adapters live in core:data so core:testing can replace dispatchers without a dependency cycle. No second singleton graph was introduced.
- **Automated results:** Foundation tests, both app flavor assemblies, app/Interests tests, catalog assembly and Spotless checks passed. See the migration report for exact commands and retained dependencies.
- **Status:** Complete. Automated checks passed, and the user confirmed all five manual journeys with equivalent observed behavior, no duplicate content and no crashes in the main app or Nia Catalog. Temporary compatibility adapters remain tracked for later cleanup.

### Phase 3: Migration group 2 — shared data and service bindings ✅

- **Modules (6):** `:core:analytics`, `:core:data`, `:core:database`, `:core:datastore`, `:core:network`, `:core:notifications`.
- **Intent:** Migrate the next dependency-connected group, provisionally shared data, storage, network, and flavor-specific bindings of medium complexity.
- **Prerequisites:** Relevant Phase 2 graph conventions and dependencies; refine using its report and concerns.
- **Integration focus:** Preserve application-level lifetimes, context qualification, module visibility, demo/prod selection, and test fake substitution.
- **Testing focus:** Repository/storage/network tests applicable to the assigned modules, graph compilation for both flavors, and manual journeys exercising data loading and persistence.
- **Report:** [Phase 3 migration report](reports/Phase3_migration.report.md), created only during execution.
- **Validation details:** See [Phase 3 prerequisites, planned commands and manual journeys](discovered_artifacts/module-phase-assignments.md#phase-3--shared-data-6-modules). Commands are planned and task/device availability must be confirmed during execution.
- **Execution outcome:** Converted shared data binding modules and five module build configurations to plain Dagger. Added project context qualifier/public binding facades. Core:data intentionally retains temporary Hilt adapters and a local InstallIn-check flag until root/test cutover; fake replacements target separately replaceable adapters.
- **Automated results:** Data/DataStore/network and app/Interests local tests passed; demo/prod apps assembled. Import-order issues were corrected; final Spotless checks and all 12 database device tests passed. See the report for command outcomes and limitations.
- **Status:** ✅ Complete. Automated checks passed, and the user confirmed all six manual journeys passed. Temporary Hilt adapters remain tracked for later cleanup. Phase 4 has not started.

### Phase 4: Migration group 3 — feature and lifecycle integration ✅

- **Modules (11):** `:feature:foryou:api`, `:feature:foryou:impl`, `:feature:interests:api`, `:feature:interests:impl`, `:feature:bookmarks:api`, `:feature:bookmarks:impl`, `:feature:topic:api`, `:feature:topic:impl`, `:feature:search:api`, `:feature:search:impl`, `:feature:settings:impl`.
- **Intent:** Migrate the group with feature-level factories and lifecycle integration, provisionally ViewModels, assisted arguments, and their test helpers.
- **Prerequisites:** Required data bindings and explicit graph access/factory contracts from earlier phases.
- **Integration focus:** Preserve navigation-entry ownership, keys, runtime arguments, saved state, and test injection. Assign shared test-helper changes explicitly so remaining consumers continue working.
- **Testing focus:** ViewModel tests, affected UI/screenshot tests, argument and owner isolation, and manual navigation/back-stack/recreation journeys.
- **Report:** [Phase 4 migration report](reports/Phase4_migration.report.md), including complete affected-file lists, factory/lifecycle decisions, tests, manual journeys and R04 cleanup.
- **Validation details:** See [Phase 4 prerequisites, planned commands and manual journeys](discovered_artifacts/module-phase-assignments.md#phase-4--all-feature-modules-11-modules). Commands are planned and task/device availability must be confirmed during execution.
- **Status:** Complete within the planned scope; targeted checks and all six user-confirmed manual journeys passed, with known screenshot failures and device-test limitations recorded. All 11 feature modules have no Hilt grep matches. Six ViewModels use plain Dagger map/assisted factories through the existing Navigation3 owners and CreationExtras. The existing app graph supplies these through a temporary root adapter; MainActivityViewModel and app/sync/test bootstrap remain for Phase 5. Both app flavors and targeted local suites passed except the same three historically failing ForYou screenshot test names. Android 17 connected UI tests failed in AndroidX input reflection; the API 31 retry passed (app navigation: 11 passed/one existing ignored test; Interests: three passed), as did final formatting. The user confirmed all six manual journeys passed with no observable behavioural changes. Device-wide process death, backend/message delivery and performance verification are not claimed. Temporary root/test integration remains tracked for Phase 5; do not advance automatically.

### Phase 5: Migration group 4 — application integration and remaining module migration ✅

- **Modules (11):** `:app`, `:app-nia-catalog`, `:benchmarks`, `:core:data-test`, `:core:datastore-test`, `:core:testing`, `:core:ui`, `:sync:work`, `:sync:sync-test`, `:ui-test-hilt-manifest`, `:build-logic:convention`.
- **Intent:** Migrate remaining high-coupling modules and complete the planned module conversions, documenting residues for Phase 6. Application, service, worker, and test bootstrap ownership must be assigned here or earlier based on discovery prerequisites.
- **Prerequisites:** Earlier groups integrated; all temporary retention entries reviewed with an actionable removal path.
- **Integration focus:** Explicit application/activity graph ownership and injection timing, worker/service construction, test applications/runners, and elimination of all temporary adapters. Remove unused Hilt catalog entries, processors, conventions, helper modules, and related active configuration.
- **Testing focus:** Both application flavors compile; affected local/UI/device tests and a regression run of relevant existing suites; manual launch, navigation, lifecycle, and sync/service journeys as applicable.
- **Final verification:** Run repository-wide grep and dependency/configuration checks; record any active Hilt usage, retained dependencies, and unresolved retention entries for Phase 6. Record any validation or unrelated baseline failures without claiming they passed.
- **Report:** [Phase 5 migration report](reports/Phase5_migration.report.md), created only during execution.
- **Validation details:** See [Phase 5 prerequisites, planned commands and manual journeys](discovered_artifacts/module-phase-assignments.md#phase-5--application-sync-and-test-integration-11-modules). Commands are planned and task/device availability must be confirmed during execution.
- **Status:** Complete within the agreed scope. The user confirmed seven manual journeys passed with no observable behavioural changes and explicitly requested skipping production messaging; delivery is not claimed. Both app flavors and test APKs compile. App local tests, app screenshot verification, Catalog/benchmark assemblies, formatting, API 31 navigation (11 passed/one existing ignored), delegated sync (one passed) and dependency guards passed. Broader local regression has only the same three historical ForYou failing test names. A normal demoDebug deployment reached the populated feed and logged successful sync through the production graph. Hilt adapters/helper/convention code is removed; unused catalog declarations remain for Phase 7 approval. See the report for complete evidence, concerns and manual journeys. Phase 6 has not started.

## Phase 6: Review and bottleneck removal ✅

### Objective

Review the actual migration outcomes of Phases 2–5, identify residues and work blocked by dependencies outside an earlier phase's scope, and resolve those issues now that all module groups have been addressed. Execute only when requested.

### Review and remediation

- Read all four migration reports, their concerns and test results, the original discovery inventory, module assignments, and the current Hilt retention register. Inspect current source/build configuration to verify report claims rather than relying only on historical status.
- Build a review ledger with stable issue IDs, originating phase/report, affected files/modules, remaining Hilt usage or incomplete migration, original blocker, current dependency state, proposed resolution, and validation required.
- For each issue, determine whether its original scope/dependency blocker has cleared. Resolve actionable migration residues, temporary bridges, graph wiring gaps, and related test integration issues within the authorized migration scope. Record files created/modified/deleted, decisions, and results.
- If an issue cannot be addressed safely or requires an unresolved design/scope decision, ask the user for direction with the concrete issue, options, and recommendation. Continue independent, unblocked review work while awaiting the answer; do not infer an answer from silence.
- Log every Phase 6 user input and decision in the report with the question/context, response, interpretation, resulting action, and outcome. Record pending questions explicitly.
- Keep final removal of remaining Hilt dependency declarations subject to the Phase 7 approval step. Record candidate removals and why they are now unneeded.
- Run relevant automated checks after remediation and provide manual journeys for affected behavior, following the reporting and verification standards of Phases 2–5. Classify baseline failures separately from new failures and keep unrun checks pending.
- Reconcile the inventory and retention register with the current state. Every concern must be resolved, explicitly accepted by the user, or recorded as blocked/pending with a reason and next action. User acceptance of a limitation does not establish that Hilt is absent.

### Deliverable and completion

Create [Phase 6 migration report](reports/Phase6_migration.report.md) during execution. Include the review ledger, all findings and user inputs, decisions, affected-file lists, dependency bottlenecks resolved or remaining, validation evidence, and remaining dependency-removal candidates for Phase 7.

Update this plan with the review outcome and Phase 7 prerequisites. Do not mark unresolved remediation or required manual checks as complete. Stop after reporting Phase 6; Phase 7 requires a separate execution request.

### Execution outcome

Reviewed all four migration reports, original discovery/assignment documents and current source/build graphs at `1c09175ae2405c9162a792105528af87ee72695b`. The [Phase 6 report](reports/Phase6_migration.report.md) maps C2/C3 concerns, Phase 4/5 follow-up and R01–R08 into a 15-entry review ledger. All earlier cross-module runtime/test dependency blockers were resolved by Phase 5 and are absent now. No application code fix was needed; reconciled historical proposal/assignment text and current review records.

Targeted app builds, common/navigation/app test targets, dependency guards and formatting passed (Gradle reused cache/up-to-date test results; no fresh case-count claim). Phase 5 manual evidence remains valid for the unchanged implementation; production messaging stays skipped by explicit user direction. Historical ForYou failures, Android 17 test-input limitations and unclaimed backend/process-death/performance coverage remain disclosed.

Phase 7 prerequisites: repeat the final comprehensive audit; review seven library aliases, two plugin aliases and three version keys; request the specified cleanup approval before removing them; validate and produce the final reports. Catalog entries remain untouched. No Phase 6 manual rerun is required for documentation-only changes.

**Status:** ✅ Complete within scope. No active runtime migration blocker or unanswered direction question remains. Phase 7 has not started.

## Phase 7: Final verification and reporting ✅

### Objective

Audit the entire workspace for Hilt residues, verify the final pure Dagger state, and report the outcome of the whole migration. Execute only when requested.

### 1. Audit the workspace

- Reconcile all discovery artifacts, Phase 2–6 reports, retained dependencies, and user decisions with the current checkout.
- Search all modules and source sets, the version catalog, root/module Gradle scripts, included build conventions, settings, manifests, resources, test runners/applications, CI/scripts, dependency baselines, and other workspace configuration. Check indirect convention-plugin dependencies, aliases, and helper names as well as direct Hilt references.
- Use case-insensitive grep and targeted inspection to classify every match as active application/test usage, active build/configuration/dependency usage, historical documentation, generated/stale output, or an unrelated textual match. Record patterns, scope, counts, exclusions, and access limitations. Historical migration reports necessarily mention Hilt and must not be mistaken for runtime usage or deleted to produce a zero-match claim.
- Check remaining dependency consumers and relevant resolved dependency graphs, including production/test and flavor configurations. A zero source grep alone is insufficient evidence of dependency removal. Distinguish direct dependencies from transitive Hilt artifacts and identify their source.
- If active Hilt consumers remain, document and resolve authorized migration residues with appropriate tests, or ask the user for direction when blocked. Do not claim the workspace is Hilt-free or proceed with removal of dependencies still required by those consumers.

### 2. Request approval for remaining dependency removal

- Once no active code/test consumers or Hilt-dependent plugin/configuration behavior remain beyond the identified cleanup candidates, present an exact, reviewable list of remaining Hilt libraries, processors, plugins, catalog aliases/version keys, and associated configuration proposed for deletion, with file locations and consumer-check evidence.
- Ask the user whether to remove those remaining Hilt dependencies. This confirmation is explicitly required by this plan's Phase 7 instruction; phase execution authorization alone does not replace it. Wait for an explicit response before applying the proposed removals.
- If approved, remove only the approved, verified-unused items; preserve plain Dagger and other processor dependencies. If declined or deferred, retain them and document the outcome. Do not report a dependency-free result in that case.
- If earlier authorized module migrations already removed all Hilt dependencies, record that there are no remaining cleanup candidates rather than asking to remove nonexistent entries.
- Log the request, exact proposed changes, user response, actions, and any pending approval in the Phase 7 report.

### 3. Verify after cleanup

- Repeat the workspace grep, targeted catalog/build inspection, and relevant dependency checks after approved edits. Explain every remaining match and reconcile the retention register.
- Compile relevant applications for demo and prod and run the appropriate regression tests from the migration reports, including targeted DI/factory/lifecycle checks. Record exact commands, results, baseline failures, and unavailable checks. Do not broaden changes to unrelated failures without justification.
- Ask for final manual verification using a consolidated navigation/lifecycle/sync guide, with expected outcomes and affected injection paths. Record user results; leave unavailable or unanswered validation pending.
- Report active-code removal, dependency removal, automated verification, and manual verification as separate statuses. The final audit must not conceal access restrictions, unresolved transitive artifacts, declined removals, or pending validation.

### 4. Produce both final reports

Create these documents during execution, independently of each other:

- [Phase 7 verification report](reports/Phase7_migration.report.md): audit methods and results, classified residues, dependency checks, approval conversation, affected-file lists, post-cleanup verification, manual outcomes, limitations, and completion status.
- [Overall migration report](reports/Final_migration.report.md): purpose and scope; initial Hilt architecture and final Dagger architecture; concise Phase 1–7 outcomes with report/artifact links; module coverage; important decisions and tradeoffs; major file/dependency changes; bottlenecks and their resolutions; automated/manual validation summary; known baseline failures; remaining concerns and user-accepted limitations; and the verified starting point for a later Dagger-to-Metro experiment.

Update this plan, inventory, and retention register to reflect the observed outcome. Mark the overall migration complete only if the final Hilt-removal goal and required validation are actually satisfied; otherwise state exactly what remains pending or blocked. Do not begin Metro migration as part of Phase 7.

**Status:** ✅ Complete within the agreed verification scope. The exact 12 catalog deletions were approved and applied; repeated source/build/catalog checks and all 15 resolved dependency checks found no active Hilt usage/artifacts within the documented scope. R01–R08 are closed. Both app flavors, Catalog, app/sync test APKs, targeted navigation/app tests, screenshots, guards and formatting passed (common tests up-to-date). The user subsequently confirmed all six final manual journeys passed, recorded no additional observations, retained the messaging skip and stated actual backend retry was not verified/not needed. Device-wide process death, unverified backend/message delivery and performance remain unclaimed. Both reports and current-state records are finalized; the overall pure Dagger migration is complete. See [Phase 7 results](reports/Phase7_migration.report.md) and the [final migration report](reports/Final_migration.report.md). Metro work has not begun.

## Plan evolution log

Phase 7 final manual closeout: 2026-11-29 — user confirmed all six final journeys passed and recorded no additional observations. Production messaging remains skipped by prior direction; actual backend retry was not verified and explicitly deemed unnecessary. Preserved the stated process-death/backend/delivery/performance exclusions and known test/audit limits. Finalized both reports and current-state records; ✅ all seven phases and the pure Dagger migration are complete within the agreed scope. Documentation-only closeout; no new test/device execution, implementation change, commit/push or Metro work.

Phase 7 approved cleanup: 2026-11-29 — user response “you can proceed” approved the exact proposal. Removed only seven unused Hilt library aliases, two plugin aliases and three version keys. Post-cleanup automated verification passed (exit 0, 9m 37s; 1,407 tasks with cache/up-to-date details in report), and repeated all 15 dependency queries with no Hilt artifacts. Source/build/catalog audit is clear apart from preserved history/content; R08 closed. Final manual guide supplied; feedback and final report/plan closeout remain pending. No Metro migration, source behavior changes or screenshot baseline generation.

Phase 7 audit: 2026-11-29 — inspected clean baseline `d156a854b4e2353c2683db6230bf33facaa0c8a1`; classified source/configuration/history matches and confirmed no Hilt artifacts in 15 production/test/processor configurations. Prepared exact removal proposal for seven catalog library aliases, two plugin aliases and three version keys, plus separate phase/overall report drafts. No catalog/application/build/test edits applied. Await the required cleanup approval, then post-cleanup checks and final manual feedback; overall migration remains incomplete.

Phase 6 execution: 2026-11-29 — independently reviewed Phases 2–5 and current graphs at `1c09175ae2405c9162a792105528af87ee72695b`; closed earlier dependency-bound exceptions against source, reconciled discovery/current-state records and recorded validation limits and user decisions. Targeted verification passed with cache use noted. No application code or dependency change and no additional manual rerun. See [Phase 6 report](reports/Phase6_migration.report.md). Phase 7 remains unstarted and retains its approval boundary.

Phase 5 execution: 2026-11-29 — explicit application/Activity graphs, worker factory/service access and isolated test graph compositions implemented at baseline `45f957f6d27f3994d3d2d3c5f0308f272698c6d8`. Removed all compatibility adapters and helper-module/convention wiring. Automated checks and a normal app-startup smoke test passed with the three historical ForYou failures separately recorded. Guarded runtime baselines contain Dagger and no Hilt. The user subsequently confirmed seven manual journeys passed with no observable behavioural changes and requested skipping production messaging; Phase 5 is complete within the agreed scope. Message delivery remains unverified; catalog cleanup remains subject to Phase 7 approval. See [Phase 5 report](reports/Phase5_migration.report.md). No later phase started.

Phase 4 execution: 2026-11-29 — feature ViewModels/callers and feature convention migrated at baseline `5e069c8484662712b2cb2b20b7f2f828bf8b5779`. Integrated through one temporary app Hilt adapter and host factory contracts; feature grep is clear. Builds/local verification, known screenshot failures and device validation are recorded in the [Phase 4 report](reports/Phase4_migration.report.md). The user subsequently confirmed all six manual journeys passed with no observable behavioural changes; Phase 4 is complete within scope. Device-wide process death, backend/message delivery and performance verification remain unclaimed. Phase 5 has not started.

Phase 3 execution: shared-data binding conversion implemented at baseline `82a7da87843a931fe92dadca15fccba15f6e7825`. Automated tests/builds/formatting passed, including 12 Room device tests; the user subsequently confirmed all six manual journeys passed. [Phase 3 report](reports/Phase3_migration.report.md) records temporary Hilt retention and cleanup conditions.

Phase 2 execution: 2026-11-29 — foundation migration implemented at baseline `7f3b9b389a76633cb75a9d6538c1a5a4d19d8eb2`; automated checks passed, and the user subsequently confirmed all five manual journeys passed with equivalent observed behavior and no duplicate content or crashes. See [Phase 2 report](reports/Phase2_migration.report.md). Phase 3 remains unexecuted.

Phase 1 closeout: 2026-11-29 — discovery documents prepared and reviewed before plan updates; module assignments and behavior-preservation requirements added. No migration code executed.

| Date       | Change                                                                                                                                                                                                                            | Execution state                  |
|------------|-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|----------------------------------|
| 2026-11-29 | Created purpose, execution boundaries, and detailed Phase 1 discovery plan.                                                                                                                                                       | Planning only; no phase executed |
| 2026-11-29 | Added Phase 1 module complexity/phase assignment and abstract Phases 2–5 with migration reports, automated/manual verification, dependency retention tracking, and final grep checks.                                             | Planning only; no phase executed |
| 2026-11-29 | Added Phase 6 report review and bottleneck remediation, plus Phase 7 workspace audit, explicit approval for remaining dependency removal, and separate phase/final reports. Reconciled earlier cleanup targets with these stages. | Planning only; no phase executed |
