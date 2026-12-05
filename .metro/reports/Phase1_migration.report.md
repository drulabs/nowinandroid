# Phase 1 migration report — complete

## Status and authorization

Discovery and representative baseline tasks are finished. **Phase 1 is complete within the agreed verification scope.** The user excluded live messaging, backend retry, full process-death and performance checks. Phase 2 has not started and the user explicitly instructed not to start it.

Branch experiment/metro; baseline HEAD d9af375c07ee2124c33c13a3f0a13f5b33ea8233; 2026-12-01. User committed the initial records and authorized Phase 1, then asked to finish it. Initial tree was clean. Continuation preserved the accepted in-progress documentation. Application/build/test implementation remained unchanged; no commit/push, dependency installation, Firebase alteration or skill creation.

## Resolved Firebase question

The initial pause was resolved explicitly by the user: Firebase Performance 21.0.3 stays unchanged and required dependencies stay. All references to complete removal now mean removal of project-owned Dagger DI, compiler/build integration and Metro Dagger interop. SDK-owned transitive Dagger runtime is permitted. No Firebase alternatives or unsafe exclusions will be investigated.

dependencyInsight confirmed firebase-perf:21.0.3 → dagger:2.43.2 → selected 2.59. This is now permanent boundary E01, not a blocker or temporary bridge. [Evidence](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-26.log).

## Deliverables and current graph

| Record | Completed outcome |
|---|---|
| [Inventory](../discovered_artifacts/dagger-usage-inventory.md) | 87 stable file IDs with exact annotation/runtime/generated-reference sites; full IDE reads |
| [Module assignments](../discovered_artifacts/module-phase-assignments.md) | All 34 main + convention modules individually assigned; dependency edges and cross-phase work |
| [Native replacements](../discovered_artifacts/metro-alternatives.md) | Graph/container/scope/qualifier/provider/assisted/map routes and concrete dispatcher pilot |
| [Metro guide](../discovered_artifacts/metro-guide.md) | Selected 1.6.0, official tagged evidence, unchanged toolchain and compile gate |
| [Dependency audit](../discovered_artifacts/dependency-audit.md) | 20 direct/inherited DI convention modules, test processors, representative reports and SDK boundary |
| [Temporary register](../discovered_artifacts/temporary-solution-register.md) | T01–T07 planned/conditional, exact cleanup owners; E01/E02 permanent classifications |
| [Verification strategy](../discovered_artifacts/verification-strategy.md) | Baseline task names/results, per-phase evidence, runnable gate and concrete manual routes |
| [Living plan](../PLAN.md) | Discovery findings, assignments, next-phase edits, scope correction and completed Phase 1 acceptance |

Five Component roots (AppComponent, TestAppComponent, TestSyncComponent, ProductionCommonComponent, TestCommonComponent) plus ActivityComponent subcomponent. One production application graph; child Activity graph takes the Activity. Shared test graph explicitly selects fake modules and exposes graph-local repositories. Preserve graph installation before Activity launch and cancellation last.

Seven ViewModel creator-map entries: MainActivity, Bookmarks, ForYou, Interests, Search, Settings, Topic. Five assisted factories: ForYou/Interests/Search/Topic/SyncWorker. Their constructor and factory assisted names match. Preserve saved-state CreationExtras and typed nav keys, Topic ID/key, deferred VM creation and owner reuse.

Four dagger.Lazy type sites: NiaApplication ImageLoader, MainActivity JankStats, NetworkModule Call.Factory, RetrofitNiaNetwork Call.Factory. Preserve deferred initialization instead of eagerly constructing networking/metrics.

ApplicationScope is a CoroutineScope qualifier, not a DI scope. Keep Singleton and ActivityScope lifetimes distinct. Gradle's RootPlugin/Badging javax injection is E02 and remains unchanged.

