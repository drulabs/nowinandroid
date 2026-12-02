# Phase 4 migration report — complete

## Status and scope

User authorized the next phase after committing/pushing accepted Phase 3. Phase 4 started from clean experiment/metro HEAD 1bb9c73f05d7c4e7444a56f1bd398a597fddea82 on 2026-12-02. No commit/push or Phase 5 execution. Phase 3's committed results are the unchanged-starting-checkout baseline, not new Phase 4 executions.

Firebase Performance 21.0.3 and required SDK dependencies remain unchanged. Live messaging, forced backend retry, full process-death and performance checks remain excluded and unverified. Implementation, automated checks, selected device tests and both-app runnable smoke are verified. The user explicitly passed all six Phase 4 manual journeys; Phase 4 is complete within the agreed scope. Phase 3 passes were not inherited.

## Changes and ownership

| Area | Native result |
|---|---|
| core:common | Native Qualifier for NiaApplicationContext/Dispatcher/ApplicationScope; direct IO/Default providers; CoroutineScope remains SupervisorJob + qualified Default dispatcher |
| core:analytics | Native demo/prod containers, Inject helpers and scoped Firebase Analytics provider; explicit facade composition retained |
| core:database / datastore | Native provider containers/facades, Inject source/serializer and SingleIn(AppScope); Room KSP/proto generation, schemas, migrations and storage names unchanged |
| core:network | Native flavor/provider containers, Inject network sources, scoped Json/assets/HTTP/ImageLoader/Retrofit bindings; Kotlin Lazy.value retains call-factory deferral |
| core:notifications | Native flavor binding containers and Inject notifier implementations; existing scoped/unscoped behavior retained |
| core:data / domain | Native receiver-based Binds and Inject repositories/monitors/use cases; no repository behavior or API change |
| data-test / datastore-test / testing / sync-test | Native explicit fake containers/constructors, test DataStore and TestDispatcher scope; no production/fake aggregation |
| sync:work service dependencies | Native SyncModule demo/prod service bindings, subscribers and WorkManagerSyncManager; worker assisted area retained for Phase 5 |
| AppInfrastructureModule and roots | Native BindingContainer facade; AppComponent/TestAppComponent, common test roots and TestSyncComponent use AppScope to match native shared lifetimes |

Scopes use SingleIn(AppScope::class) and graph-owned caches. ApplicationScope remains the qualifier for CoroutineScope, not a scope token. Graph-local instance sharing/isolation tests retain their assertions. ActivityScope/JankStats ownership and the existing ViewModel factory/key/CreationExtras contracts remain unchanged.

[DispatchersModule](../../core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/network/di/DispatchersModule.kt) now supplies Dispatchers.IO/Default directly. D089 MetroDispatchersGraph.kt and D090 LegacyDispatchersModule.kt were deleted after source inspection; there are no remaining Kotlin references. T06 is removed, with no standalone compatibility graph. Files were removed through git because no IDE deletion API is exposed; index entries were restored to leave the deletions unstaged. No commit.

The shared modules now apply only Metro for DI: common, analytics, data, data-test, database, datastore, datastore-test, domain, network, notifications, testing and sync-test. Dagger convention and includeDagger were removed there; domain's direct javax.inject declaration was removed. Room processing remains in database. App/sync/feature Dagger processing and app/sync Metro interop remain for deferred sites.

## Temporary solutions and scope enforcement

- T01/T02 retired in the native shared modules; app/sync/feature foreign consumers still require cleanup in Phases 5/6. Do not claim full project compiler/runtime removal.
- T03: shared container composition is native; app feature map modules and SyncWorkerModule remain foreign.
- T04: shared qualifiers/scopes/injections are native. Shared network Lazy sites converted; app NiaApplication/MainActivity dagger.Lazy, ActivityScope and remaining app/feature/worker sites stay Phase 5.
- T05: existing app Class/KClass map compatibility flag stays active until coordinated producer/consumer conversion in Phase 5.
- T06: removed/native replacement; direct native dispatchers compile and common tests pass.
- T07 reserved, no new runtime adapter; T09 remains removed.
- T08: app interop-selected Dagger runtime 2.60.1 and stdlib/common 2.4.20 remain. Catalog no longer has Dagger/interop/injection API artifacts; its stdlib/common resolves back to 2.3.0. Native Metro runtime/runtime-jvm 1.6.0 remains.
- E01/E02 remain accepted: required Firebase transitives and Gradle service injection.

