# Dependency audit — Phase 6

## Phase 8 — reusable skill complete

Explicitly authorized 2026-12-03 after accepted/committed Phase 7, starting from clean HEAD ec0204ea948b288d27def2a49c327fe31196b681. Created the generic [Dagger-to-Metro migration skill](../skills/dagger-to-metro-migration/SKILL.md), two references and four reporting templates. Structural validation, relative links, generic-content scan and local scenario review passed; no independent trial migration is claimed. See [Phase 8 report](../reports/Phase8_migration.report.md) and [final addendum](../reports/Final_migration.report.md). Only documentation/skill files changed: Phase 7 runnable evidence and Phase 6 removal audit/temporary closure are carried, not rerun. No new temporary DI entry or application manual pass. Prior failures, exclusions and unresolved audit branches remain unchanged. Earlier phase sections below are historical.

## Phase 7 — complete within the agreed scope

Authorized 2026-12-03 after accepted/committed/pushed Phase 6, clean starting HEAD ad47764a15f2ab5887ebed89f6c8197719dd3093. Final local matrix completed with the same three historical ForYou screenshot failures; other selected suites/builds/app screenshot verification/guards/formatting passed or were up-to-date as recorded. Fresh Activity recreation (1), delegated sync (1), in-memory Room (12) tests and both-app startup/core smoke passed on API 37. The user explicitly reported all six Phase 7 journeys PASS: 6 passed, 0 failed, 0 pending, 0 skipped. Results are specific to Phase 7; Phase 6 acceptance is not inherited. Phase 7 and the code migration are complete within the agreed scope. Phase 6 removal/628-classpath audit and temporary closure are carried from unchanged application/build inputs, not new Phase 7 executions. Phase 8 is deferred. See [Phase 7 report](../reports/Phase7_migration.report.md) and [final migration report](../reports/Final_migration.report.md). Earlier phase entries below are historical.

## Phase 6 fresh audit

[Full scope and results](phase6-classpath-audit.md): 624 classpaths across all 34 main modules plus four convention classpaths, 628 total. No Dagger compiler, Hilt or Metro interop coordinate in inspected metadata. Eight Room KSP classpaths retain compiler 2.8.3; convention compile/runtime/test classpaths have no matching DI artifact. App runtime configurations retain Dagger 2.43.2 through SDK dependencies; shell-181 fresh dependencyInsight confirms firebase-perf:21.0.3 → dagger:2.43.2. No version/exclusion/forced constraint changes. The only unresolved metadata is the known app prodDebugAndroidTestRuntimeClasspath futures constraint conflict; do not claim absence within unresolved branches. This is metadata inspection, not APK bytecode analysis. Normal demo/prod/Catalog builds, app/navigation tests, both guards/formatting, selected real-device recreation/delegated sync and fresh both-app runnable smoke passed. Common test task was up-to-date. Guard baselines unchanged. All temporary DI entries are closed; The user explicitly reported all six Phase 6 manual journeys PASS: 6 passed, 0 failed, 0 pending, 0 skipped. Phase 6 is complete within the agreed scope. Results are specific to Phase 6; Phase 5 acceptance is not inherited. Earlier phase entries below are historical.

## Phase 5 — complete within the agreed scope

App/sync interop blocks and active Dagger convention applications, including feature convention inheritance, are removed with native source conversion. Reviewed app prodReleaseRuntimeClasspath guard delta: remove interop-dagger/interop-jakarta/interop-javax 1.6.0 and jakarta.inject-api 2.0.1; stdlib/common 2.4.20 → 2.3.0; Dagger runtime 2.60.1 → 2.43.2. Native Metro runtime/runtime-jvm 1.6.0 and javax.inject:1 remain. shell-142 dependencyInsight confirms the retained Dagger path is firebase-perf:21.0.3 → dagger:2.43.2, matching E01. Firebase versions/exclusions/constraints are unchanged. Catalog guard has no delta. Unused Dagger convention/registration/catalog aliases remain Phase 6; no claim of completed comprehensive processor/included-build audit.

Authorized from clean committed HEAD bc878f55d61fdedccd2f0b9bf496d972ea3b5660. Native feature/framework/worker conversion and coordinated KClass creator-map changes are implemented. App demo/prod and Catalog builds, selected tests, both guards and formatting passed; real-device recreation/delegated sync and both-app runnable smoke passed. Three historical ForYou screenshot failures remain failures. The user explicitly reported all six Phase 5 manual journeys PASS: 0 failed, 0 pending, 0 skipped. Phase 5 is complete within the agreed scope; excluded checks and historical screenshot failures remain unverified/failed respectively. Phase 6 deletion/audit and reusable skill creation are not started. See [Phase 5 report](../reports/Phase5_migration.report.md). Earlier phase descriptions below are historical.


