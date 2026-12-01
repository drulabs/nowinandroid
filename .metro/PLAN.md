# Dagger to Metro migration

## Goal and current status

Plan created on 2026-12-01 for branch `experiment/metro`, inspected HEAD `4cfa68daade91195af31791fb0a17cb1666b1865`. The working tree was clean before these records were created.

Replace the current plain Dagger implementation with Metro. Use Metro's Dagger interop during migration, then remove Dagger annotations, generated-code references, runtime/compiler dependencies, build integration and Metro Dagger interop. Preserve observable behavior and graph lifetimes.

This is planning only. No implementation or migration verification has run. Initial research supports this plan; Phase 1 must complete exhaustive discovery and validate the proposed grouping.

## Execution agreement

- Execute a phase only when the user requests it. A plan request does not authorize migration. Do not advance automatically.
- If a question or material ambiguity arises, stop and ask the user; do not invent an answer. Pending technical investigations below are explicit Phase 1 work, not implicit decisions.
- Keep all migration records directly under `.metro/`, with supporting subdirectories. Do not create a metro-only wrapper.
- Write a report for every executed phase, including discovery, review, final verification and skill creation. Report partial/blocked work honestly.
- Log every temporary solution before or alongside introducing it. Each needs exact sites, reason, lifetime impact, responsible phase, removal condition and verification evidence.
- Update this plan, inventory, dependency audit and temporary register after each phase.
- Do not create, install or use a skill-creator workflow for the reusable migration skill now. Create the reusable skill as the last phase, after migration acceptance.
- Do not commit, push or begin another framework migration without instruction.

## Invariants

1. One authoritative application graph per intended application/process. A bridge must reuse existing graph-owned instances, not create another independently scoped singleton graph.
2. Keep Activity ownership and release semantics. Never move Activity or JankStats dependencies into the application scope.
3. Preserve Android initialization ordering, including earliest WorkManager/service access and member injection before first dependency use.
4. Keep AndroidX ViewModelStore ownership, keys, CreationExtras, saved-state handling and typed navigation arguments. Navigation3 is present in current source; do not migrate navigation as part of DI work.
5. Keep persisted worker classes, delegation route/input keys, unique-work name/policy, constraints and scheduling behavior.
6. Preserve demo/prod bindings and explicit test fake composition, graph-local sharing and between-test isolation.
7. Preserve databases, preferences and existing installed data. Do not clear storage or regenerate screenshot baselines to conceal a regression.
8. Retain unrelated processing such as Room KSP. Gradle's own javax.inject usage is not automatically application DI.
9. Keep existing attribution. Any unrelated toolchain change or architecture redesign requires a demonstrated need and user decision.
10. Source cleanup, dependency cleanup, automated evidence and manual acceptance are separate requirements.

## Runnable-app gate after every phase

After **every phase**, both applications (`:app` and `:app-nia-catalog`) must remain buildable, installable and runnable. Preserve both demo/prod app configurations. No phase is complete if its changes leave either application unable to launch or perform the agreed core smoke journeys; do not defer repair to a later phase.

For each implementation phase, build the relevant app variants and install/launch both applications on a supported device/emulator, exercising startup and core navigation plus the changed DI path. Record variant, device/API, results and evidence in the phase report. Compilation alone does not establish runnability.

Discovery, review or documentation-only phases must also leave both applications runnable. They may cite recent applicable runtime evidence only when application/build inputs are unchanged, explicitly identifying it as carried evidence. If runtime verification is unavailable, mark the gate pending and stop for the user's direction rather than declare the phase complete.

Temporary interop/adapters and necessary cross-phase integration work must keep this gate satisfied throughout the staged migration.

## Phases

