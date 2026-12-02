# Phase {{ID}} — {{purpose}}

## Authorization and change

{{Request, starting revision/worktree, scope, files/sites, rationale and updated phase assignments.}}

## Verification evidence

| Check/command and scope | Result | Freshness/environment | Evidence |
|---|---|---|---|
| {{actual check}} | {{pass/fail/pending/blocked/skipped/excluded}} | {{executed/cached/up-to-date/carried}} | {{link}} |

Record failure/correction sequences and unresolved issues. Identify baseline failures by actual test identity; do not label a new failure historical without comparison.

## Runnable applications

| Target/variant | Build/install/launch | Interaction and changed DI path | Result/evidence |
|---|---|---|---|
| {{application}} | {{actual operations}} | {{observed behavior}} | {{result}} |

Compilation alone is insufficient. For carried evidence, identify the source report/revision and why application/build inputs are unchanged. An unavailable runtime gate remains pending.

## Manual acceptance

| Agreed journey | User result | Observation/source |
|---|---|---|
| {{journey}} | {{explicit result or pending}} | {{evidence}} |

Totals: {{passed}}, {{failed}}, {{pending}}, {{skipped}}. Exclusions: {{scope}}. Excluded checks are unverified and outside pass totals; previous-phase acceptance is not inherited.

## Dependency and temporary reconciliation

{{Source and resolved-classpath deltas, retained boundaries, resolution failures and register entries introduced/continued/closed with evidence.}}

## Outcome and next checkpoint

{{Completed or remaining gates, updated records, risks and authorization boundary. Do not claim completion while a required gate remains unresolved.}}
