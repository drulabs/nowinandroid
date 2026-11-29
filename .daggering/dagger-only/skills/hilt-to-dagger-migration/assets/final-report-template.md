# Overall Hilt-to-Dagger migration report: {{target_name}}

**Status:** {{complete_within_verified_scope_or_exact_pending_work}}
**Final inspected baseline:** {{ref_and_working_tree}}
**Evidence index:** {{local_links_to_generated_reports}}

Template instructions: summarize the whole migration independently of the final phase report. Replace fields with evidence and accepted limits. Do not describe proposed or unanswered work as complete.

## Purpose and acceptance contract

{{reason_scope_behavior_baseline_and_authorized_exclusions}}

## Initial and resulting architecture

| Responsibility | Original Hilt integration | Explicit Dagger result | Lifetime / compatibility evidence |
| --- | --- | --- | --- |
| Application/bootstrap | {{initial}} | {{result}} | {{evidence}} |
| Framework/retained scopes | {{initial_or_not_used}} | {{result}} | {{evidence}} |
| ViewModels/navigation/saved state | {{initial_or_not_used}} | {{result}} | {{evidence}} |
| Workers/early startup | {{initial_or_not_used}} | {{result}} | {{evidence}} |
| Services/other callbacks | {{initial_or_not_used}} | {{result}} | {{evidence}} |
| Tests/fakes/runner | {{initial}} | {{result}} | {{evidence}} |
| Build/processors/dependencies | {{initial}} | {{result}} | {{evidence}} |

## Phases and module coverage

| Phase/batch | Modules / scope | Outcome | Report / concerns |
| --- | --- | --- | --- |
| {{phase}} | {{actual_module_assignments}} | {{verified_state}} | {{evidence}} |

{{module_counting_rules_retired_modules_verification_only_modules_and_cross_batch_work}}

## Decisions and bottlenecks

{{major_owner_factory_and_intermediate_compatibility_choices_with_rationale}}

| Retention/concern ID | Original blocker | Resolution / accepted limit | Current evidence |
| --- | --- | --- | --- |
| {{id}} | {{consumer_chain}} | {{outcome}} | {{source_or_verification}} |

## Dependency and source cleanup

- Exact removed libraries/plugins/processors/catalog/version declarations: {{list_or_audit_link}}.
- Ordinary Dagger and other processors retained: {{observed_requirements}}.
- Final source/build match classification: {{active_vs_history_content_generated_and_access_limits}}.
- Resolved configurations checked: {{actual_list_and_direct_transitive_result}}.
- Cleanup approval, if required: {{actual_proposal_response_and_action_or_not_required}}.

## Validation summary

| Evidence | Actual result | Fresh/cache/prior evidence / limits |
| --- | --- | --- |
| App variants and production root | {{result}} | {{scope}} |
| Graph/factory/owner/saved-state tests | {{result}} | {{scope}} |
| Test graphs/storage/fakes | {{result}} | {{scope}} |
| Worker/framework/device paths | {{result}} | {{scope}} |
| Screenshots/formatting/dependency guards | {{result}} | {{scope}} |
| User manual journeys | {{per_journey_results}} | {{actual_feedback}} |

Do not add totals/percentages unless measured and scoped. Preserve exact known baseline failures, unavailable environments, accepted skips and unanswered required checks.

## Remaining concerns and unclaimed coverage

{{known_failures_access_limits_device_process_death_backend_retry_delivery_performance_and_user_decisions}}

## Completion decision

{{why_the_agreed_gates_are_met_or_the_exact_work_that_remains}}

The final migration report must distinguish complete implementation from dependency cleanup and acceptance. State whether temporary bridges remain and why. If a required gate is pending, keep completion pending. If the gates are met, record completion within the verified scope without implying excluded scenarios were tested.

## Future boundary

{{documented_baseline_for_later_work_without_starting_unrequested_migration_or_publication}}
