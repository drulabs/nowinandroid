---
name: hilt-to-dagger-migration
description: Plan, discover, and execute Android Hilt-to-plain-Dagger migrations while preserving graph lifetimes, Android entry points, ViewModel ownership, background work, and test isolation. Use for Hilt removal or an authorized migration phase; not for adopting Hilt or migrating to another DI framework.
---

# Hilt to plain Dagger migration

Replace Hilt's generated Android integration with explicit Dagger graphs while preserving observable behavior. Retain useful ordinary Dagger bindings and the application's existing architecture. This skill and all of its guides/templates are self-contained; no originating project, report, other skill, fixed tool server, or network lookup is required to follow the workflow.

## Choose the execution mode

Infer scope from the request and existing agreements before editing:

- **Advice:** explain tradeoffs or a migration route; do not change files.
- **Plan only:** inspect enough to create an actionable plan and local artifacts; do not migrate implementation.
- **Discovery only:** inventory usage, alternatives, dependencies and module batches; do not change application/build/test behavior.
- **Named phase:** execute that phase and its necessary integration/verification work; do not automatically advance.
- **Full migration:** carry the authorized migration through its gates. Do not manufacture a new approval requirement for every routine edit.

Honor explicit review-before-edit agreements and user-requested cleanup approval gates. Track approval as pending until an actual answer arrives. A request for a plan is not permission to execute it; permission to execute a phase includes its ordinary reversible implementation and validation work.

If no migration record directory was specified, use `migration/hilt-to-dagger/` relative to the target checkout. Keep generated plans/reports there, separate from this skill. Reuse an existing record set instead of creating conflicting plans.

## Load only the relevant resources

- Before discovery or grouping modules, read [discovery and phasing](references/discovery-and-phasing.md).
- Before modifying graphs, factories, framework classes or build integration, read [replacement recipes](references/dagger-replacements.md), focusing on the applicable sections.
- Before baselining, testing or declaring a phase complete, read [verification and closeout](references/verification-and-closeout.md).
- Copy/adapt the [plan](assets/plan-template.md), [discovery record](assets/discovery-template.md), [phase report](assets/phase-report-template.md) and [final report](assets/final-report-template.md) when those outputs are needed. Replace template fields with observed facts or explicit unknowns; do not fabricate evidence.

## Establish the baseline

Record the checkout/ref, existing edits, instructions, module/build structure, variants, DI/compiler versions and available verification. Inspect IDE buffers when editor-aware APIs exist; preserve user changes.

Identify the current working behavior and persistence assumptions. A migration must preserve existing-data upgrades as well as fresh startup. Do not clear storage, change database schemas, rename persisted work, or regenerate visual baselines to make DI checks pass.

Run representative baseline checks when they will distinguish migration regressions from pre-existing failures. Reuse credible recent evidence when unchanged; label it as prior evidence. Do not equate source test counts with executed tests or coverage.

## Default phase structure

Use these stages as a starting point, adapting batch count/order to the actual dependency graph and the user's plan. A small application may need fewer batches; do not split work merely to fill a table.

| Stage                  | Outcome                                                                                                          |
|------------------------|------------------------------------------------------------------------------------------------------------------|
| Discovery              | Categorized usage/dependency inventory, replacement design, complete module assignments and validation baseline. |
| Foundation batch       | Ordinary binding/qualifier/compiler foundations, with compatible consumers.                                      |
| Shared-services batch  | Data/storage/network/service bindings and flavor selection wired explicitly.                                     |
| Feature batch          | ViewModel/owner/navigation integration and feature modules migrated.                                             |
| Root-integration batch | Application/framework/worker/test roots cut over; intermediate bridges retired.                                  |
| Review                 | Previous reports and all deferred concerns reconciled against current source.                                    |
| Final verification     | Source/build/dependency audit, authorized cleanup, automated/manual acceptance and final report.                 |

Assign each Gradle module one primary batch, including verification-only modules and test/build-logic modules. Mark necessary edits in another batch's module as cross-batch integration work, with reason and cleanup ownership.

