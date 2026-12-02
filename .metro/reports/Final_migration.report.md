# Overall migration report: Dagger to Metro

## Completion status and scope

**Code migration accepted — Phase 7 complete within the agreed scope.** The user explicitly passed all six final journeys (6 passed, 0 failed, 0 pending, 0 skipped), without inheriting Phase 6 acceptance. The final automated matrix retains three historical ForYou screenshot failures and is not fully green; exclusions and audit limitations remain intact. Phase 8 was subsequently explicitly authorized and completed as documentation-only work; see the reusable skill addendum below.

Final verification checkout: experiment/metro, clean starting HEAD **ad47764a15f2ab5887ebed89f6c8197719dd3093**, 2026-12-03. Planning began 2026-12-01; implementation/acceptance history spans 2026-12-01–03. Metro **1.6.0**, Kotlin compiler **2.3.0**, AGP **9.3.2**, KSP **2.3.4**; existing Gradle/JDK targets retained.

Goal: replace all project-owned plain Dagger DI/build integration with native Metro, using temporary Dagger interop during migration and removing it afterward. **Firebase Performance 21.0.3 and required SDK transitives stay**, including SDK-owned Dagger runtime. No SDK replacement, Dagger exclusion, toolchain upgrade or zero-Dagger-byte claim.

## Initial and final architecture

| Responsibility | Initial plain Dagger | Final native Metro |
|---|---|---|
| Application ownership/bootstrap | Component/Factory plus Dagger-generated bootstrap | [AppComponent](../../app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/AppComponent.kt), DependencyGraph/AppScope and createGraphFactory; existing [ApplicationGraph/Owner](../../app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/ApplicationGraph.kt) contracts |
| Android initialization | Explicit Application/Activity member injection before first use | Native Inject members; same timing in [NiaApplication](../../app/src/main/kotlin/com/google/samples/apps/nowinandroid/NiaApplication.kt) and [MainActivity](../../app/src/main/kotlin/com/google/samples/apps/nowinandroid/MainActivity.kt) |
| Activity dependencies | Per-Activity subcomponent/factory and Activity scope | [ActivityComponent](../../app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/ActivityComponent.kt) GraphExtension/factory; same Activity ownership, no second app graph |
| Binding assembly/flavors | Module/includes/Binds/Provides, explicit prod/demo selection | BindingContainer/includes, receiver Binds and native Provides; explicit production/fake/source-set selection |
| Lifetimes and qualifiers | javax Singleton/Scope/Qualifier | SingleIn(AppScope) graph caches/native qualifiers; ApplicationScope remains a CoroutineScope qualifier |
| Providers/deferred work | javax Provider and dagger.Lazy | Deferred () -> T providers and Kotlin Lazy.value; image loader/HTTP/JankStats timing preserved |
| ViewModels | Seven Class-keyed creator contributions, ordinary/assisted factories | Native ClassKey/KClass map in [AppViewModelsModule](../../app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/AppViewModelsModule.kt); handwritten name-matched native assisted interfaces |
| Lifecycle/state | AndroidX owner/store/key/CreationExtras/saved-state contract | Same [NiaViewModelFactory](../../core/navigation/src/main/kotlin/com/google/samples/apps/nowinandroid/core/navigation/NiaViewModelFactory.kt) boundary; modelClass.kotlin lookup; deferred creators and navigation arguments retained |
| Background work | Explicit WorkerFactory, Dagger-assisted SyncWorker and persisted delegation | Native [NiaWorkerFactory](../../sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/NiaWorkerFactory.kt)/SyncWorker.Factory binding; persisted DelegatingWorker/input/scheduling routes unchanged |
| Tests | Separate explicit Dagger roots and fake containers | Explicit Metro production/test roots, graph-local sharing and between-test isolation; no new global registry |
| Build | Dagger convention/runtime/compiler aliases and KSP processing | [Metro convention](../../build-logic/convention/src/main/kotlin/MetroConventionPlugin.kt); no project Dagger convention/compiler/interop; Room KSP retained |

No storage/schema reset, navigation redesign, aggregation/MetroX adoption or optional automatic-assisted-factory feature. Existing handwritten factories and owner contracts remain explicit.

## Phase outcomes and runnable-app history

