# Dagger to Metro migration

## Goal and current status

Plan created on 2026-12-01 for branch `experiment/metro`, inspected HEAD `4cfa68daade91195af31791fb0a17cb1666b1865`. The working tree was clean before these records were created.

Replace project-owned plain Dagger DI with native Metro. Use Metro's Dagger interop temporarily, then remove project-owned Dagger annotations, generated bootstrap/factory references, compiler/direct DI declarations, conventions and Metro Dagger interop. Preserve behavior and lifetimes. **Firebase Performance 21.0.3 stays unchanged, together with any dependencies it requires, including transitive Dagger runtime.** Do not replace Firebase, exclude its dependencies or claim zero Dagger artifacts across third-party SDKs.

Phase 1 discovery and representative baseline work is finished at HEAD `d9af375c07ee2124c33c13a3f0a13f5b33ea8233`. The Firebase scope question is resolved by user direction. Inventory, module assignments, native route, pilot and baseline evidence are recorded in the [Phase 1 report](reports/Phase1_migration.report.md). Phase 1 is complete within the agreed scope. The user explicitly excluded live messaging, backend retry, full process-death and performance checks; the six standard journeys remain the manual scope for later phases. Phase 1 did not change application/build implementation. Phase 2 is complete, having started from HEAD `57f59137ce8f60df2b002d57a85b72b93b889d39`.

## Execution agreement

- Execute a phase only when the user requests it. A plan request does not authorize migration. Do not advance automatically.
- If a question or material ambiguity arises, stop and ask the user; do not invent an answer. Pending technical investigations below are explicit Phase 1 work, not implicit decisions.
- Keep all migration records directly under `.metro/`, with supporting subdirectories. Do not create a metro-only wrapper.
- Write a report for every executed phase, including discovery, review, final verification and skill creation. Report partial/blocked work honestly.
- Log every temporary solution before or alongside introducing it. Each needs exact sites, reason, lifetime impact, responsible phase, removal condition and verification evidence.
- Update this plan, inventory, dependency audit and temporary register after each phase.
- Insert new imports directly in the correct alphabetical order, consistent with project style; do not add them out of order and defer sorting to a later formatting pass.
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
| 1 | Complete discovery, compatibility decision and baseline | Exhaustive inventory/module matrix; chosen compatible Metro release; graph route reviewed; baseline and manual scope recorded | Complete — scope agreed |
| 2 | Metro build integration and representative interop pilot | A real existing DI slice runs through Metro Dagger interop; no duplicate graph ownership; affected builds/tests pass | Complete — automated/runnable gates and 6/6 user journeys passed |
| 3 | Production/test graph cutover using temporary interop | Application, Activity and all test roots generated by Metro; no live Dagger root or Dagger-generated bootstrap dependency | Complete — automated/runnable gates and 6/6 user journeys passed |
| 4 | Shared binding and service conversion to native Metro | Common/data/storage/network/domain/sync/test-support bindings native; temporary upstream dependencies reconciled | Complete — automated/runnable gates and 6/6 user journeys passed |
| 5 | Feature factories and remaining Android integration conversion | ViewModel maps/assisted factories and remaining Android sites native; lifecycle/worker/test behavior verified | Complete within agreed scope — implementation/runnable evidence and 6/6 explicit user manual passes; 3 historical screenshot failures retained |
| 6 | Remove Dagger and interop; independent concern review | No project-owned Dagger DI/compiler/interop consumers; retained SDK transitives explained; all temporary entries closed | Complete within agreed scope — removal/audit/build/runnable evidence and 6/6 explicit user manual passes |
| 7 | Final automated/manual acceptance and migration report | Agreed checks and user journeys complete; limitations explicit; final migration report written | Complete within agreed scope — final evidence/report and 6/6 explicit manual passes; 3 historical screenshot failures retained |
| 8 | Create reusable Dagger-to-Metro AI skill | Skill derived from actual migration, validated and self-contained; phase report and final-report addendum written | Complete — generic skill, references/templates, structural validation and scenario review; report/addendum written |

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

Review javax.inject separately: remove application DI usage/declarations once native; preserve Gradle API injection or unavoidable third-party requirements with exact evidence. javax.inject is not itself Dagger. Preserve Firebase Performance 21.0.3 and required third-party Dagger transitives as explicitly directed by the user. Record dependencyInsight paths so those artifacts are distinguishable from project DI or temporary interop. Do not change or exclude the SDK to remove them.

Review guard/lock baselines deliberately. No screenshot baseline updates. Run source/configuration and resolved production/test/processor dependency audits; record exact scopes, exclusions and cache freshness. All temporary solutions must be removed or superseded by a documented permanent native solution. An active project DI bridge cannot satisfy this goal. Required SDK-owned Dagger dependencies are a permanent accepted boundary, not such a bridge.

