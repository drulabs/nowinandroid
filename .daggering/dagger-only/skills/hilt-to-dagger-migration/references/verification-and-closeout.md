# Verification and closeout

Read before selecting baseline checks, validating a batch or reporting completion. Use the phase/final templates for evidence. Build a verification matrix around actual graph changes and available infrastructure, not around a fixed emulator, Gradle variant name or assumed feature set.

## Baseline and evidence rules

Record the exact command, checkout, variant/source set, device/API where relevant, result, artifact/log location and whether tasks actually executed, were up-to-date, or were restored from cache.

When comparing a failure to baseline, distinguish matching test names from demonstrated identical causes. A previously failing screenshot name alone does not prove the pixel difference is unchanged. Preserve assertions, expected images, ignored tests and dependency versions unless modifying them is independently justified.

Source test counts are not runtime case counts. An up-to-date test task is a successful validation invocation but not fresh test-body execution. Test APK assembly is not a device test. Dependency resolution is not behavioral testing. A fake test graph does not prove the production root initializes correctly.

Keep existing user data. Exercise the update path over the existing installation; use a separate device/profile for fresh startup. Do not uninstall, clear storage or change app IDs just to make startup pass. Use repository policy for screenshot recording and dependency baseline/lock updates.

## Select meaningful automated checks

| Changed responsibility | Evidence to obtain |
| --- | --- |
| Binding/qualifier/module assembly | Compile affected components and reachable consumers, including distinct flavor compositions. |
| App root/default bindings | Build relevant apps; check actual startup with the production graph, not just injected test Activities. |
| Activity/retained/Fragment scopes | Identity/sharing and lifetime checks appropriate to changed owners; recreation/navigation integration. |
| ViewModel factory | Same owner/key returns stored instance; distinct owners/keys remain separate; arguments/assisted values correct; saved-state restoration supported. |
| Test bootstrap/replacements | Test graph installed before launch; shared fake identity and intended graph-local storage; separate graphs/tests isolated. |
| Worker construction | Registered class uses fresh assisted construction; unknown class delegates; persisted wrapper/inputs preserved; actual scheduling path tested where available. |
| Application/service/provider ordering | Earliest access succeeds and initializer configuration does not recursively create graphs or initialize twice. |
| Gradle/compiler/conventions | Relevant production/test source sets compile; flavor/test processors and component exposed types resolve. |
| UI hosts/screenshot helpers | Existing UI/screenshot comparisons and affected instrumentation paths; no new visual baseline merely to pass. |
| Final cleanup | Repeat source/configuration and resolved dependency audit, compile app variants, targeted DI/lifecycle tests and repository formatting/guards. |

Run the target's actual Gradle/build tasks, discovered from its configuration. A conceptual command shape is:

```text
./gradlew :application:assembleVariant :feature:testVariantUnitTest
./gradlew :application:dependencyInsight --configuration variantRuntimeClasspath --dependency hilt
```

These are command shapes, not assumed task/module names. Substitute observed module/configuration names, use the existing wrapper and run commands according to the execution environment. Include convention/included builds where they can inject dependencies.

Prefer the smallest meaningful regression set plus transitive consumers. Broaden when changes, new failures or incomplete coverage justify it. Avoid rerunning an expensive full suite after documentation-only closeout. Preserve prior test evidence as prior evidence.

## Source/configuration audit

Search each module and source set, build logic, catalog/settings, root scripts, manifests, test runners/applications, CI, resources, shrinker/configuration files and checked-in dependency reports. Include indirect convention/plugin references and helper module names.

Classify every match:

- Active production/test Hilt API or graph requirement.
- Active build/plugin/compiler/dependency requirement.
- Unused declaration proposed for authorized cleanup.
- Historical report/documentation.
- Unrelated application content or test fixture.
- Generated/stale local output.
- Inaccessible/excluded/unsupported surface.

Require zero unexplained active matches within the stated scope, not zero literal occurrences of the word Hilt. Preserve content/history and do not delete stale generated trees indiscriminately. Record counts at a named snapshot: writing reports itself changes documentation match counts.