| Phase | Work | Exit gate | Status |
|---|---|---|---|
| 1 | Complete discovery, compatibility decision and baseline | Exhaustive inventory/module matrix; chosen compatible Metro release; graph route reviewed; baseline and manual scope recorded | Not started |
| 2 | Metro build integration and representative interop pilot | A real existing DI slice runs through Metro Dagger interop; no duplicate graph ownership; affected builds/tests pass | Not started |
| 3 | Production/test graph cutover using temporary interop | Application, Activity and all test roots generated by Metro; no live Dagger root or Dagger-generated bootstrap dependency | Not started |
| 4 | Shared binding and service conversion to native Metro | Common/data/storage/network/domain/sync/test-support bindings native; temporary upstream dependencies reconciled | Not started |
| 5 | Feature factories and remaining Android integration conversion | ViewModel maps/assisted factories and remaining Android sites native; lifecycle/worker/test behavior verified | Not started |
| 6 | Remove Dagger and interop; independent concern review | Zero active Dagger/interoperability build consumers or resolved artifacts in audited scope; all temporary entries closed | Not started |
| 7 | Final automated/manual acceptance and migration report | Agreed checks and user journeys complete; limitations explicit; final migration report written | Not started |
| 8 | Create reusable Dagger-to-Metro AI skill | Skill derived from actual migration, validated and self-contained; phase report and final-report addendum written | Deferred until Phase 7 complete |

Phase boundaries may change after discovery with user agreement. Cross-phase integration edits must be identified and justified; do not leave an intermediate branch uncompilable merely to respect a module list.

### Phase 1 — discovery and baseline

Read current implementation and relevant previous reports. Inventory every Dagger/javax injection site, module/facade, scope, qualifier, provider, map key, assisted identifier, generated factory/bootstrap reference, processor/configuration and test root. Include demo/prod, local/device/shared tests, manifests, conventions, Catalog, benchmarks, dependency guards and CI.

Assign stable inventory IDs and one primary migration phase to every module. Record upstream/downstream constraints and early integration edits. The initial matrix is provisional, not a completed source audit.

Select an exact Metro version from official releases and compatibility evidence for Kotlin 2.3.0/AGP 9.3.2. Confirm Android source-set/test/included-build support and available repositories. Do not upgrade Kotlin/AGP or choose a version silently if compatibility is unclear. Inspect Dagger precursor compiler options, unsupported constructs and Class/KClass map behavior.

Confirm native graph composition, Activity graph extension, member injection, assisted factory and multibinding syntax against the selected release. Determine whether the pilot can use graph-level interop through an existing public boundary without duplicate ownership; if not, propose a coherent root-cutover pilot and ask before changing phase boundaries.

Run representative baseline checks and agree manual acceptance scope. Do not inherit the previous migration's skips automatically. Produce reports/Phase1_migration.report.md; update all discovery records and propose exact Phase 2 edits.

### Phase 2 — build foundation and interop pilot

Add the pinned Metro plugin/runtime and a suitable convention without removing Dagger processing from still-owned components. Enable `interop { includeDagger() }` only in required compilations. Use an existing binding/root boundary identified in Phase 1, with explicit graph dependency access where necessary.

Demonstrate the user's requested interop through a real code path, not an unused sample. Test sharing and lifetime across the boundary. Do not let both processors generate competing implementations for the same graph. Record any javax providers, generated Dagger factories, Class/KClass bridge or retained module processing separately.

Build affected production/test variants, run meaningful DI tests and agreed journeys. Produce Phase 2 report with exact compiler ownership and cleanup dependencies.

### Phase 3 — explicit root cutover

Convert AppComponent, ActivityComponent, CommonGraphTest's local graph, TestAppComponent and TestSyncComponent, plus any roots discovered later, to Metro graph/factory/extension APIs. Update generated Dagger bootstrap calls and application/test runners/rules as one coherent change.

Temporarily consume existing Dagger modules/annotations through Metro interop where supported by the selected release. Translate composition explicitly; do not assume Component.modules/Module.includes or Subcomponent.Factory is a drop-in Metro API.

Preserve ApplicationGraph/SyncGraphOwner contracts, injection timing, child graph scope, source-set fake selection and test isolation. Remove Dagger processors per compilation only when no generated artifacts are still needed. Build both flavors, Catalog and device/local test roots. Verify graph identity, Activity recreation and worker construction. Report all carried compatibility dependencies.