| Phase | Outcome | Runnable-app evidence and manual status |
|---|---|---|
| [1 — discovery](Phase1_migration.report.md) | Inventory of 87 baseline Kotlin files and 35 modules including convention build; version/route/scope/baseline agreed | Both apps startup/core smoke recorded; later documentation-only continuation carries same-input evidence explicitly |
| [2 — interop pilot](Phase2_migration.report.md) | Pinned plugin/convention and real dispatcher interop boundary, without duplicate ownership | Both apps passed runtime smoke; 6/6 explicit manual passes |
| [3 — roots](Phase3_migration.report.md) | All production/test roots and Activity child generated by Metro; foreign bindings temporarily consumed | Both apps passed runtime smoke; device recreation/delegated work; 6/6 explicit manual passes |
| [4 — shared native bindings](Phase4_migration.report.md) | Shared data/storage/network/domain/services/fakes native; dispatcher pilot deleted | Both apps passed runtime smoke; Room/device checks; 6/6 explicit manual passes |
| [5 — feature/framework completion](Phase5_migration.report.md) | Native creators/maps/assisted ViewModels/workers/framework injection; active interop/processing retired | Both apps passed runtime smoke; 6/6 explicit manual passes; historical ForYou failures retained |
| [6 — removal/audit](Phase6_migration.report.md) | Unused convention/registration/catalog deletion; 628-classpath metadata audit; temporary closure | Both apps passed fresh runtime smoke; 6/6 explicit manual passes; non-reproducible launch-lag observation retained |
| [7 — final verification](Phase7_migration.report.md) | Final local matrix recorded with three historical ForYou failures; no new failing task; separate overall report written | Fresh recreation (1), delegated sync (1), in-memory Room (12) tests and both-app smoke passed; 6/6 explicit Phase 7 manual passes; code migration accepted within scope |
| 8 — reusable skill | Not started — Phase 7 accepted; explicit user authorization required | No skill created; validation/addendum will be recorded only after Phase 8 |

Each report distinguishes its actual variant/device/cache state and fresh versus carried evidence. Catalog verification is downstream verification, not a new DI owner. Shared/feature implementation and app/sync conversion sites are mapped in the [module assignments](../discovered_artifacts/module-phase-assignments.md) and [stable inventory](../discovered_artifacts/dagger-usage-inventory.md).

## Dagger and temporary-solution removal

Phase 6 removal evidence is carried from the committed cleanup without application/build changes in Phase 7. [Audit scope/results](../discovered_artifacts/phase6-classpath-audit.md): **624 classpaths across 34 main modules plus 4 convention classpaths, 628 total**. It covers resolvable compile/runtime/processor configuration names, including flavor/build-type/local/device-test/Room processing where defined; it is metadata inspection, not artifact bytecode analysis.

- No project-owned Dagger annotations/generated bootstrap, javax application DI API, includeDagger, Metro interop dependency, Class/KClass compatibility flag or Dagger convention/compiler declaration remains.
- No Dagger compiler, Hilt or Metro interop coordinate in the inspected resolved metadata. Eight Room KSP classpaths retain Room compiler 2.8.3; included convention classpaths have no matched DI artifact.
- SDK Dagger **2.43.2** remains in app runtime configurations. Fresh Phase 6 dependencyInsight identifies **firebase-perf:21.0.3 → dagger:2.43.2**; the SDK and its required javax transitives are E01, a permanent accepted boundary.
- RootPlugin/Badging javax injection is Gradle API service injection (E02), retained and compiled/validated. Historical reports/skills and literal Hilt news fixture data are not active DI wiring.
- Known exception: app prodDebugAndroidTestRuntimeClasspath has unresolved futures constraints. The audit does not claim complete resolution or absence in unresolved branches. No unrelated constraint workaround.

[Temporary register](../discovered_artifacts/temporary-solution-register.md) reconciliation:

| IDs | Closure |
|---|---|
| T01/T02 | Interop consumers/configuration and all Dagger processing/convention/registration/catalog definitions removed |
| T03/T04 | Native binding composition, scopes/qualifiers/constructor/member/assisted injection, deferred functions/Kotlin Lazy |
| T05 | Native KClass producer/consumer/test agreement; map compatibility flag deleted |
| T06 | Dispatcher adapter/pilot removed, direct native providers retained |
| T07 | Never activated; no extra adapter introduced |
| T08 | Interop-selected versions retired; native runtime versions and SDK-owned Dagger boundary audited |
| T09 | JVM-name experiment removed in Phase 3; not reintroduced |

