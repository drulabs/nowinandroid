# Temporary solution register — Phase 1

No migration adapter is implemented yet. Both apps must remain runnable after every phase; see verification-strategy.md.

| ID | Planned sites / mechanism | Reason and lifetime rule | Owner / removal condition | Status |
|---|---|---|---|---|
| T01 | Metro convention includeDagger; automatic interop-dagger | Annotation/runtime compatibility; no independent singleton owner | Phase 6: last app foreign annotation/type/generated consumer gone; no Metro interop config/artifact | Planned |
| T02 | DaggerConventionPlugin; module KSP and test processor inputs | Only compilations still requiring Dagger-generated factories/roots | Phase 3–6: exact last consumer removed; native compilation passes | Planned |
| T03 | Existing Module/facade binding containers and graph composition | Keep explicit assembly across module boundaries | Phase 4/5: native containers replace every legacy include | Planned |
| T04 | App DI javax qualifiers/scopes/providers; four dagger.Lazy type sites | Preserve qualifiers, graph caching and deferred initialization | Phase 4/5: native consumers and graph scope checks pass | Planned |
| T05 | Optional Class/KClass interop flag at root compilation | Existing seven ClassKey entries use Class keys | Phase 5: native map producers/consumer/tests agree | Conditional |
| T06 | core:common dispatcher legacy module + Metro graph + public Dagger-facing DispatchersModule adapter | Phase 2 real-path pilot; only static dispatcher values, no scoped service duplication | Phase 3/4: root includes native dispatcher providers, delete forwarding adapter/standalone pilot graph | Planned pilot |
| T07 | Any additional root/test/source-set adapter | Add only when needed; log exact site and graph ownership | Named owner phase and consumer-based removal condition required | Reserved; not active |

For each introduced entry add exact file/declaration, phase/commit, mechanism, scope owners, alternatives, runtime smoke evidence, blockers, deletion test and final status. Planned → active → removed/native replacement. Report every carried entry after each phase. Never close solely because a phase ended.

## Permanent scope classification — not a temporary workaround

E01: Firebase Performance 21.0.3 remains unchanged, including Dagger/Javax/Jakarta dependencies it requires. The user explicitly confirmed this. Remove project-owned Dagger DI/compilers/interop while preserving required third-party transitives. E01 is a permanent accepted dependency boundary, not migration debt to remove later. Do not investigate replacement SDKs or exclude dependencies to achieve a zero-artifact claim.

E02: RootPlugin/Badging javax injection is Gradle service injection, not application DI. Keep it and classify it in the final audit.