## Core invariants

1. **Graph ownership is behavior.** Preserve singleton, retained, Activity, Fragment, service, view and ViewModel lifetimes where actually used. Removing a Hilt scope annotation without replacing its owner is not a migration.
2. **Keep one authoritative production graph per intended owner/process.** Do not introduce a second singleton graph beside a live Hilt graph. A scoped instance is shared by component instance, not globally by annotation name.
3. **Preserve Android initialization.** Dependencies must exist before first use, including superclass callbacks, navigation setup, initializers, providers and worker creation. Inspect earliest access; do not rely on Application.onCreate occurring first.
4. **Preserve lifecycle ViewModel ownership.** Let AndroidX stores/factories own reuse and restoration. Keep existing owner, key, arguments and CreationExtras. Do not construct ViewModels in ordinary composable recomposition.
5. **Preserve worker persistence.** Keep enqueued class identities, routing/input keys, unique-work policy and scheduling behavior unless a separately authorized compatibility change is required.
6. **Preserve test composition.** Install the intended test graph before framework objects launch. Test and application must observe the same graph-local fake instances, with cleanup between tests.
7. **Keep intermediate states runnable.** Removing InstallIn disconnects automatic assembly. Include converted modules explicitly or use narrow, temporary Hilt adapters until root cutover. Track every adapter and remove it when its last consumer migrates.
8. **Keep useful Dagger and unrelated processors.** Inject, Module, Binds, Provides, Lazy, Provider, qualifiers, scopes, multibindings and assisted injection are not automatically Hilt-specific.
9. **Avoid unrelated upgrades/redesigns.** Use compatible pinned Dagger/compiler tooling where possible. Do not simultaneously migrate navigation, storage, annotation-processing backends or another DI framework without a demonstrated prerequisite or authorization.
10. **Completion requires evidence.** Separate implementation, source cleanup, resolved dependency cleanup, automated validation and user acceptance. Preserve accepted limits and known failures.

## Execute a migration batch

1. Read its inventory entries, upstream graph requirements, prior reports and retention ledger.
2. Select the smallest coherent graph change. Confirm ordinary Dagger processing for every source set declaring a component or assisted/generated factory.
3. Implement module/factory/owner changes together with necessary root/test integration.
4. Remove that batch's Hilt imports/dependencies/plugins when safe. If something must remain, log the exact consumer, reason, owner and removal condition.
5. Build/test the affected variants and meaningful DI/lifecycle paths. Compare failures to baseline; resolve migration regressions.
6. Search the entire batch scope, including Gradle/manifests/tests. Explain retained matches; distinguish text content from active DI.
7. Write the phase report with created/modified/deleted files, decisions, remaining concerns, exact commands and results, manual journeys, user feedback and exclusions.
8. Update the plan/inventory/retention status. Stop at the user's requested boundary or a required pending decision; continue other independent authorized work when possible.

If blocked by an unresolved ownership/design decision, report the concrete dependency chain and options, then request direction. Do not silently promote a short-lived binding to singleton, weaken tests, or claim a phase complete.

## Review and final acceptance

Re-read batch reports and check every carried concern against actual source. Close each with evidence, an explicit accepted limitation, or a documented blocker. An old concern is not resolved merely because its owning batch ended.

Perform both a source/configuration audit and relevant resolved production/test/processor dependency checks. Catalog declarations with no consumers differ from installed artifacts; runtime graphs differ from build/processor graphs.

Prepare exact remaining deletion candidates, including shared version-key consumers. Obtain any approval explicitly required by the user or plan, then apply only the authorized cleanup and repeat relevant verification. Do not impose a new approval gate solely because this skill is being used.

Request the agreed final manual checks with concrete navigation paths and expected behavior; record each result and what was not tested. If feedback is required but absent, mark manual acceptance pending. Honor explicit skips without claiming the skipped behavior works.

Create a final report separate from the last phase report. Mark the migration complete only when its authorized scope and acceptance gates are satisfied, with remaining limitations visible. Do not start a different DI migration, publish, commit or push merely because this migration is complete.
