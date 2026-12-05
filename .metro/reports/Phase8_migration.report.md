# Phase 8 — Reusable Dagger-to-Metro migration skill

## Authorization and scope

Explicitly requested on 2026-12-03 after accepted, committed and pushed Phase 7. Started from clean branch experiment/metro, HEAD **ec0204ea948b288d27def2a49c327fe31196b681**.

The user requested a generic skill under .metro/skills, with no project-specific content. Applied the skill-creator authoring workflow at this final stage. No application/build implementation, dependency declaration, test or baseline changed. No global installation, commit or push.

## Deliverable

[dagger-to-metro-migration/SKILL.md](../skills/dagger-to-metro-migration/SKILL.md) is the entry point.

- Two progressive references: discovery/phasing and native migration decisions.
- Four adaptable templates: living plan, phase report, final report and temporary solution register.
- No fixed version, project paths, module identities/counts, phase count, SDK exception or inherited user-specific verification exclusions.
- Official Metro sources are linked with instructions to verify the selected release's tagged APIs and compile real integration slices.
- Covers temporary Dagger interop, coherent root/upstream cutover, native bindings/scopes, deferred/map/assisted creation, Android lifecycle/worker contracts, processing cleanup and resolved dependency audits.

No executable migration scripts: semantic graph and ownership decisions require repository evidence. No separate packaging README or project-specific support files are needed.

## Validation

| Check | Result and scope |
|---|---|
| Initial structural validator | Failed to start on both available Python interpreters: missing PyYAML; not a skill-content failure or a pass |
| Dependency recovery | Installed PyYAML 6.0.4 into /private/tmp/metro-skill-validation-pyyaml using pip; no project dependency/global Python installation changed |
| Structural validator rerun | PASS, exit 0: “Skill is valid!” |
| Written-buffer verification | All seven skill files reread through IDE and matched authored content |
| Relative links | PASS: every local Markdown link resolves within the seven-file bundle |
| Generic-content scan | PASS: no project name/custom identifiers, absolute user path, pinned migration version, branch or .metro destination embedded |
| Local scenario walkthrough | Reviewed five scenarios below; no independent agent execution or trial migration claim |
| Git/worktree scope | git diff --check passed (exit 0); diff/status contain only .metro documentation and new skill/report files; authored skill text has no trailing whitespace |
| Application checks | Not rerun: documentation-only phase; carried evidence below |

Validator invocation:

```text
PYTHONPATH=/private/tmp/metro-skill-validation-pyyaml python3 /Users/dru/.codex/skills/.system/skill-creator/scripts/quick_validate.py /Users/dru/gitbase/nowinandroid/.metro/skills/dagger-to-metro-migration
```

The temporary Python dependency is validation tooling, not part of the skill or a DI workaround. Another environment running the authoring validator needs its own PyYAML availability.

### Scenario walkthrough

| Scenario                                                                | Guidance reviewed                                                                                                                      |
|-------------------------------------------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------|
| Plan-only request                                                       | Discover and plan; no implementation writes; derive phase count and respect authorization                                              |
| Native root consuming upstream legacy modules                           | Use explicit interop/composition and required metadata processing; avoid duplicate scoped graphs or premature processor deletion       |
| Deferred ViewModel maps and same-type assisted parameters               | Convert key producers/consumers coherently; preserve deferred creators, owner/extras and assisted identity/name matching               |
| SDK transitive Dagger, Gradle service injection and unrelated processor | Trace and classify dependencies; honor removal scope; do not replace SDKs, exclude required artifacts or remove all processing blindly |
| Historical failure or missing manual result                             | Preserve failure/pending/excluded status and evidence freshness; do not invent a pass                                                  |

These are author walkthroughs against written instructions. They do not establish that another agent will successfully execute a migration or that every Metro release/API combination compiles.

## Runnable-app gate and evidence reconciliation

Both app targets remain subject to the every-phase runnable gate. Phase 8 changes only .metro documentation/skill files; application/build inputs are unchanged from the accepted committed Phase 7 state.

Carried [Phase 7 evidence](Phase7_migration.report.md): app demo/prod and Catalog build outcomes with their recorded freshness; fresh API 37 both-app startup/core smoke, Activity recreation (1), delegated sync (1) and in-memory Room (12). These are not new Phase 8 executions. The six Phase 7 user manual passes remain specific to Phase 7; no Phase 8 application manual pass is inferred.

Carried [Phase 6 audit](../discovered_artifacts/phase6-classpath-audit.md): 628 classpaths within recorded resolution limits, project Dagger compiler/interop removal, retained SDK dependency boundary and unrelated processors. Temporary T01–T09 stay closed; E01/E02 remain permanent boundaries. No new temporary DI workaround, graph bridge or dependency is introduced.

The three historical ForYou screenshot failures remain failures. Prod Android-test futures resolution limits, ignored/input limitations and unresolved audit branches retain their previous status. Live messaging, forced backend retry, full process-death and performance checks remain excluded and unverified. No performance claim is made.

## Progress and outcome

Updated the living plan/checklist, report/discovery indexes, assignments, findings, dependency audit, verification strategy and temporary register with a scoped Phase 8 status. Added the final-report skill addendum without changing earlier verification dates/results.

**Phase 8 complete within its documentation/skill scope.** Structural/content validation passed; portability is supported by self-contained references/templates and generic review, not a trial migration. Application evidence is explicitly carried from unchanged inputs.