## Resolved dependency audit

Check representative reachable production runtime/compile, test runtime and processor/plugin configurations, including distinct flavors and shared conventions. Inspect included build/plugin classpaths separately where normal app dependency reports cannot show them.

A dependencyInsight query filtered by hilt is useful but only covers the named configuration. Preserve the full logs, especially when indexed or incremental output is truncated. A nonzero/failed reporting command is not evidence of absence; use a supported explicit configuration or report the gap.

Record each checked configuration and whether Hilt appears directly or transitively, its origin, and the safe removal. Inspect a shared version key before deleting it. Compare expected dependency changes using repository guards/locks. Retain ordinary Dagger runtime/compiler, injection APIs and unrelated KSP/KAPT consumers.

If cleanup is approved, repeat the relevant queries after the actual edit. Do not claim a resolved graph result for configurations that were never queried. An unused catalog declaration can be removed even though it never appeared on a classpath; explain that distinction.

## Manual acceptance

Supply actual routes in the target app, not generic instructions to “test everything.” Pick journeys that reach the changed injection paths and explain expected behavior. Adapt these categories to existing features:

| Category | Journey to specify | Expected preservation |
| --- | --- | --- |
| Existing-data startup | Relaunch over existing data and inspect saved content/preferences. | Data, images/loading and startup triggers intact. |
| Feature ownership | Navigate between list/detail items or equivalent screens, return and reopen distinct IDs. | Correct instance/arguments, no duplicates or wrong-item state. |
| Mutations/persistence | Change an available setting or saved item, restart and verify; undo if supported. | Same persistence, sharing and user-visible result. |
| State/lifecycle | Rotate/resize with a meaningful query/detail open; background/return and follow an existing valid deep link. | Correct destination, owner, inputs and Back behavior. |
| Background/offline | Exercise normal scheduling; disconnect/reconnect and inspect cached/offline/recovery behavior. | Same work policy and user-visible recovery. |
| Fresh startup | Use a separate profile/device to exercise first-run setup. | New graph and initial data flow function without erasing existing data. |
| Additional consumers | Launch other apps/catalogs/services sharing the affected modules if present. | Same integration/behavior. |
| Delivery/retry | Exercise only available, authorized backend/message scenarios. | Record actual delivery/retry separately from a successful local navigation check. |

Ask for each result and relevant observations. If a user explicitly skips a path, record the scope exclusion and do not repeatedly ask or mark it tested. A sync pass does not establish forced backend retry; ordinary recreation does not establish device-wide process death; a successful build is not a performance benchmark.

If the user's acceptance contract requires manual feedback, leave that gate pending until feedback arrives. If some agreed validation cannot run, distinguish a user-accepted limitation from an unanswered required check. Do not silently choose acceptance on the user's behalf.

## Review earlier reports

For every concern/retention entry, inspect the current code and choose a state:

- Resolved with current evidence and affected test result.
- Still required by a named consumer, with cleanup condition.
- Accepted policy/scope limitation with actual user input.
- Baseline/test-infrastructure follow-up with evidence.
- Blocked by a concrete unresolved choice; request direction.
- Not yet verified.

Retain historical context without presenting an old adapter or pending approval as today's active state. Update authoritative summaries and provide links to detailed evidence in the target's generated records.

## Final report and completion

Keep the overall report separate from the final phase report. It should summarize initial/final graphs, module coverage, decisions, compatibility bridges and their closure, dependency changes, automated/manual results, unresolved concerns and accepted limits.

Mark complete only when active Hilt integration has been replaced, authorized dependency cleanup is verified, graph ownership/persistence invariants have evidence and the agreed validation gates are met. If a requested capability remains blocked or a required check is unanswered, report partial completion accurately.

Historical content, unmeasured coverage, baseline failures and accepted limits can remain without pretending they were fixed or tested. State final status within the verified scope. A successful DI migration does not authorize starting the next framework migration, committing or publishing changes.