### Phase 4 — shared native bindings

Convert common scopes/qualifiers, constructor injections, module/facade bindings, storage/database/network/flavor providers, repositories/domain use cases, sync dependencies and shared fake modules to Metro-native constructs. Use release-supported binding containers or explicit graph binding composition; keep existing module/API visibility boundaries.

Convert javax providers used for application DI and validate scope/cache behavior. Keep Room and other processors. Maintain fake/production separation without accidental aggregation of both selections. Rebuild consumers and local/device graph checks. Track any necessary feature/root integration edits and finish with a phase report.

### Phase 5 — feature and framework completion

Convert feature creator modules, assisted ViewModels, worker assisted factories and remaining framework member injections. Preserve the current lifecycle-aware NiaViewModelFactory contract unless a needed alternative is explicitly discussed.

Resolve Class/KClass map-key representation coherently across producers, consumers and tests. Preserve deferred creation: requesting the creator map must not instantiate all ViewModels. Verify Topic keys/arguments, CreationExtras/saved-state behavior and repeated destination ownership. Recheck application startup, Activity/JankStats, production service and persisted DelegatingWorker behavior.

Retire remaining application DI javax annotations/provider adapters and temporary factories as their consumers disappear. Produce Phase 5 report with concrete remaining deletion candidates.

### Phase 6 — removal and review

Reconcile every previous report and temporary entry against actual current source. Remove all active Dagger runtime/compiler declarations, convention implementation/registration/aliases, processor tasks/options, generated references, `includeDagger()`, `interop-dagger` and map-key compatibility flags no longer needed. Check transitive dependencies too; do not merely remove direct aliases.

Review javax.inject separately: remove application DI usage/declarations once native; preserve Gradle API injection or unavoidable third-party requirements with exact evidence. javax.inject is not itself Dagger. If any third-party dependency forces a Dagger artifact, stop and ask rather than claim complete removal or silently accept it.

Review guard/lock baselines deliberately. No screenshot baseline updates. Run source/configuration and resolved production/test/processor dependency audits; record exact scopes, exclusions and cache freshness. All temporary solutions must be removed or superseded by a documented permanent native solution. An accepted Dagger bridge cannot satisfy this goal.

Produce Phase 6 report with removal evidence and the final verification matrix.

### Phase 7 — acceptance and final report

Run the agreed final matrix after cleanup. Collect each user manual journey result, actual observations and explicit skips. Resolve migration regressions; distinguish prior failures using credible comparison evidence. Do not call skipped behavior verified.

Write reports/Final_migration.report.md separately from Phase7_migration.report.md. Include initial/final graph architecture, all phase links, deletion/dependency evidence, temporary register closure, exact checks/cache state, user decisions and residual limitations. Mark the code migration complete only when its agreed gates pass.

### Phase 8 — reusable skill, last

Only after Phase 7 is complete, create `skills/dagger-to-metro-migration/`. Derive it from observed migration mechanics and lessons. Include discovery/phasing guidance, native replacements, interop ownership/removal, reporting templates and verification/closeout guidance. Keep it self-contained and portable; do not bake this project's counts, module names, known failures or user decisions into universal rules.

Load applicable skill-authoring instructions at that time. Validate the skill and links without rerunning unrelated application checks. Write Phase8_migration.report.md and add the skill location/validation to the final report without changing the recorded implementation evidence.

## Completion checklist

- [ ] Exact compatibility/version and native graph route established.
- [ ] Every module/site/configuration inventoried and reconciled.
- [ ] Temporary Metro Dagger interop exercised on a real path.
- [ ] Production and test roots, bindings and factories native Metro.
- [ ] No active Dagger or Metro Dagger interop dependency/configuration remains.
- [ ] All temporary register entries closed with evidence.
- [ ] Agreed automated/manual checks complete; known limits retained.
- [ ] Per-phase reports and separate final migration report complete.
- [ ] Reusable skill created and validated last.