Read 38 Gradle scripts, catalog, key graph/owner/framework/test contracts, manifests and three CI workflows. Classify demo/prod providers and fake containers separately. Keep Room KSP, protobuf, serialization and navigation. Persisted DelegatingWorker/class route, RouterWorkerDelegateClassName, SyncWorkName, KEEP, connected constraints and expedited fallback are compatibility obligations.

Searches found no Reusable/LazyClassKey/BindsOptionalOf/custom assisted string identifiers, IntoSet/custom MapKey declaration, active Dagger XML use or explicit precursor compiler options in inspected build logic/properties. Source counts exclude generated/cache/binary/Git internals and historical documents.

## Selected Metro version and Phase 2 implementation gate

Metro **1.6.0** selected. Tagged compatibility lists Kotlin 2.3.0; tagged plugin target is JDK 21 and current daemon is 21.0.1. Project Gradle is 9.7.1 (embedded Kotlin 2.4.0, not the app compiler); AGP 9.3.2, KSP 2.3.4 unchanged.

Tagged plugin source confirms includeDagger flags and automatic runtime/interop dependency wiring for Kotlin compilations. Tagged guides establish native containers/graphs/extensions and factory/assisted conventions. Source evidence does not prove this exact AGP integration: Phase 2 must resolve and compile before extending migration. No toolchain upgrade or compatibility-check suppression assumed.

Some guessed standalone source/docs URLs were unavailable; actual InteropHandler is nested in MetroPluginExtension and was inspected. No successful terminal network-source-fetch evidence is claimed.

## Concrete next phase

1. Add pinned Metro plugin/library aliases, root plugin availability and convention-build compile classpath/registration.
2. Apply Metro to core:common only for initial pilot, retaining needed Dagger processing.
3. Extract existing IO/Default provider declarations as a legacy module; consume with a small Metro graph under includeDagger.
4. Keep public DispatchersModule as a temporary Dagger-facing forwarding adapter. Existing app roots continue consuming it. Never include the adapter back into its own graph.
5. Pilot contains static dispatchers only, no app singleton/service/CoroutineScope graph. Verify expected dispatchers and unchanged scope identity using existing common graph tests plus focused cross-boundary assertions.
6. Build/install/launch both apps and exercise changed dispatcher path. Log T01/T02/T03/T04/T06 before implementation and remove pilot adapter/standalone graph by Phase 3/4.
7. Report Phase 2 and stop at its boundary.

These are proposed authorized-next-phase edits, not executed changes. All six root declarations and their generated callers move coherently in Phase 3; shared native conversion is Phase 4; creator-map/factory conversion is Phase 5.

## Baseline verification

Initial command used nonexistent :core:common:testDemoDebugUnitTest and failed during task selection before application checks. [Log](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-7.log). Corrected after task discovery, [tasks log](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-8.log).

Successful command:

```sh
./gradlew :app:assembleDemoDebug :app:assembleProdDebug :app-nia-catalog:assembleDebug :core:common:test :core:navigation:testDemoDebugUnitTest :app:testDemoDebugUnitTest --console=plain
```

Exit 0, 23s, 1,100 actionable tasks: 25 executed, 91 cached, 984 up-to-date. [Log](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-9.log). App local test task executed; navigation test was up-to-date. No assertion-level counts claimed: IDE policy blocked build-output/test-result inventory. No attempt to bypass exclusions. Existing AGP warnings about disabled androidTest dependencies remain.

This initial invocation did not reproduce separate historical ForYou feature failures. Additional screenshot/test-APK/dependency checks from the continuation are recorded below; broader regression and instrumented test execution are not claimed.

## Runnable-app gate

Device: emulator-5554 / Pixel_10_Pro_XL / API 37. CLI emulator start reported already running after initial adb inventory was empty. No application storage cleared.