Automatic approval review rejected edits to NiaWorkerFactory and SyncWorkerModule because it classified them as worker assisted-factory work explicitly deferred to Phase 5. Neither edit executed. Both files remain unchanged, and their existing interop path is retained. This safe scope adjustment leaves no blocked Phase 4 implementation; no bypass or additional approval requested. SyncWorker's assisted annotations/factory also remain unchanged.

## Implementation corrections

- A first compile was started before deleting the obsolete pilot files; it correctly failed on their Dagger imports after common's Dagger classpath removal ([shell-112](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-112.log)). Deleted both obsolete files and reran successfully.
- A surgical Retrofit edit partly applied: a type also appeared in a comment and the variable used okhttp rather than okHttp casing. Read current content and applied exact replacements; no conflict-check bypass.
- Initial IDE unresolved-symbol diagnostics occurred before new module plugin wiring/sync. Compilation is the verification, not transient IDE diagnostics.
- No new JVM-name bridge, unqualified Context alias, toolchain upgrade, forced dependency override or SDK exclusion.

Native syntax checked against tagged [scope documentation](https://github.com/ZacSweers/metro/blob/1.6.0/docs/scopes.md) and [binding documentation](https://github.com/ZacSweers/metro/blob/1.6.0/docs/bindings.md), then compiled on the pinned Metro 1.6.0 / Kotlin 2.3.0 / AGP 9.3.2 / KSP 2.3.4 toolchain. No dependency/toolchain version declarations changed.

## Automated verification

| Evidence | Outcome / freshness |
|---|---|
| [shell-115](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-115.log): common tests + demo app/shared test/sync Android-test Kotlin compile | Passed, 40s; 401 tasks: 72 executed/24 cached/305 up-to-date |
| [shell-116](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-116.log): broad matrix below | All selected tests/builds/formatting passed; invocation failed only expected Catalog guard delta. 1m32s; 1,453 tasks: 234 executed/23 cached/1,196 up-to-date |
| [shell-118](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-118.log): both guards + selected ActivityGraphTest | Passed, 16s; 604 tasks: 3 executed/601 up-to-date; 1 real device recreation test passed |
| [shell-119](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-119.log): SyncWorkerTest | Passed, 6s; 254 tasks: 1 executed/253 up-to-date; 1 device test, delegated work reached SUCCEEDED |
| [shell-120](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-120.log): database connectedDemoDebugAndroidTest | Passed, 12 device tests, 28s; 62 tasks: 27 executed/8 cached/27 up-to-date. Existing tests construct/close in-memory Room databases; installed app data untouched |

Broad matrix:

```sh
./gradlew :core:common:test :core:data:testDemoDebugUnitTest :core:datastore:testDemoDebugUnitTest :core:database:testDemoDebugUnitTest :core:network:testDemoDebugUnitTest :core:domain:testDemoDebugUnitTest :core:navigation:testDemoDebugUnitTest :app:testDemoDebugUnitTest :app:assembleDemoDebug :app:assembleProdDebug :app-nia-catalog:assembleDebug :app:assembleDemoDebugAndroidTest :sync:work:assembleDemoDebugAndroidTest :app:compileProdDebugUnitTestKotlin :app:dependencyGuard :app-nia-catalog:dependencyGuard spotlessCheck --continue --console=plain --max-workers=1 --no-parallel
```

Data, DataStore, network, domain and app unit suites executed, including app screenshots. Common and navigation tasks were up-to-date in this matrix; common executed earlier in shell-115. Database local unit test task was NO-SOURCE; no local database assertion pass claimed. Existing in-memory database device tests separately passed in shell-120 (12 tests).

Both app flavors, Catalog debug, both demo test APKs and prod app local test graph compile passed. No prod Android-test dependency-resolution success is claimed beyond the standing baseline futures limitation. No screenshot baseline updated/generated as an accepted replacement. Generated/test-output directories remain AI-excluded; no XML assertion counts inferred.

Catalog guard was reviewed before editing: removed Dagger 2.60.1, three interop 1.6.0 coordinates, jakarta.inject-api 2.0.1 and javax.inject 1; stdlib/common 2.4.20 → 2.3.0. App guard unchanged. Final source/dependency audit and runtime evidence follow.

## Runnable-app gate — passed for both apps

Fresh Phase 4 evidence on emulator-5554, Pixel_10_Pro_XL / Android 17 (API 37), 2026-12-02. No storage-clear command or screenshot baseline change.

| App / variant | Build/deployment | Observed interaction | Result |
|---|---|---|---|
| :app demoDebug | Built in shell-116; [shell-121](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-121.log) Android CLI deploy/launch exit 0. CLI reported unchanged APK delta reinstall after device-test deployment | For you feed loaded with Compose followed; selected Saved at (672,2800) and saw checked bookmark/content “AndroidX releases 🚀” | Passed startup, native production graph and core navigation |
| :app prodDebug | Built in shell-116 | Not deployed; live backend behavior unclaimed | Build only |
| :app-nia-catalog debug | Built in shell-116; [shell-125](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-125.log) standard install/launch exit 0 | Active Catalog controls; first enabled chip unchecked, tapped (150,2199), next layout showed CHECKED | Passed startup/core interaction |

Layout inspection used android layout --device=emulator-5554; input used adb -s emulator-5554 shell input tap. No app bookmark/follow/settings mutation was performed. Existing-data display is observed, not an assertion that every pre-phase value is identical; user acceptance still checks the full agreed journey.

Device recreation and sync tests use explicit fake graphs; Room tests use in-memory databases. None establishes excluded behavior, full production-backend delivery or all user journeys.

## Final source and dependency audit

[Resolved reports, shell-129](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-129.log) passed in 2s; 9 tasks (5 executed/4 up-to-date), full output read:
- common runtimeClasspath and network demoDebugRuntimeClasspath contain no Dagger or Metro interop coordinates.
- database kspDemoDebugKotlinProcessorClasspath contains Room compiler 2.8.3, with no Dagger compiler. Room generation/DAO device tests passed.
- Catalog release dependencyInsight for dagger reports no matching dependencies; the reviewed runtime guard also excludes interop and both injection APIs.
- app prodDebugRuntimeClasspath interop-dagger paths are direct app and project :sync:work only. These remain T01/T08, not claimed removed.
- No FAILED dependency entries in these representative reports. This is not every source set/configuration or final Phase 6 deletion proof.

Core Kotlin source audit finds no dagger.* or javax.inject references, and no references to the retired dispatcher pilot remain in Kotlin source. Shared Gradle scripts no longer apply Dagger or enable interop. App and sync still do; the feature convention still applies Dagger for deferred feature work. Build-logic Gradle service javax injection is preserved.

No final changes to NiaWorkerFactory, SyncWorkerModule or SyncWorker. A separate Phase 3 manual-results Markdown table formatting change appeared in the working tree during this phase; it is formatting only and was left untouched.

Reviewed the complete saved app/core/sync diff, including deletion and Lazy changes; final git diff --check passed on 2026-12-02. No commit/push, no Phase 5 or skill work.

## Phase 4 — User manual acceptance results

Results explicitly supplied by the user on 2026-12-02.

| Journey | Expected result | User result | Observations |
|---|---|---|---|
| Existing data | Upgrade/relaunch preserves follows, bookmarks and Settings without clearing storage. | PASS | — |
| Features/navigation | For you, Interests/Topic/back, Search/result, Saved and Settings behave correctly. | PASS | — |
| Lifecycle/deep link | Recreation and supported Topic link retain correct ownership/arguments/state. | PASS | — |
| Sync/offline recovery | Normal sync/cache/offline/reconnection work; forced backend retry excluded. | PASS | — |
| Fresh startup | Separate fresh test profile/install completes onboarding/feed; keep existing-data evidence. | PASS | — |
| Catalog | Launch, toggle chip and scroll components without crash. | PASS | — |

Summary: **6/6 passed, 0 failed, 0 pending, 0 skipped. Overall manual acceptance: PASSED.**

Scope limitation explicitly confirmed by the user: **Forced backend retry is excluded from manual acceptance.** Live messaging, full process-death and performance checks also remain excluded under the standing agreement. None of these excluded checks is marked passed. Automated-evidence limitations and active temporary entries remain unchanged.

Additional user feedback: insert new imports in the correct alphabetical order when adding them, rather than rearranging them in a later formatting pass. This preference is recorded in the execution agreement for subsequent migration work.

These are explicit Phase 4 results. No pending/skipped/excluded check or earlier phase result was promoted to a pass. Phase 4 is complete within the agreed scope; Phase 5 has not started.

## Phase 5 handoff

Wait for Phase 4 acceptance and explicit authorization. Convert feature ViewModel creator maps/assisted types, remaining app/framework injection/Activity scope/Lazy sites and the worker assisted area (including retained NiaWorkerFactory/SyncWorkerModule). Preserve deferred creators, AndroidX owners/keys/extras, persisted worker identity/input routing and source-set selection. Then retire remaining Dagger processing/interop according to actual consumers. Final deletion audit is Phase 6; reusable skill remains last.