## Scope agreed with user

Firebase Performance 21.0.3 and its required dependencies stay unchanged. Project-owned Dagger DI/runtime API use, processors and Metro Dagger interop must disappear; third-party Dagger runtime may remain. Do not exclude it or seek alternative Firebase SDKs. Recheck retained paths after removal because Gradle may choose a different transitive Dagger version when the project's 2.59 declaration is removed.

## Direct and inherited consumers

| Declaration | Consumers | Retirement |
|---|---|---|
| dagger 2.59 version + runtime/compiler aliases | Dagger convention plus explicit compiler declarations | Phase 6 once no project graph/factory needs Dagger |
| nowinandroid.dagger convention | app; analytics, common, data, data-test, database, datastore, datastore-test, domain, network, notifications, testing; sync/work, sync-test | Replace per module; delete implementation/registration/alias last |
| AndroidFeatureImplConventionPlugin → Dagger | bookmarks/foryou/interests/search/settings/topic impl | Apply Metro consistently before native feature conversion |
| kspTest compiler | app and common | Root/test cutover and last generated consumer |
| kspAndroidTest compiler | app and sync/work | Test root cutover and last generated consumer |
| javax-inject direct alias | core/domain | Native app injection conversion; Gradle service imports stay separate |
| KSP plugin/classpath | Dagger convention AND AndroidRoomConventionPlugin | Keep Room processor, root KSP declaration and required build-logic classpath |
| Firebase Performance | app Firebase convention applies to all app variants; firebase-perf resolved 21.0.3 | Keep SDK and required transitives permanently |

Fourteen direct module convention applications plus six inherited feature applications = 20 DI modules. Gradle convention module registers the plugin but is not an application-DI consumer.

## Resolved configuration evidence

Commands use `./gradlew <module>:dependencies --configuration <name> --console=plain`; distinct modules were sometimes bundled in one invocation. Every listed report task exited 0, but that does not imply every dependency resolved.

| Module | Configuration | Tool log / outcome |
|---|---|---|
| :app | demoDebugRuntimeClasspath | [shell-25](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-25.log); report completed |
| :app | prodDebugRuntimeClasspath | [shell-31](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-31.log); report completed |
| :app | demoDebugUnitTestRuntimeClasspath | [shell-32](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-32.log); report completed |
| :sync:work | demoDebugAndroidTestRuntimeClasspath | [shell-32](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-32.log); report completed |
| :core:common | testRuntimeClasspath | [shell-32](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-32.log); report completed |
| :app-nia-catalog | releaseRuntimeClasspath | [shell-32](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-32.log); report completed |
| :app | demoDebugAndroidTestRuntimeClasspath | [shell-33](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-33.log); report completed |
| :sync:work | prodDebugAndroidTestRuntimeClasspath | [shell-33](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-33.log); report completed |
| :core:common | kspTestKotlinProcessorClasspath | [shell-33](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-33.log); report completed |
| :core:database | kspDemoDebugKotlinProcessorClasspath | [shell-33](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-33.log); report completed |
| :app | prodDebugUnitTestRuntimeClasspath | [shell-34](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-34.log); report completed |
| :sync:work | kspDemoDebugAndroidTestKotlinProcessorClasspath | [shell-34](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-34.log); report completed |
| :app | prodDebugAndroidTestRuntimeClasspath | [shell-35](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-35.log); contains unresolved futures constraints; NOT a fully resolved classpath |
| :app | prodReleaseRuntimeClasspath | [shell-36](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-36.log); report completed |
| :app | kspDemoDebugKotlinProcessorClasspath | [shell-37](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-37.log); report completed |
| :app | kspProdDebugKotlinProcessorClasspath | [shell-38](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-38.log); report completed |
| :app | kspDemoDebugUnitTestKotlinProcessorClasspath | [shell-39](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-39.log); exit 0; full log could not be read through IDE, task result retained |
| :app | kspDemoDebugAndroidTestKotlinProcessorClasspath | [shell-40](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-40.log); report completed |
| :convention (build-logic) | compileClasspath | [shell-41](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-41.log); report completed |

