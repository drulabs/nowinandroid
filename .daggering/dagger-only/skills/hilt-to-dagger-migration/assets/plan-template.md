# Hilt-to-Dagger migration plan: {{target_name}}

**Status:** {{planning_or_execution_status}}
**Record location:** {{target_relative_record_directory}}

Template instructions: replace double-braced fields using observed facts or explicit unknowns. Adapt batch names/count to the graph and authorized scope. Remove these template instructions from the generated plan. Do not mark proposed work complete.

## Purpose and behavioral contract

{{reason_for_migration_and_explicit_scope}}

Preserve {{features_navigation_owners_arguments_state_persistence_workers_and_variant_behavior}}. Record separately authorized changes rather than folding redesign into DI conversion.

## Authorization and execution boundaries

- Requested mode/scope: {{advice_plan_discovery_named_phase_or_full_migration}}.
- Review/approval gates actually requested: {{specific_gates_or_none}}.
- Manual acceptance contract: {{required_journeys_and_feedback_or_other_agreed_validation}}.
- Out of scope: {{unrelated_upgrades_redesigns_or_other_framework_migrations}}.
- Existing user edits/instructions to preserve: {{summary}}.
- Publication/version-control actions: {{explicit_authorization_or_not_requested}}.

Routine work within an authorized execution scope does not require a newly invented approval. Keep any explicitly required approval pending until a real response is recorded.

## Baseline

| Item | Observed value / evidence |
| --- | --- |
| Checkout/ref and working tree | {{baseline_and_existing_changes}} |
| Modules/included builds | {{counting_rule_and_inventory_link}} |
| Variants/source sets/toolchain | {{observed_configuration}} |
| Hilt/Dagger/compiler/other processors | {{versions_and_consumers}} |
| Startup/storage/background compatibility | {{current_contract}} |
| Automated baseline | {{commands_results_or_not_run}} |
| Manual behavior baseline | {{actual_user_or_device_evidence}} |
| Known failures/access gaps | {{limits_and_evidence}} |

## Phase overview

Suggested structure; split/combine batches based on discovery rather than copying counts.

| Phase | Scope / primary modules | Prerequisites | Status / report |
| --- | --- | --- | --- |
| Discovery | {{all_modules_and_hilt_responsibilities}} | Baseline | Planned |
| Foundation batch | {{assigned_modules}} | {{graph_requirements}} | Provisional |
| Shared-services batch | {{assigned_modules}} | {{graph_requirements}} | Provisional |
| Feature batch | {{assigned_modules}} | {{graph_requirements}} | Provisional |
| Root-integration batch | {{assigned_modules}} | {{graph_requirements}} | Provisional |
| Review | Prior reports, adapters and deferred concerns | Migration batches | Planned |
| Final verification | Whole-scope audit, authorized cleanup, acceptance and overall report | Review | Planned |

## Discovery deliverables

- Complete categorized usage inventory with stable IDs, precise sites and replacements.
- Dependency/catalog/plugin/processor audit with consumers and retention conditions.
- Module matrix with explicit counting rules, complexity, primary batch and cross-batch prerequisites.
- Owner/lifetime and explicit production/test graph proposal.
- Retention ledger for temporary bridges/dependencies.
- Baseline validation and manual journeys mapped to affected paths.
- Recorded unknowns/access limits and concrete next-batch scope.

Use local links to generated artifacts after their paths are known. Discovery does not itself authorize implementation.

## Per-batch execution contract

Instantiate this section for each migration batch:

### {{batch_name}}

- Primary modules/sites: {{inventory_and_module_links}}.
- Cross-batch integration: {{external_to_batch_files_reason_and_cleanup_owner}}.
- Intended graph/factory change: {{concrete_owner_and_binding_design}}.
- Behavior/lifetime invariants: {{preserved_contracts}}.
- Dependencies/plugins removed/retained: {{exact_entries_and_consumers}}.
- Temporary compatibility: {{retention_ids_or_none}}.
- Automated checks: {{actual_task_commands_variants_and_expected_invariants}}.
- Manual guide: {{actual_routes_expected_behavior_and_feedback_requirements}}.
- Report path: {{phase_report_path}}.
- Completion gates: {{implementation_audit_validation_acceptance_and_concern_status}}.
- Current outcome/status: {{observed_state_not_planned_as_passed}}.

## Review stage

Read every batch report and inspect all deferred dependencies/concerns against current source. Record each resolved item, continuing consumer, baseline follow-up, accepted limitation or unresolved decision. Remediate authorized migration residues with relevant checks; request direction for concrete choices that cannot be resolved safely from existing context. Log actual user responses.

## Final verification stage

1. Audit all target modules/source sets, build logic, catalog, conventions, manifests, CI and dependency records.
2. Classify each match; retain history/content. Record actual exclusions and access limitations.
3. Resolve relevant production/flavor/test/processor/plugin dependency configurations and identify transitives.
4. Present exact unused cleanup candidates and shared-key checks. Follow only the approval gates specified above.
5. Apply authorized cleanup; repeat source/dependency and affected build/test/formatting/guard checks.
6. Supply final concrete manual journeys; record results and explicit skips without inventing coverage.
7. Finalize a final-phase report and a separate overall migration report; reconcile plan/inventory/retention.

## Completion criteria

- [ ] All Hilt responsibilities replaced or authorized scope boundaries documented.
- [ ] Every primary module assignment and integration dependency accounted for.
- [ ] Temporary bridges removed, or any remaining required scope handled explicitly.
- [ ] Approved active Hilt build/dependency consumers removed and checked after cleanup.
- [ ] Ordinary Dagger/unrelated processor requirements preserved.
- [ ] Agreed automated verification completed; failures/cache states recorded.
- [ ] Agreed manual acceptance completed, with actual feedback and limits.
- [ ] Reports, inventory, retention and plan reconciled.
- [ ] Overall status accurately reflects unresolved required work and accepted limitations.

## Evolution and decision log

| Revision / evidence baseline | Change / user input | Resulting scope/status |
| --- | --- | --- |
| {{revision}} | {{reason_or_actual_user_input}} | {{effect}} |
