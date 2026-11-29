# {{phase_name}} migration report

**Status:** {{planned_implemented_awaiting_acceptance_or_complete_within_scope}}
**Inspected baseline:** {{ref_and_existing_changes}}
**Authorized scope:** {{request_and_execution_boundary}}

Template instructions: distinguish plans from actual results. Repeat rows as needed; use explicit not-run/pending/unknown states rather than inventing passes. Remove template instructions from the generated report.

## Outcome

{{concrete_graph_behavior_change_and_why}}

| Gate | Status / evidence |
| --- | --- |
| Implementation | {{state}} |
| Source/configuration audit | {{state_and_scope}} |
| Dependencies | {{declared_and_resolved_state}} |
| Automated validation | {{state}} |
| Manual acceptance | {{actual_feedback_or_pending}} |
| Remaining concerns | {{resolved_accepted_or_blocked_ids}} |

## Modules and graph changes

- Primary modules/sites: {{module_and_inventory_ids}}.
- Cross-batch files and justification: {{necessary_integration}}.
- Before/after owners, bindings and factories: {{design}}.
- Preserved behavior/lifetimes/persistence/variants: {{contracts}}.

## Files affected

| Action | Path | Purpose / reason |
| --- | --- | --- |
| {{created_modified_deleted}} | {{actual_path}} | {{change}} |

List the complete phase diff, not only the most interesting files. Distinguish phase-created changes from pre-existing user edits.

## Decisions and concerns

| ID | Issue / dependency | Evidence / decision | Status / cleanup owner / verification |
| --- | --- | --- | --- |
| C001 | {{issue}} | {{rationale_or_actual_user_input}} | {{closure_or_next_step}} |

## Dependency and retention changes

| Entry / configuration | Action | Consumers / reason | Retention ID or verification |
| --- | --- | --- | --- |
| {{coordinate_plugin_alias_or_version_key}} | {{removed_added_retained}} | {{observed}} | {{evidence}} |

## Source/configuration audit

- Patterns and scope: {{actual_queries_including_gradle_manifests_and_tests}}.
- Counting and exclusions: {{direct_reads_index_limits_generated_or_inaccessible_paths}}.
- Remaining matches: {{classified_active_unused_history_content_generated}}.
- Result: {{zero_unexplained_active_matches_or_named_remaining_consumer}}.

## Resolved dependency evidence

| Module/build | Configuration | Command / log | Result / direct or transitive origin |
| --- | --- | --- | --- |
| {{module}} | {{actual_configuration}} | {{exact_invocation_and_artifact}} | {{observed_or_not_checked}} |

## Automated verification

| Exact command / variant / device | Result | Execution/cache state | Evidence / limitation |
| --- | --- | --- | --- |
| {{invocation}} | {{exit_and_test_counts_if_known}} | {{executed_cached_up_to_date_or_not_run}} | {{log_or_report}} |

Failed attempts are separate entries; record causes/fixes and which later check establishes recovery. Distinguish baseline failures from demonstrated migration regressions. Do not infer behavioral coverage from assembling a test APK or resolving dependencies.

## Manual guide and results

| Journey / affected injection path | Actions / expected result | User/device result | Limitations |
| --- | --- | --- | --- |
| {{path}} | {{concrete_route}} | {{pass_fail_skipped_pending}} | {{observed_exclusion}} |

User observations: {{actual_feedback_or_not_received}}.
Unclaimed coverage: {{device_wide_process_death_backend_retry_delivery_performance_or_other_limits}}.

## Approval and user-input log

Use approval entries only for a user/plan-required gate or a genuinely unresolved scope decision; do not add routine permission requests.

| Context / exact proposed action | Actual user response | Resulting action / verification |
| --- | --- | --- |
| {{question_or_direction}} | {{response_or_pending}} | {{effect}} |

## Completion and next boundary

- [ ] Authorized implementation complete.
- [ ] Full affected-file list, decisions and retention updated.
- [ ] Active references/resolved dependencies verified for the stated scope.
- [ ] Required automated checks completed or limitations explicitly resolved.
- [ ] Required manual acceptance received or an explicit accepted exclusion recorded.
- [ ] Plan/inventory/reports reconciled.

{{actual_completion_state_remaining_work_and_next_authorized_boundary}}
