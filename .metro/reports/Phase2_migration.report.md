# Phase 2 migration report — complete

## Status and scope

User authorized Phase 2 after committing Phase 1. Branch experiment/metro; starting HEAD 57f59137ce8f60df2b002d57a85b72b93b889d39; clean initial tree. Implementation, automated validation and both-app runtime smoke are finished. **User manual acceptance PASSED: 6/6 journeys; Phase 2 complete.** Phase 3 has not started. No commit/push or reusable skill creation.

Firebase Performance 21.0.3 and its required dependencies stay unchanged. No live messaging, backend retry, full process-death or performance checks were run or requested.

## Changes and architecture

| Files | Purpose |
|---|---|
| [Catalog](../../gradle/libs.versions.toml), [root](../../build.gradle.kts) | Metro 1.6.0 plugin alias and nowinandroid.metro alias; root apply-false plugin classpath |
| [Convention registration](../../build-logic/convention/build.gradle.kts), [MetroConventionPlugin](../../build-logic/convention/src/main/kotlin/MetroConventionPlugin.kt) | Plugin-ID-only convention; no direct Java-21 Metro dependency on Java-17 convention compileClasspath |
| [common build](../../core/common/build.gradle.kts) | Apply Metro alongside existing Dagger/KSP; enable includeDagger only in common |
| [LegacyDispatchersModule](../../core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/network/di/LegacyDispatchersModule.kt) | Existing IO/Default values with retained Dagger providers and javax qualifier |
| [MetroDispatchersGraph](../../core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/network/di/MetroDispatchersGraph.kt) | Unscoped Metro graph consumes the legacy declarations |
| [DispatchersModule](../../core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/network/di/DispatchersModule.kt) | Public Dagger-facing adapter forwards qualified outputs from the Metro graph |
| [CommonGraphTest](../../core/common/src/test/kotlin/com/google/samples/apps/nowinandroid/core/common/network/di/CommonGraphTest.kt) | Metro qualifier resolution and production graph scope isolation across the boundary; original tests retained |
| [App guard](../../app/dependencies/prodReleaseRuntimeClasspath.txt) | Reviewed resolved Metro additions/runtime-version changes |

No implementation files were deleted. Catalog guard was temporarily changed on an incorrect expectation of inherited pilot dependencies; its actual guard report showed no Metro path, so it was restored exactly. Final Catalog baseline is unchanged.

The real production route is existing Dagger roots → DispatchersModule → MetroDispatchersGraph → legacy Dagger-annotated providers → Dispatchers.IO/Default. The pilot contains static dispatcher values only, no repositories/storage/workers/application CoroutineScope. It creates no second owner for app singleton services.

Compiler ownership: Metro generates only the new dispatcher graph, in common main/test Kotlin compilations. Existing Dagger processors still generate every current Component/Subcomponent and injected/assisted factory. No competing root implementation. Android apps consume the compiled JVM pilot; native Metro Android root generation is Phase 3, not yet verified here.

## Temporary solutions and runtime dependencies

T01/T02/T03/T04/T06 active; T05 Class/KClass flag not enabled. Exact cleanup sites and owners are in the [register](../discovered_artifacts/temporary-solution-register.md). Remove pilot adapter/legacy module/standalone graph in Phase 3/4 once native assembly replaces them; remove all Metro Dagger interop by Phase 6.

Metro interop 1.6.0 selects these runtime coordinates:
- Metro runtime/runtime-jvm, interop-dagger, interop-javax and interop-jakarta 1.6.0.
- Dagger runtime 2.60.1 instead of declared 2.59.
- Kotlin stdlib/common 2.4.20 instead of declared 2.3.0.

[Resolved common runtime report](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-51.log). Declared Kotlin compiler remains 2.3.0; Dagger compiler remains 2.59; AGP/KSP/Java targets unchanged. No forced runtime pin or exclusion. T08 tracks these interop-driven selections and re-audit when interop is removed. Firebase SDK is unchanged; runtime Dagger version selection is Gradle conflict resolution, not an SDK replacement.

## Failures, corrections and validation

| Command / evidence                                                                                                                                                                                                                                  | Outcome                              | Cache / practical meaning                                                                                                     |
|-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|--------------------------------------|-------------------------------------------------------------------------------------------------------------------------------|
| :core:common:compileKotlin [shell-47](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-47.log)                                        | Failed variant selection             | Attempted compileOnly Metro plugin targets Java 21; convention targets 17                                                     |
| Same compile after removing unnecessary compileOnly [shell-48](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-48.log)               | Passed, 41s; 6 tasks                 | 3 executed/3 up-to-date; root plugin supplies runtime classpath                                                               |
| :core:common:test [shell-49](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-49.log)                                                 | Passed, 6s; 12 tasks                 | 8 executed/4 up-to-date; Metro pilot and Dagger test graphs compiled and tests executed                                       |
| App flavors/Catalog/app tests/common formatting/plugin validation [shell-50](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-50.log) | Failed in external dex merge, 3m 38s | D8 Java heap OOM; 1,081 tasks: 775 executed/297 cached/9 up-to-date. Compilation/test/check tasks ran before packaging failed |
| Same matrix with --max-workers=1 --no-parallel [shell-52](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-52.log)                    | Passed, 16s; 1,083 tasks             | 9 executed/1,074 up-to-date; cached configuration reused; app test task up-to-date after prior execution                      |
| Initial guards [shell-53](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-53.log)                                                    | Expected app baseline mismatch       | Reviewed five Metro additions and three runtime version replacements                                                          |
| Guards after initial edits [shell-55](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-55.log)                                        | Catalog mismatch                     | Incorrect anticipated Catalog delta restored; no final Catalog guard change                                                   |
| Both guards + root spotlessCheck [shell-64](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-64.log)                                  | Passed, 4s; 192 tasks                | 188 executed/4 up-to-date                                                                                                     |