Across fully read app/common/sync/Room report logs, Dagger 2.59 is present as expected. The four app processor configurations and common/sync test processors identify the removable compiler boundary; Room's processor configuration contains both Room and Dagger today. No Hilt or Metro interop coordinate was found in the fully read report outputs. This is representative configuration coverage, not every release/flavor/processor configuration in every module.

Firebase path independently confirmed with dependencyInsight: `firebase-perf:21.0.3 → dagger:2.43.2 → selected 2.59`. [Evidence](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-26.log). Preserve this external dependency; no override/exclusion added.

## Baseline exceptions and audit limitations

- app prodDebugAndroidTestRuntimeClasspath reports FAILED for androidx.concurrent futures/futures-ktx. dependencyInsight confirms conflicting strict version constraints before any implementation change. [Report](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-35.log), [insight](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-42.log). Do not claim a fully resolved prod device-test classpath.
- resolvableConfigurations failed with ConcurrentModificationException. [Log](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-30.log). Explicit reports above succeeded as reporting tasks.
- shell-39 task exited 0 but its saved log was unavailable to IDE read; do not infer a full-log audit for it.
- Generated/build output is AI-excluded; report logs and tracked guard baselines were used. No artifact-bytecode or complete transitive all-configuration audit is claimed.
- Included build compile classpath report completed; preserve its independent plugin dependencies and Gradle javax injection.

## Final deletion proof

Remove direct app DI declarations/aliases/compiler options/conventions/generated references. Re-run source and relevant dependencyInsight/processor reports. Remaining Dagger runtime must trace to required SDKs; no project DI or Metro interop consumer may hide behind that exception. Update dependency guards only after reviewing actual resolved changes. Do not require an empty Dagger dependency search or delete KSP globally.

## Phase 2 update

Phase 2: common runtime resolves Metro runtime/runtime-jvm, interop-dagger, interop-javax and interop-jakarta 1.6.0; interop selects Dagger runtime 2.60.1 and Kotlin stdlib/common 2.4.20. Declared compilers remain Dagger 2.59/Kotlin 2.3.0; no toolchain changes or forced overrides. App guard reviewed/updated; Catalog actual guard unchanged. T08 tracks re-audit at interop removal. Both guards passed. Firebase 21.0.3 unchanged.

See [Phase 2 report](../reports/Phase2_migration.report.md) for commands, evidence and remaining acceptance.

## Phase 3 update

Metro/interop added to app, sync:work, core:database, core:datastore, core:network, core:analytics, core:datastore-test and core:testing; main Dagger convention still processes legacy factories. Explicit test compiler declarations removed from common/app/sync were redundant: shell-104 confirms Dagger compiler 2.59 still inherited in kspTestKotlinProcessorClasspath, kspDemoDebugUnitTestKotlinProcessorClasspath and kspDemoDebugAndroidTestKotlinProcessorClasspath respectively. All reports fully read with no FAILED dependencies; T02 stays active. Room processing remains.

Catalog release guard now gains Metro runtime/runtime-jvm and interop-dagger/javax/jakarta 1.6.0 through analytics; runtime Dagger 2.59 → 2.60.1 and stdlib/common 2.3.0 → 2.4.20. App guard unchanged from Phase 2. Both guards passed (shell-91). No source/compiler/toolchain/Firebase version changes or forced overrides. E01 and T08 remain in effect.

See [Phase 3 report](../reports/Phase3_migration.report.md).

## Phase 4 update

Removed Dagger convention and includeDagger from 12 shared modules (common, analytics, data/data-test, database, datastore/datastore-test, domain, network, notifications, testing, sync-test); domain direct javax.inject declaration removed. Native Metro processing replaces their generated factory requirement. Room convention/KSP preserved.

Full shell-129 reports: common runtimeClasspath and network demoDebugRuntimeClasspath have no Dagger/interop; database kspDemoDebugKotlinProcessorClasspath has Room compiler 2.8.3 and no Dagger compiler; Catalog release dagger insight reports no matching dependency. App prodDebug interop-dagger still enters directly and through sync:work. No FAILED entries. This is representative coverage, not final all-configuration deletion proof.

Catalog guard reviewed/updated: remove Dagger, interop-dagger/javax/jakarta and javax/jakarta injection APIs; stdlib/common returns to 2.3.0. Native runtime/runtime-jvm 1.6.0 stays. App guard and its temporary runtime selections unchanged. Both guards passed in shell-118. No Firebase/version declaration/exclusion/forced pin change. Retire app/sync/feature processors and compatibility according to Phases 5/6.

See [Phase 4 report](../reports/Phase4_migration.report.md) for exact commands, logs, cache state and scope.
