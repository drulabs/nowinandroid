# Phase N migration report

## Status and scope

Record phase name, complete/partial/blocked status, date, branch/HEAD, user authorization, starting edits and planned versus actual module/site scope. Distinguish implementation completion from verification and manual acceptance.

## Changes and architecture

List created/modified/deleted files with links and purpose. Describe graph ownership, binding selection, Android initialization, provider/map/assisted semantics and lifecycle effects as relevant. Identify cross-phase integration work.

## Compatibility and temporary solutions

Record pinned toolchain/Metro version, compiler ownership by compilation and interop mechanism. List introduced/carried/removed register IDs with exact blockers and removal evidence. No unlogged workaround.

## Verification

| Command/check | Variant/device | Result/counts | Cache/freshness | Log/evidence |
|---|---|---|---|---|

Record baseline comparisons, warnings, skipped checks, unavailable resources and unresolved failures. Source inspection is not runtime evidence.

## Runnable-app gate — required for every phase

| Application | Variant | Build/install/launch evidence | Device/API | Core smoke and changed DI path | Gate status |
|---|---|---|---|---|---|
| :app | Record demo/prod coverage | Record actual results | Record device | Record journeys | Pass/pending/fail |
| :app-nia-catalog | Record variant | Record actual results | Record device | Record journeys | Pass/pending/fail |

Both applications must remain runnable. A broken app blocks phase completion and cannot be deferred. Compilation alone is insufficient. For unchanged discovery/review/documentation phases, identify any carried runtime evidence and why it remains applicable. If verification is unavailable, mark pending and record the user's direction; do not infer success.

## Manual acceptance

| Journey and expected result | User result | Observations / exclusions |
|---|---|---|

Do not infer a pass from silence.

## Decisions, risks and next-phase handoff

Record user decisions verbatim where material, open questions, retained limitations, exact dependencies and cleanup ownership. Update plan/inventory/register. End with the next proposed phase and its prerequisites; do not automatically execute it.
