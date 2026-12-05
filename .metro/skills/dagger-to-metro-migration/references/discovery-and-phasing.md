# Discovery and phasing

## Establish the starting point

Record branch/revision, working tree state, user changes, requested mode and authorized scope. Read repository instructions and existing migration records. Choose record locations appropriate to the target project.

Determine whether the project actually uses plain Dagger, Hilt, Anvil, generated factories or a mixture. Do not treat Hilt-specific component lifecycles as ordinary Dagger components; inventory their generated behavior before choosing a route.

Record Kotlin, Gradle, AGP where applicable, KSP/kapt, JVM targets and execution JDKs, convention/included builds, plugin resolution and dependency catalogs. Verify the selected Metro release's compatibility and supported interop options from tagged sources.

A plugin artifact's Java requirement, a convention module's bytecode target and Gradle's execution JDK are separate constraints. Do not add the plugin implementation as a convention compile dependency merely to apply a plugin ID. Diagnose variant selection before changing toolchains or suppressing compatibility checks.

## Inventory actual consumers

Search all production/flavor/build-type/test/test-fixture source sets and included builds, excluding generated outputs from editable source counts. Reconcile automated matches with semantic usages.

| Area | Capture |
|---|---|
| Roots | Components, subcomponents, dependencies, builders/factories, instance inputs, accessors and bootstrap calls |
| Bindings | Modules/includes, provider/binds declarations, injectable constructors, members, visibility and source-set selection |
| Lifetime | Scope and qualifier definitions, owners, creation order, child ownership, disposal and coroutine scope use |
| Deferred creation | Lazy/Provider sites, creator maps, side effects and timing requirements |
| Multibindings | Contributions, keys, sets/maps, provider-valued maps and producer/consumer representations |
| Assisted creation | Factory interfaces, parameter types/names/identifiers, callers and generated implementations |
| Framework boundaries | Application/Activity/services, ViewModels, saved state, workers, startup initializers and early access |
| Tests | Alternate roots, fake binding sets, per-test ownership and graph identity assertions |
| Build | Plugin/convention application, direct aliases, processors, generated references and dependency guards |

Include non-Kotlin consumers and Java-facing APIs. Annotation names alone are insufficient: classify each match as active DI, tooling injection, documentation, generated output or unrelated use.

Trace declared dependencies and resolved runtime/compile/processor classpaths separately. Include variants and tests, platform targets, included builds and build logic. Use dependency insight for retained coordinates. Mark unresolved configurations explicitly; a resolution failure cannot prove absence.

## Baseline and invariants

Capture representative passing behavior and existing failures with exact task/test identities. Record task freshness, environment and evidence links.

Agree on relevant checks and exclusions rather than prescribing a fixed list. Typical invariants include:

- Same parent-scoped object shared across consumers; separate child owners receive separate child-scoped instances.
- No Activity, request or session object retained by a longer-lived graph.
- ViewModel owner/key/arguments/extras/saved-state behavior preserved.
- Deferred creators remain deferred; unscoped providers retain repeated-creation behavior.
- Persisted worker names, delegation inputs and scheduling semantics unchanged.
- Test fake compositions stay isolated from production bindings and other tests.
- Existing stored data survives upgrade and relaunch.

Use targeted tests where they resolve a real migration risk; avoid tests that merely restate annotation syntax.

## Phase design

Choose the number of phases from dependency direction, graph boundaries and runnable integration slices. An example sequence is discovery, interop pilot, root cutover, native bindings/integration, removal audit and final verification. Combine or split stages as evidence requires; this is not a mandatory phase count.

Assign every discovered module/site an owner phase, prerequisites, planned replacement, tests and cleanup condition. Update assignments after discovery, not just the summary status.

A root cutover can require processing or metadata changes in upstream modules. Do not defer necessary integration while declaring a broken graph stage complete. A real pilot must feed an existing consumer and preserve graph ownership; an unused sample graph proves little.

For each phase specify:

1. Concrete changes and scope boundaries.
2. Temporary entries introduced, continued or closed.
3. Exact build/test/runtime gates and baseline exceptions.
4. Application variants and representative startup/interaction evidence.
5. Documentation updates and any explicit user acceptance checkpoint.

Keep all affected applications buildable, installable and runnable at phase completion. If a gate cannot be verified, record pending/blocked and follow the agreed checkpoint process.

## Maintain records

After each meaningful discovery or completed phase, reconcile the living plan, site/module assignments, source inventory, dependency audit and temporary register. Preserve historical phase IDs and outcomes when replanning.

Phase reports should identify commands, failures/corrections, fresh versus carried evidence and manual results. A final report reconciles removal claims with these records. Use the bundled templates as adaptable outlines; avoid duplicate files that provide no distinct information.

Only ask for decisions that materially affect scope, supported targets, behavior, dependency retention or an unresolved requirement. Do not invent user acceptance or proceed past an explicit authorization boundary.