Produce Phase 6 report with removal evidence and the final verification matrix.

### Phase 7 — acceptance and final report

Run the agreed final matrix after cleanup. Collect each user manual journey result, actual observations and explicit skips. Resolve migration regressions; distinguish prior failures using credible comparison evidence. Do not call skipped behavior verified.

Write reports/Final_migration.report.md separately from Phase7_migration.report.md. Include initial/final graph architecture, all phase links, deletion/dependency evidence, temporary register closure, exact checks/cache state, user decisions and residual limitations. Mark the code migration complete only when its agreed gates pass.

### Phase 8 — reusable skill, last

Only after Phase 7 is complete, create `skills/dagger-to-metro-migration/`. Derive it from observed migration mechanics and lessons. Include discovery/phasing guidance, native replacements, interop ownership/removal, reporting templates and verification/closeout guidance. Keep it self-contained and portable; do not bake this project's counts, module names, known failures or user decisions into universal rules.

Load applicable skill-authoring instructions at that time. Validate the skill and links without rerunning unrelated application checks. Write Phase8_migration.report.md and add the skill location/validation to the final report without changing the recorded implementation evidence.

## Phase 1 discovery handoff

- Exact inventory: [87 stable file IDs](discovered_artifacts/dagger-usage-inventory.md); [individual 35-module assignments and dependency order](discovered_artifacts/module-phase-assignments.md).
- Metro 1.6.0 selected; keep Kotlin 2.3.0, AGP 9.3.2, KSP 2.3.4 and current Gradle/JDK. Tagged compatibility supports Kotlin; actual Metro/AGP compilation is the first Phase 2 gate.
- Phase 2 pilot: core:common's IO/Default dispatchers, a Metro graph consuming legacy Dagger provider declarations, and a Dagger-facing DispatchersModule adapter. No second scoped application graph. Track T01/T02/T03/T04/T06; use T05 only if needed later.
- Phase 3 root work includes **both** ProductionCommonComponent and TestCommonComponent, AppComponent, ActivityComponent, TestAppComponent and TestSyncComponent, plus generated-call consumers and parent factory contracts.
- Phase 4 native binding conversion requires receiver-based Metro Binds, qualifier versus scope classification, explicit facade includes and production/fake separation.
- Phase 5 map conversion touches core:navigation and app alongside six features; preserve deferred creators and assisted parameter names.
- Firebase SDK dependencies are allowed and unchanged (E01); Gradle javax service injection stays (E02).
- Baseline app flavors/Catalog/local checks and demo test APK/screenshot/guard tasks passed with cache disclosure. Both apps passed launch/interaction smoke at API 37 before documentation-only continuation.
- One existing baseline limitation discovered: app prodDebugAndroidTestRuntimeClasspath reports unresolved androidx.concurrent futures entries despite dependency report exit 0. Do not claim a fully resolved prod test classpath or hide the baseline issue.
- Manual scope is agreed: six standard journeys, with no live messaging, backend retry, full process-death or performance checks. These exclusions apply throughout the migration; do not claim the excluded behavior verified. The earlier hold on Phase 2 was superseded by the user's instruction to initiate it.
- All eight phases remain in place. Creating the reusable skill is still Phase 8, after final accepted migration.

## Phase 2 progress

The dispatcher pilot is implemented in core:common: MetroDispatchersGraph consumes LegacyDispatchersModule through includeDagger, and the public DispatchersModule forwards to it for existing Dagger roots. Common tests passed, including qualified dispatcher resolution and graph-local scope isolation. App demo/prod and Catalog builds, app unit tests, plugin validation, both dependency guards and formatting passed. Both apps passed API 37 startup/core interaction smoke. The user reported 6/6 manual journeys PASS, with no failures, pending checks or skips; see [Phase 2 report](reports/Phase2_migration.report.md). Phase 3 was subsequently authorized from committed HEAD 733dc4ae5869ae2241f576578549161816f9a14d; see [Phase 3 report](reports/Phase3_migration.report.md).

Build integration correction: Metro plugin 1.6.0 targets Java 21, so adding it to the convention module's Java-17 compileClasspath fails variant selection. MetroConventionPlugin uses only the plugin ID; root apply-false wiring supplies the plugin classpath. No target/toolchain upgrade or compatibility-check suppression.

## Phase 3 progress

Production AppComponent, ActivityComponent extension and all test roots now use Metro graph/factory APIs; no live Dagger root/bootstrap calls remain in source. Existing owner contracts and legacy binding annotations/lifetimes are preserved through interop. Upstream provider processing was added in six shared modules to resolve factory metadata and fake-storage sharing regressions; native annotation conversion remains Phase 4. T05 map compatibility is active until Phase 5. T09 JVM-name experiment was removed.

