# Temporary solution register

Every temporary solution must preserve buildability, installation, launch and agreed core journeys for both :app and :app-nia-catalog at each phase boundary. Record its runtime smoke evidence in the phase report; a workaround that leaves an app broken cannot be deferred to a later phase.

No temporary solution is implemented yet. Entries below are planned candidates, not current dependencies or approved implementation choices.

| ID | Candidate | Reason | Owner / removal condition | Status |
|---|---|---|---|---|
| T01 | includeDagger and interop-dagger | Let Metro consume retained Dagger declarations during conversion | Phase 6: last foreign binding/type removed; native builds and resolved audits pass | Planned |
| T02 | Dagger KSP/runtime retained in selected compilations | Existing roots or consumed generated factories still require them | Phases 3–6: exact last generated consumer removed | Planned |
| T03 | Dagger module/facade containers exposed to Metro | Keep intermediate assembly functional | Phase 4/5: equivalent native composition verified | Planned |
| T04 | javax application DI qualifiers/scopes/providers | Bridge current API during native conversion | Phase 4/5: native bindings and consumers migrated; classify Gradle injection separately | Planned |
| T05 | Class/KClass map-key compatibility flag | Only if existing creator map cannot migrate coherently at cutover | Phase 5: native producer/consumer key agreement verified | Conditional; not selected |
| T06 | Graph-level dependency adapter | Only if pilot requires a public graph boundary | Phase 3: Metro owns root and adapter no longer needed | Conditional; not selected |

For each introduced entry add: exact files and declarations; introduction phase/commit; mechanism (annotation/runtime/graph interop); original and temporary scope owners; sharing/lifecycle implications; alternative considered; consumers blocking removal; responsible phase; removal test; current status and evidence.

Allowed progression: planned → active → removed (or superseded by documented native implementation). Record deferral explicitly in every phase report. Never close an item only because its owning phase ended.

Add new entries for any factory wrapper, visibility workaround, duplicate annotation, compiler flag or test adapter. No active Dagger/interop exception may remain when complete Dagger removal is declared.