Full successful build matrix:

```sh
./gradlew :app:assembleDemoDebug :app:assembleProdDebug :app-nia-catalog:assembleDebug :app:testDemoDebugUnitTest :core:common:spotlessCheck :build-logic:convention:validatePlugins --console=plain --max-workers=1 --no-parallel
```

Final hygiene matrix:

```sh
./gradlew :app:dependencyGuard :app-nia-catalog:dependencyGuard spotlessCheck --console=plain --max-workers=1 --no-parallel
```

No project memory settings changed. Reduced build concurrency is a command-only resource workaround, not a performance measurement. Existing disabled-androidTest warnings, Compose deprecations, annotation-target warnings and native-library stripping warning remain. No assertion-level counts inferred from excluded test XML. No screenshot baseline generated; screenshot verification was not rerun in this phase.

## Runnable-app gate

Device emulator-5554, API 37, existing installed data retained; no storage clear or schema change.

| Application            | Build/install/launch                                                                                                                                                                                                                           | Observed interaction                                                              | Result            |
|------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|-----------------------------------------------------------------------------------|-------------------|
| :app demoDebug         | Fresh built APK deployed through Android CLI, exit 0; [shell-56](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-56.log)        | Topics/onboarding loaded; tapped Saved and saw selected Saved/empty-state content | Passed core smoke |
| :app prodDebug         | Built successfully                                                                                                                                                                                                                             | Not deployed; live backend behavior unclaimed                                     | Build passed only |
| :app-nia-catalog debug | Built/deployed, exit 0; [shell-60](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-60.log); CLI reports unchanged APK reinstall | Catalog controls loaded; tapped first enabled chip and observed CHECKED state     | Passed core smoke |

CLI emitted “current task has been brought to the front”; interactive UI was observed after deployment. No full process-death claim. [App launch layout](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-57.log), [Saved layout](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-59.log), [Catalog layouts](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-61.log), [post-toggle](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-63.log). No screenshot generated. These agent observations establish startup/core interaction, not all six user journeys.

## Phase 2 — User manual validation results

| Journey               | Concrete check / expected result                                                                             | User result |
|-----------------------|--------------------------------------------------------------------------------------------------------------|-------------|
| Existing data         | Relaunch existing demo install; followed topics, saved items and Settings persist                            | PASS — user reported “No noticeable change” |
| Features/navigation   | For you → Interests → Topic → back; Search/result; Saved; Settings; no crash/wrong destination               | PASS — user reported “No noticeable change” |
| Lifecycle/deep link   | Activity recreation and supported Topic link preserve intended destination/arguments and UI state            | PASS — user reported “No noticeable change” |
| Sync/offline recovery | Normal sync and cached content work offline/after reconnection; no forced backend retry                      | PASS — user reported “No noticeable change” |
| Fresh startup         | Separate fresh test install/profile completes onboarding and loads feed; do not clear existing-data evidence | PASS — user reported “No noticeable change” |
| Catalog               | Launch, toggle chip, scroll sample components; state responds without crash                                  | PASS — user reported “No noticeable change” |

Summary: **6/6 passed, 0 failed, 0 pending, 0 skipped. Overall manual validation: PASSED.** Results supplied explicitly by the user on 2026-12-01.

Additional user observations: “No noticeable change. No lags, no janks, no crashes.” These are qualitative manual observations; no performance measurements or checks were performed.

Excluded throughout: live messaging, backend retry, full process-death and performance checks. Phase 2 is complete within the agreed scope. No next-phase authorization is requested by this report.

## Remaining concerns and Phase 3 handoff

- All existing roots remain Dagger by design; root cutover is Phase 3. T01–T04/T06 and runtime-selection T08 must not become permanent app-DI dependencies.
- Preserve existing common production/test graph isolation and dispatcher qualifiers when inlining native composition. Keep ApplicationScope as qualifier, not lifetime scope.
- Root plugin classpath approach supersedes Phase 1's unworkable compileOnly recommendation; do not raise convention target just to reference Metro plugin types.
- Native Metro Android graph/Activity extension and all test root generation remain Phase 3 work.
- Pre-existing prod Android-test futures constraint conflict, historical ForYou failures and ignored/navigation input limitations remain; no scope expansion or assertion weakening.
- Firebase 21.0.3 stays unchanged. No skill until final accepted migration.
- All six user manual results are PASS; Phase 2 is complete. Do not start Phase 3 automatically.