Common/navigation/storage/app tests, app demo/prod and Catalog builds, device-test APKs, prod local test compilation, both guards and formatting passed. Real-device Activity recreation and delegated sync tests passed; both apps passed runnable smoke. Representative test processor classpaths still inherit Dagger compiler 2.59, tracked under T02. See [Phase 3 report](reports/Phase3_migration.report.md) for failures/corrections, exact cache/commands and evidence. The user explicitly reported all six Phase 3 manual journeys PASS: 0 failed, 0 pending, 0 skipped. Phase 3 is complete within the agreed scope; forced backend retry and the other excluded checks remain unverified. Phase 4 was subsequently authorized from committed HEAD 1bb9c73f05d7c4e7444a56f1bd398a597fddea82.

## Phase 4 progress

Shared native BindingContainer/Binds/Provides/Inject/Qualifier and SingleIn(AppScope) conversion is implemented in common, analytics, data/data-test, database, datastore/datastore-test, domain, network, notifications, testing and sync-test. Shared Dagger convention/interop declarations are removed; Room KSP remains. Root scopes and AppInfrastructureModule were reconciled. T06 dispatcher pilot is removed; shared network Lazy sites are native and remain deferred.

Shared/app local suites and screenshots, both app flavors/Catalog, test APKs, prod local test graph compile, formatting and both reviewed guards passed. Device recreation, delegated sync and 12 in-memory Room tests passed. Both apps passed fresh runnable smoke without clearing storage. Representative native runtime/Room processor reports show no shared Dagger/interop and no Dagger compiler in Room processing; app/sync/feature compatibility remains as planned.

Automatic review rejected NiaWorkerFactory/SyncWorkerModule edits as Phase 5 scope; both are unchanged and remain on the existing interop path. No scope exception or bypass was taken. All six Phase 4 user manual journeys explicitly passed (0 failed, 0 pending, 0 skipped); Phase 4 is complete within the agreed scope; see [Phase 4 report](reports/Phase4_migration.report.md). Phase 5 was authorized by the user after committing/pushing Phase 4. Started from clean HEAD `bc878f55d61fdedccd2f0b9bf496d972ea3b5660`; native feature/framework/worker conversion and runnable verification are implemented, with all six user manual journeys explicitly passed (0 failed, 0 pending, 0 skipped). Phase 5 is complete within the agreed scope. Phase 6 was authorized on 2026-12-03 from clean HEAD `7fe4a7caf2d5e96248ae5661eb33ca95fa9a6ab3`; removal/audit/build and runnable evidence are verified; The user explicitly reported all six Phase 6 manual journeys PASS: 6 passed, 0 failed, 0 pending, 0 skipped. Phase 6 is complete within the agreed scope. Results are specific to Phase 6; Phase 5 acceptance is not inherited. Phase 7 was authorized on 2026-12-03 from clean HEAD `ad47764a15f2ab5887ebed89f6c8197719dd3093`; final verification/runnable evidence and final migration report are recorded; The user explicitly reported all six Phase 7 journeys PASS: 6 passed, 0 failed, 0 pending, 0 skipped. Results are specific to Phase 7; Phase 6 acceptance is not inherited. Phase 7 and the code migration are complete within the agreed scope. Phase 7 acceptance is recorded; Phase 8 was subsequently explicitly authorized and is complete; see its report and reusable skill.

## Phase 5 progress

Native conversion implemented for all six feature ViewModels/creator containers, MainActivityViewModel, app member injection and Lazy sites, Activity scope/JankStats container and SyncWorker/NiaWorkerFactory/SyncWorkerModule. App/root map producers and core:navigation now agree on KClass keys, with Java-class conversion only at AndroidX lookup. Deferred function providers replace javax Provider; handwritten assisted factory names/parameters are unchanged. App/sync/feature compilation no longer applies Dagger or interop; unused convention/catalog deletion and comprehensive removal audit remain Phase 6. Native graph/navigation and affected feature/app tests, both app flavors/Catalog, test APKs, both guards and formatting were checked. The broad run retained three historical ForYou screenshot failures; they are not marked passed. Updated graph tests, actual-device Activity recreation and delegated sync passed; both apps passed fresh startup/core interaction. Retained Dagger 2.43.2 resolves through unchanged Firebase Performance 21.0.3; interop-selected stdlib reverted to 2.3.0. All six user manual journeys explicitly passed (0 failed, 0 pending, 0 skipped); Phase 5 is complete within the agreed scope; see [Phase 5 report](reports/Phase5_migration.report.md).

## Phase 6 progress