| App | Build | Install/launch | Observed smoke |
|---|---|---|---|
| :app demoDebug | Passed | android run --apks=app/build/outputs/apk/demo/debug/app-demo-debug.apk --device=emulator-5554; exit 0 | Notification prompt allowed; onboarding topics loaded; tapped Saved and observed selected Saved screen and empty-state content |
| :app prodDebug | Passed | Not deployed | Runtime/backend behavior unclaimed |
| :app-nia-catalog debug | Passed | android run --apks=app-nia-catalog/build/outputs/apk/debug/app-nia-catalog-debug.apk --device=emulator-5554; exit 0 | Catalog controls loaded; tapped first enabled chip and observed CHECKED state |

Evidence: [app deployment](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-14.log), [Catalog deployment](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-20.log), [Catalog layout](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-21.log). Layouts and ADB taps were inspected in tool results; no screenshot was generated. A preliminary CLI Gradle-reference attempt failed to resolve the supplied variant syntax (shell-13.log); explicit APK deployment succeeded. This was a tooling invocation failure, not an application crash.

These are agent-observed startup/core smoke results, not user manual acceptance or complete feature coverage.

## Additional baseline verification on continuation

```sh
./gradlew :app:assembleDemoDebugAndroidTest :sync:work:assembleDemoDebugAndroidTest :app:verifyRoborazziDemoDebug :app:dependencyGuard :app-nia-catalog:dependencyGuard --console=plain
```

Passed, exit 0, 4s: 673 actionable tasks, 4 executed/1 cached/668 up-to-date. [Log](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-28.log). Both guards executed; demo test APK and screenshot verification tasks were up-to-date. App local test restored from cache. No new screenshot baselines generated and no fresh visual comparison claimed. No device-test execution claimed.

The separate historical ForYou feature failures remain un-reproduced, not fixed or waived.

## Dependency baseline and known issues

Nineteen configuration reports were invoked across app demo/prod runtime/local/device tests, Catalog release, common local/test processor, Room processor, sync device/test processor, app processor compilations and included-build compileClasspath. All report tasks exited 0. See [matrix](../discovered_artifacts/dependency-audit.md) for exact names and logs.

Important exception: app prodDebugAndroidTestRuntimeClasspath has unresolved androidx.concurrent futures/futures-ktx entries. A follow-up dependencyInsight confirms conflicting strict version constraints before any migration code. [Report](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-35.log), [insight](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-42.log). Exit 0 from a dependency report is not full resolution success. No assertion/library/SDK change made to conceal it. Final prod device-test evidence remains constrained until this baseline issue is separately addressed or its limitation accepted.

Gradle resolvableConfigurations failed with ConcurrentModificationException; explicit reports substituted. [Log](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-30.log). One completed processor report's saved log (shell-39) was unavailable through IDE read; its exit status is known, full-log inspection is not claimed. Some output was truncated for chat; available logs were read through IDE APIs. Build-output/test XML inspection was blocked by AI exclusion policy and was not bypassed.

No Hilt or Metro interop coordinate was found in fully inspected representative dependency logs. This is not exhaustive every-configuration or artifact-bytecode coverage.

## Acceptance and retained limits

Both applications remain runnable, backed by the earlier same-HEAD smoke evidence and no application/build changes since. Prod app compiled but runtime/backend behavior was not tested. CLI input on API 37 succeeded; this does not establish Compose device-test input compatibility.

Historical ForYou failures, ignored navigation test and prior API 31 worker/navigation/Room results remain clearly historical. No coverage-percentage, live message delivery, forced backend retry, full process-death or performance claim.

Technical Phase 1 tasks and scope agreement are complete. The six standard journeys are existing data, features/navigation, lifecycle/deep link, sync/offline recovery, fresh startup and Catalog. The user explicitly directed: “NO live messaging, NO backend retry, NO full process-death, and NO performance checks.” These exclusions apply throughout the migration. This records acceptance scope, not future manual journey results or verification of excluded behavior.

Phase 1 status is reconciled in the report, plan, findings and indexes. No application/build changes or test reruns were needed for this documentation closeout; recorded baseline results and limitations remain unchanged. Do not start Phase 2: the user explicitly instructed to wait. The reusable AI skill remains the last phase.