All temporary DI entries are technically closed. E01/E02 are permanent boundaries, not migration debt. Manual acceptance supports observable behavior without changing the technical closure basis.

## Final automated and runtime evidence

Fresh Phase 7 checks on committed cleanup HEAD ad47764a15f2ab5887ebed89f6c8197719dd3093, 2026-12-03; exact commands and cache detail in [Phase 7 report](Phase7_migration.report.md).

| Evidence | Result / freshness |
|---|---|
| [shell-197](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-197.log) shared/feature/app/build/screenshot/guard/format matrix | Exit 1 only for the three historical ForYou screenshot failures. 1m22s; 1,458 tasks: 84 executed, 57 cached, 1,317 up-to-date |
| [shell-198](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-198.log) actual-device Activity recreation | 1 test passed; 12s; 581 tasks: 1 executed, 580 up-to-date |
| [shell-199](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-199.log) delegated worker | 1 test passed, reached SUCCEEDED; 4s; 247 tasks: 1 executed, 246 up-to-date |
| [shell-200](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-200.log) in-memory Room | 12 tests passed; 12s; 62 tasks: 27 executed, 8 cached, 27 up-to-date |
| [shell-203](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-203.log) demo APK deployment | Exit 0; fresh startup/feed and Saved interaction observed with existing checked bookmark |
| [shell-207](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-207.log) Catalog APK deployment | Exit 0; fresh startup/controls and unchecked → CHECKED chip interaction observed |

Final local command:

```sh
./gradlew :core:common:test :core:data:testDemoDebugUnitTest :core:datastore:testDemoDebugUnitTest :core:network:testDemoDebugUnitTest :core:domain:testDemoDebugUnitTest :core:navigation:testDemoDebugUnitTest :feature:bookmarks:impl:testDemoDebugUnitTest :feature:foryou:impl:testDemoDebugUnitTest :feature:interests:impl:testDemoDebugUnitTest :feature:search:impl:testDemoDebugUnitTest :feature:settings:impl:testDemoDebugUnitTest :feature:topic:impl:testDemoDebugUnitTest :app:testDemoDebugUnitTest :app:verifyRoborazziDemoDebug :app:assembleDemoDebug :app:assembleProdDebug :app-nia-catalog:assembleDebug :app:assembleDemoDebugAndroidTest :sync:work:assembleDemoDebugAndroidTest :app:compileProdDebugUnitTestKotlin :app:dependencyGuard :app-nia-catalog:dependencyGuard spotlessCheck --continue --console=plain --max-workers=1 --no-parallel
```

Data/DataStore/network/domain and all six feature test tasks executed; five feature tasks passed, ForYou retained three failures out of 18 completed tests. App unit tests and explicit verifyRoborazziDemoDebug executed/passed. Common/navigation test tasks were up-to-date; prod assembly/test APK assemblies and prod local-test graph compilation also up-to-date. Demo/Catalog assemblies and both guards completed; formatting up-to-date. Task-level success does not mark ignored individual tests passed.

Device commands selected ActivityGraphTest and SyncWorkerTest with android.testInstrumentationRunnerArguments.class, then ran core:database:connectedDemoDebugAndroidTest separately; exact commands in the Phase 7 report. All used emulator-5554 / Pixel_10_Pro_XL / Android 17 API 37. App demo and Catalog were deployed from built APKs with Android CLI; layouts/input confirmed Saved content and Catalog chip response. Prod was built, not deployed; production backend/service behavior remains unclaimed.

No baseline updates, app storage clear, follow/bookmark/settings mutation or screenshot capture. No XML/generated-output counts inferred. The three ForYou failures reproduce the Phase 5 names and AssertionError lines 147/140/70; identical pixel differences are not proven. No newly failing task beyond the documented ForYou task.