Authorized 2026-12-03 from clean HEAD `7fe4a7caf2d5e96248ae5661eb33ca95fa9a6ab3`. Removed DaggerConventionPlugin, registration and Dagger/javax catalog aliases; README/AGENTS DI metadata now describes Metro. Fresh opt-in metadata audit inspected 628 compile/runtime/processor classpaths across all main modules and the convention build. No Dagger compiler/Hilt/Metro interop coordinate; Room compiler 2.8.3 retained in eight KSP configurations. App runtime retains SDK Dagger 2.43.2; the known prod Android-test futures conflict persists and unresolved branches are not claimed audited complete. Convention plugin validation passed. Normal build/test matrix, fresh SDK dependencyInsight, both guards/formatting, real-device recreation/delegated sync and both-app startup/core smoke passed. Common test task was up-to-date. All temporary DI entries are closed with technical evidence; The user explicitly reported all six Phase 6 manual journeys PASS: 6 passed, 0 failed, 0 pending, 0 skipped. Phase 6 is complete within the agreed scope. Results are specific to Phase 6; Phase 5 acceptance is not inherited. Historical ForYou failures and excluded checks retain their status. See [Phase 6 report](reports/Phase6_migration.report.md) and [audit scope](discovered_artifacts/phase6-classpath-audit.md). No Phase 7/skill execution. The user reported a minor lag on one fresh launch that could not be reproduced and considered it isolated and unrelated to DI migration. Emulator involvement and the cause/relationship to DI remain unconfirmed. This is a qualitative observation, not performance verification; performance checks remain excluded.

## Phase 7 progress

Authorized 2026-12-03 from clean committed HEAD `ad47764a15f2ab5887ebed89f6c8197719dd3093`. Final matrix shell-197 retained only the three historical ForYou screenshot failures (same names/assertion locations); other selected suites, explicit app screenshot verification, builds/guards/formatting passed or were up-to-date with exact freshness recorded. Fresh device recreation (1), delegated sync (1), in-memory Room (12) and both-app launch/core smoke passed on API 37. No application/build/guard/baseline changes. The Phase 6 628-classpath audit and SDK/temporary closure are carried from unchanged committed inputs, not a fresh metadata execution. [Phase 7 report](reports/Phase7_migration.report.md) and [final migration report](reports/Final_migration.report.md) are written. The user explicitly reported all six Phase 7 journeys PASS: 6 passed, 0 failed, 0 pending, 0 skipped. Results are specific to Phase 7; Phase 6 acceptance is not inherited. Phase 7 and the code migration are complete within the agreed scope. The Phase 6 qualitative launch-lag observation is not promoted to Phase 7 or performance evidence. Known failures/limits and four excluded checks retain their status. Phase 7 and the code migration are accepted within the agreed scope. Phase 8 was subsequently explicitly authorized and is complete; its documentation-only validation does not relabel prior application checks.

## Phase 8 progress

Explicitly authorized on 2026-12-03 from clean committed HEAD `ec0204ea948b288d27def2a49c327fe31196b681`. Created the portable [dagger-to-metro-migration skill](skills/dagger-to-metro-migration/SKILL.md), two references and four reporting templates. No project identifiers, versions, module names or fixed phase count are embedded. Structural validator passed after supplying PyYAML from an isolated temporary directory; relative links, generic-content scan and local scenario walkthrough passed. No independent migration execution is claimed. Application/build inputs are unchanged, so the Phase 7 runnable evidence is explicitly carried; historical failures, dependency audit limits, exclusions and manual acceptance provenance are unchanged. See [Phase 8 report](reports/Phase8_migration.report.md) and final-report addendum. No installation, commit or push performed.

## Completion checklist

- [x] Metro 1.6.0 selected from tagged evidence; native route and Phase 2 compatibility compile gate established.
- [x] 87 matching Kotlin files and 35 modules inventoried; representative classpaths reconciled with baseline limitations.
- [x] Temporary Metro Dagger interop exercised on a real path.
- [x] Production/test roots and Activity child generated by Metro using temporary binding interop.
- [x] Shared bindings/services/test support native Metro; dispatcher pilot retired (Phase 4 automated/runnable evidence).
- [x] All production/test bindings and factories native Metro (Phase 5 compilation, selected tests, both-app smoke and 6/6 explicit user manual passes).
- [x] No project-owned Dagger DI/compiler or Metro Dagger interop remains; required SDK transitives classified (Phase 6 source/628-classpath audit, with unresolved prod-test branches explicitly limited).
- [x] All temporary register entries closed with evidence (Phase 6; permanent E01/E02 boundaries retained).
- [x] Agreed final checks and 6/6 explicit Phase 7 manual acceptance recorded; historical failures, exclusions and audit limits retained.
- [x] Phase 1–8 reports and separate final migration report/addendum complete.
- [x] Reusable generic skill created and validated last; application evidence carried with unchanged inputs.
