# Hilt migration discovery: {{target_name}}

**Baseline:** {{checkout_ref_working_tree_and_inspection_revision}}
**Scope/limits:** {{modules_variants_sources_exclusions_and_access_limits}}

Template instructions: replace fields, repeat rows/entries as needed, preserve stable IDs across execution and distinguish historical from current locations. Unknown is a valid value; an unmeasured zero is not. Split this record into topic files only if it improves use.

## Counting rules and baseline

{{rules_for_files_sites_annotations_modules_tests_and_generated_exclusions}}

| Metric | Value | Meaning / evidence |
| --- | --- | --- |
| Registered modules / included builds | {{observed}} | {{counting_rule}} |
| Handwritten source files / lines, if measured | {{observed_or_not_measured}} | {{scope}} |
| Hilt usage sites | {{categorized_totals}} | {{overlap_and_reconciliation}} |
| Test source methods / actual executed cases | {{separate_values_or_unknown}} | {{baseline_links}} |
| Coverage | {{measured_result_or_not_measured}} | {{tool_variant_scope_or_no_claim}} |

## Usage inventory

| ID | Category | Module / source set | Exact file/symbol/location and API | Current responsibility / owner | Plain Dagger replacement | Batch / current status |
| --- | --- | --- | --- | --- | --- | --- |
| H001 | {{category}} | {{module_source_set}} | {{all_sites_if_grouped}} | {{behavior_scope_defaults}} | {{replacement_and_validation}} | {{batch_status}} |

Categories to consider: application bootstrap, framework entry points, module assembly/scopes/default bindings, context qualifiers, ViewModels/navigation/assisted creation, worker/startup, tests, build integration and non-DI content/history. Include categories only when observed.

## Reusable ordinary Dagger

| Mechanism / annotation | Exact sites / count | Retain or adapt | Reason |
| --- | --- | --- | --- |
| {{mechanism}} | {{measured_locations}} | {{decision}} | {{scope_and_processor_requirements}} |

## Dependencies and plugins

| ID | Declaration / coordinates / key | File / source set | Direct and inherited consumers | Retain / remove / replace | Safe removal and verification |
| --- | --- | --- | --- | --- | --- |
| D001 | {{exact_candidate}} | {{location}} | {{complete_consumer_list_or_unknown}} | {{decision}} | {{condition_and_resolved_configurations}} |

Check shared version keys, root apply-false declarations, convention registration, test processors, included builds and unrelated KSP/KAPT consumers. No cleanup is implied by a discovery entry.

## Owner/lifetime reconstruction

| Owner/component | Existing scope and bindings/defaults | Creation / destruction | Parent/child visibility | Explicit owner/factory design |
| --- | --- | --- | --- | --- |
| {{owner}} | {{bindings}} | {{triggers}} | {{relationships}} | {{preserved_lifetime}} |

Include distinct production/test compositions and process boundaries where present. Record earliest startup access and any configuration-retained/ViewModel-scoped resources.

## Module assignments

| Module | Source metrics / Hilt responsibilities | Dependencies / variants / tests | Complexity rationale | Primary batch / verification-only | Cross-batch integration |
| --- | --- | --- | --- | --- | --- |
| {{module}} | {{measured_or_unknown}} | {{consumers_and_checks}} | {{risk_factors}} | {{one_primary_owner}} | {{prerequisite_or_bridge}} |

Reconcile every registered module exactly once under the stated counting rule, including test support/build logic. Record retired modules during execution without rewriting historical totals.

## Temporary retention ledger

| ID | File/dependency/boundary | Consumer and reason | Introduced / cleanup owner | Removal condition / tests | Current status and evidence |
| --- | --- | --- | --- | --- | --- |
| R001 | {{exact_location}} | {{consumer_chain}} | {{batch_pair}} | {{concrete_condition}} | {{planned_active_removed_or_verified}} |

## Findings and decisions

| ID | Finding / unknown | Evidence | Decision / owner / next action |
| --- | --- | --- | --- |
| F001 | {{finding}} | {{source_or_result}} | {{replacement_or_actual_user_decision}} |

## Validation map

| Changed path | Automated checks | Manual route / expected behavior | Baseline / limits |
| --- | --- | --- | --- |
| {{owner_or_binding_flow}} | {{observed_commands}} | {{concrete_route}} | {{available_evidence}} |

## Discovery outcome

{{reconciled_counts_principal_choices_scope_gaps_and_readiness_for_next_authorized_batch}}