Phase 6's 628-classpath audit, SDK dependencyInsight and convention validation are carried evidence. Git comparison confirmed the committed Phase 6 removal patch and no Phase 7 application/build-input diff. Fresh Kotlin/catalog searches and runtime guards agree; no audit rerun or new metadata timestamp is claimed. T01–T09 remain closed; unresolved prod-test branches remain explicitly limited. No application/build changes or new migration workaround in Phase 7.

## Phase 7 — User manual acceptance results

Results explicitly supplied by the user for Phase 7.

| Journey | Expected result | User result | Observations |
|---|---|---|---|
| Existing data | Upgrade/relaunch retains follows, bookmarks and Settings without clearing storage. | PASS | — |
| Features/navigation | For you, Interests/Topic/back, Search/result, Saved and Settings work. | PASS | — |
| Lifecycle/deep link | Recreation and supported Topic link retain ownership/arguments/state. | PASS | — |
| Sync/offline recovery | Normal sync/cache/offline/reconnection work; forced backend retry excluded. | PASS | — |
| Fresh startup | Separate fresh profile/install completes onboarding/feed; preserve existing-data evidence. | PASS | — |
| Catalog | Launch, toggle chip and scroll components without crash. | PASS | — |

**6 passed, 0 failed, 0 pending, 0 skipped. Overall manual acceptance: PASSED.**

These results are specific to Phase 7; Phase 6 acceptance is not inherited. Only the six explicitly reported journeys are counted as passes. Live messaging, forced backend retry, full process-death verification and performance checks remain **excluded, unverified and not counted as passes**.

Manual acceptance completes the agreed behavioral gate alongside the recorded automated/device/runnable evidence. It does not resolve the three historical ForYou screenshot failures, the prod Android-test futures constraint conflict, ignored/navigation-input limits or unresolved metadata branches, and does not change test freshness or temporary-register closure evidence. Phase 6's non-reproducible launch-lag observation remains historical with cause unconfirmed; it is not a Phase 7 observation or performance result.

**Phase 7 and the code migration are complete within the agreed scope.** Phase 8 was subsequently explicitly authorized and completed; its addendum preserves these original application-check results. No build, device or performance checks were rerun for this documentation update.

## Remaining concerns and acceptance

- Three historical ForYou screenshot failures were reproduced in the final matrix at the Phase 5 assertion locations. They remain failures; no baselines/assertions changed. Identical pixel differences were not independently established.
- Existing prod Android-test futures constraint conflict and ignored navigation/API 37 Compose-input reflection limitation remain unclaimed/unfixed. Selected non-Compose-input device tests do not prove broad instrumentation compatibility.
- Phase 6 user observed one minor fresh-launch lag, not reproducible, considered isolated/unrelated to DI. Cause/emulator involvement/DI relationship are unconfirmed; no performance measurement.
- Generated/build outputs are AI-excluded. No XML count/bytecode absence claim or storage-clear workaround.
- Code removal, technical verification within the documented limits and **6/6 explicit Phase 7 manual passes** justify code-migration completion within the agreed scope. Historical failures and excluded/unverified behavior remain as recorded; skill creation was subsequently completed as a separate authorized Phase 8, documented below.

## Reusable skill addendum — Phase 8 complete

Explicitly authorized 2026-12-03 from clean HEAD `ec0204ea948b288d27def2a49c327fe31196b681`, after Phase 7 acceptance/commit/push. Created [dagger-to-metro-migration](../skills/dagger-to-metro-migration/SKILL.md): portable workflow, two references and four adaptable templates. No repository-specific paths, versions, module identities, exceptions or fixed phase count are embedded.

The skill-creator structural validator passed with its missing PyYAML dependency supplied under `/private/tmp`; all bundled relative links and the generic-content check passed. Local scenario review covered authorization, graph ownership, deferred/assisted creation, retained dependencies and honest verification. This is not independent agent testing or a trial migration. See [Phase 8 report](Phase8_migration.report.md) for evidence and limits.

Only migration documentation/skill files changed. Phase 7 runnable evidence and Phase 6 audit/temporary closure are carried from unchanged application/build inputs, not rerun. No new manual app passes, performance result or dependency audit is claimed. All historical failures, unresolved audit branches and exclusions above remain unchanged. Phase 8 is complete; the skill was not installed globally and no commit/push was performed.
