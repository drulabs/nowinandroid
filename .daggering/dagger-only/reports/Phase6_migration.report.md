# Phase 6 review and bottleneck-removal report

## Outcome and baseline

- Review of Phases 2–5: complete. No active Hilt runtime/test bridge, unresolved module-dependency blocker or migration wiring gap was found in the inspected paths.
- Actionable residue: discovery documents still presented the original plan/proposal as if no implementation had run. Their historical status and the actual implemented graph are now reconciled with the current source.
- No application source, test source, Gradle configuration, manifest, version catalog or runtime dependency was changed by Phase 6.
- Remaining catalog cleanup is intentionally reserved for Phase 7 approval. The broader final workspace/configuration audit and final migration report are not performed by this phase.
- Effective reviewed baseline: `1c09175ae2405c9162a792105528af87ee72695b`, branch `experiment/pure-dagger`, clean and aligned with origin before Phase 6 documentation writes.
- At the first observation, HEAD was `45f957f6d27f3994d3d2d3c5f0308f272698c6d8` with Phase 5 changes staged. During read-only review an external commit advanced HEAD to the effective baseline and the index/worktree became clean. The agent did not stage, unstage, commit or push anything in Phase 6.
- Final documentation/whitespace verification: passed. Phase 6 is complete within scope; only the listed migration documents changed. Phase 7 has not started.

## Review inputs

Read all four complete reports, including their decisions, dependency exceptions, automated/manual outcomes, concerns and cleanup conditions:

- [Phase 2](Phase2_migration.report.md): C2-01–C2-04, foundation adapters, selectable dispatcher modules and catalog cleanup.
- [Phase 3](Phase3_migration.report.md): C3-01–C3-05, data/context adapters, fake/real separation, datastore-test coupling and header policy.
- [Phase 4](Phase4_migration.report.md): feature factory transport, owners/keys/CreationExtras, test integration and validation limitations.
- [Phase 5](Phase5_migration.report.md): root/Activity/worker/service/test cutover, adapter/helper deletion, manual closeout and remaining catalog declarations.

Also read the full [original inventory](../discovered_artifacts/hilt-usage-inventory.md), [module assignments](../discovered_artifacts/module-phase-assignments.md), [replacement proposal](../discovered_artifacts/pure-dagger-alternatives.md), [dependency audit](../discovered_artifacts/dependency-audit.md), [findings](../discovered_artifacts/findings.md) and [retention register](../discovered_artifacts/hilt-retention-register.md). Historical counts and inventory IDs are preserved.

## Concern and dependency review ledger

“Closed” below means the migration concern was resolved in an earlier phase and independently checked against current source in Phase 6. It does not mean Phase 6 rewrote that code. Validation exclusions and the Phase 7 handoff remain distinct from runtime blockers.

| ID    | Origin / affected area                               | Earlier blocker or concern                                                                                                                                                     | Current finding and disposition                                                                                                                                                                                                                                                      | Status / next action                                                                 |
|-------|------------------------------------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|--------------------------------------------------------------------------------------|
| C6-01 | C2-01, C3-01; R01; common/data/testing               | Common bindings could not lose automatic installation while the app/test root was still Hilt-owned.                                                                            | Dispatcher/scope adapters are deleted. AppComponent includes ordinary dispatchers; AppInfrastructureModule includes the application scope; test graphs select TestDispatcherBindingsModule.                                                                                          | Closed by Phase 5; verified now.                                                     |
| C6-02 | C3-01; R02/R03; data/storage/network/notifications   | Context and data facades needed temporary installation and a missing-InstallIn processor exception.                                                                            | AppComponent binds NiaApplicationContext directly. Pure binding facades are included explicitly. All data/store/shared/context adapters and the local processor flag are gone.                                                                                                       | Closed by Phase 5; verified now.                                                     |
| C6-03 | C2-02, C3-02/C3-03; R03/R07; test module composition | Fake replacements depended on adapter targets; datastore-test depended on core:data only to name its target.                                                                   | Production and test roots select separate data/store/dispatcher/sync modules. Datastore-test no longer depends on core:data. Data-test's ordinary core:data API dependency remains necessary for repository interfaces.                                                              | Closed; no duplicate real/fake include found.                                        |
| C6-04 | Phase 4 concerns; R04; feature/navigation/app        | Migrated ViewModels still needed the old root to supply dependencies without a second singleton graph.                                                                         | The feature Hilt adapter is deleted. AppViewModelsModule includes six feature creators plus the Activity ViewModel. Topic retains ID key/argument; ForYou/Interests retain typed NavKeys; saved-state creators use the current owner's extras.                                       | Closed; owner/key/restore tests and prior manual evidence retained.                  |
| C6-05 | Phase 5; R05; application/Activity/JankStats         | Hilt previously owned startup injection, Activity bindings and the default ViewModel factory.                                                                                  | One lazy app-owned AppComponent; per-Activity child binding; injection before Activity superclass/field access; explicit Activity ViewModel factory. Parent factory bindings do not request Activity objects. Existing lazy ImageLoader/JankStats behavior remains.                  | Closed; both flavors validate.                                                       |
| C6-06 | Phase 5; R06; workers/service                        | Entry-point lookup and assisted worker/service creation could not change before application graph access existed.                                                              | SyncGraphOwner and NiaWorkerFactory replace Hilt lookup. Worker class identities, RouterWorkerDelegateClassName, SyncWorkName, KEEP policy and request/delegation behavior are retained. Service resolves SyncManager before superclass onCreate and retains the sync sender filter. | Code migration closed; delivery exclusion tracked as C6-11.                          |
| C6-07 | Phases 2–5; R07; tests/runner/helper                 | Test graph selection, fake identity and Activity launch order depended on Hilt rules/application/helper.                                                                       | Explicit app/sync test applications/components and an outer graph rule replace them. Shared app test Kotlin roots are registered correctly. The helper module is unregistered and its source files deleted. Graph-local storage sharing/isolation has a dedicated test.              | Closed; no helper/target references remain in Gradle.                                |
| C6-08 | Phases 2–5; R08; build logic                         | Remaining consumers required the Hilt convention, compiler and plugin.                                                                                                         | No Hilt API matches in Kotlin and no Hilt matches in Gradle scripts. Convention implementation/registration, root plugin application and obsolete coverage filters are removed. Dagger and other KSP processing remain.                                                              | Active configuration closed; catalog handoff C6-09.                                  |
| C6-09 | C2-03; R08; catalog                                  | Final unused shared declaration removal requires the planned approval step.                                                                                                    | Seven Hilt library aliases, two plugin aliases and three version keys remain unused. Guarded runtime baselines have Dagger 2.59 and no Hilt artifacts.                                                                                                                               | Deliberate Phase 7 handoff; no removal in Phase 6.                                   |
| C6-10 | Phase 4/5 validation concerns                        | Three historically failing ForYou tests, an existing ignored navigation test and Android 17 input reflection limit the green-test claim.                                       | Preserved as validation limitations. Phase 5 app screenshots passed; API 31 navigation/sync passed. This phase did not alter assertions, skips, baselines or dependency versions to hide those limitations.                                                                          | Open non-migration follow-up; disclose in Phase 7. No active DI blocker established. |
| C6-11 | Phase 5 manual closeout; R06                         | Production message delivery was not exercised.                                                                                                                                 | User explicitly requested skipping it. Source inspection verifies the injection path/filter; compilation and demo sync are not evidence of live message delivery.                                                                                                                    | Accepted exclusion; preserve feature and report the limit.                           |
| C6-12 | Phase 4/5 validation limits                          | Device-wide process death, forced backend retry, performance and unavailable live-backend scenarios were not established.                                                      | Targeted owner saved-state tests and manual recreation/offline checks remain valid evidence for their stated scope only. No broader coverage inferred.                                                                                                                               | Disclosed limits; no new claim or scope expansion.                                   |
| C6-13 | C3-05; user header preference                        | Newly authored files must not acquire AOSP attribution.                                                                                                                        | Existing headerless-file policy remains in Spotless, while existing headers/formatting remain checked. No Kotlin file is created in this phase.                                                                                                                                      | Accepted policy; retained.                                                           |
| C6-14 | Discovery records / current-state clarity            | The module matrix said “no migration has run”; the alternatives document described only a proposal, and current summaries mixed historical adapter states with present status. | Added explicit historical labels, implementation reconciliation and a current Phase 6 summary/ledger link. Original inventory IDs, measurements and earlier reports are preserved.                                                                                                   | Documentation residue resolved in Phase 6.                                           |
| C6-15 | C2-04, C3-04; Phase 4/5 manual evidence              | Each phase needed behavior verification beyond compilation.                                                                                                                    | User-confirmed results: Phase 2 five passes; Phase 3 six; Phase 4 six; Phase 5 seven with production messaging explicitly skipped. The final reported observation was no observable behavioral change.                                                                               | Closed within the agreed scope; no new manual result invented.                       |

No remaining dependency outside an earlier phase's scope prevents completion of the implemented Dagger runtime/test graph. The graph-dependent exceptions from Phases 2–4 became removable at Phase 5 and are now absent. C6-09 is scheduled approval-gated cleanup; C6-10–C6-12 are disclosed validation limits, not unresolved Hilt bridges.

## Current source evidence

Inspected application graph/owner/infrastructure/ViewModel modules, Activity child and injection timing, common/test binding modules and Gradle wiring, Navigation3 decorators and creation extras, assisted feature creator/caller pairs, sync graph/factory/wrapper/worker/initializer/status/service and the app/sync test bootstrap/tests.

Key source links:

- [Production graph](../../../app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/AppComponent.kt) and [shared graph modules](../../../app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/AppInfrastructureModule.kt).
- [Activity graph](../../../app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/ActivityComponent.kt), [Activity injection/factory](../../../app/src/main/kotlin/com/google/samples/apps/nowinandroid/MainActivity.kt) and [application startup](../../../app/src/main/kotlin/com/google/samples/apps/nowinandroid/NiaApplication.kt).
- [ViewModel owner/extras integration](../../../core/navigation/src/main/kotlin/com/google/samples/apps/nowinandroid/core/navigation/NiaViewModelFactory.kt) and [factory lifetime/restore tests](../../../core/navigation/src/test/kotlin/com/google/samples/apps/nowinandroid/core/navigation/NiaViewModelFactoryTest.kt).
- [Test graph](../../../app/src/testShared/kotlin/com/google/samples/apps/nowinandroid/di/TestAppComponent.kt), [outer graph rule](../../../app/src/testShared/kotlin/com/google/samples/apps/nowinandroid/di/TestAppGraphRule.kt) and [storage isolation test](../../../app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/di/AppGraphTest.kt).
- [Worker factory](../../../sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/NiaWorkerFactory.kt), [persisted wrapper lookup](../../../sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/DelegatingWorker.kt), [worker](../../../sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/SyncWorker.kt) and [service setup](../../../sync/work/src/prod/kotlin/com/google/samples/apps/nowinandroid/sync/services/SyncNotificationsService.kt).
- [Datastore-test dependencies](../../../core/datastore-test/build.gradle.kts), [data processor configuration](../../../core/data/build.gradle.kts) and [feature convention](../../../build-logic/convention/src/main/kotlin/AndroidFeatureImplConventionPlugin.kt).

Source links above are relative to this report's directory. They describe inspected evidence, not files modified by Phase 6.

### Search evidence

| Check | Result |
| --- | --- |
| Kotlin: dagger.hilt, androidx.hilt, Hilt annotations, EntryPointAccessors, processor-exception name | No matches. |
| Gradle scripts: case-insensitive Hilt | No matches. |
| Core Kotlin: HiltAndroid, TestInstallIn, InstallIn, HiltWorker, hiltViewModel | No matches. |
| Adapter/convention filename searches | No matching Hilt adapter or HiltConventionPlugin source file. |
| Gradle helper/adapter references | No HiltComponentActivity, uiTestHiltManifest, ui-test-hilt-manifest or nowinandroid.hilt matches. |
| Catalog | Expected unused declarations remain; not deleted. |
| Guarded app prodRelease / Catalog release baselines | Both contain ordinary Dagger 2.59 and no Hilt entries. |

Searches use Android Studio's indexed workspace and IDE-buffer reads. Generated/build output, Git internals and inaccessible/excluded paths were not bypassed. This targeted concern review does not replace Phase 7's comprehensive workspace and resolved-configuration audit.

## Phase 7 removal candidates and prerequisites

Retain pending approval:

- Library aliases: androidx-hilt-lifecycle-viewModelCompose, hilt-android, hilt-android-testing, hilt-compiler, hilt-core, hilt-ext-compiler, hilt-ext-work.
- Plugin aliases: hilt, nowinandroid-hilt.
- Version keys: hilt, hiltExt, androidxHiltLifecycleViewModelCompose.

No Gradle consumer was found in this review. The separate dagger version/runtime/compiler aliases and KSP/Room setup remain necessary. Phase 7 must independently verify remaining consumers/configurations, present the exact cleanup, obtain the requested approval and then validate the final state. Do not remove news/fixture text or historical migration evidence just because it mentions Hilt.

The source settings now have 34 explicit main module includes plus the included convention build (35 under the original counting rule). Discovery's 36-module matrix remains historical; its helper module was retired in Phase 5. No Kotlin/test/coverage metrics were recounted.

## Verification

```text
./gradlew :app:assembleDemoDebug :app:assembleProdDebug :core:common:test :core:navigation:testDemoDebugUnitTest :app:testDemoDebugUnitTest :app:dependencyGuard :app-nia-catalog:dependencyGuard spotlessCheck --continue --console=plain
```

Exit 0, **BUILD SUCCESSFUL in 11s**; shell-41.log in the Android Studio conversation's session/agent/shell-logs directory. Gradle reported 1,252 actionable tasks: five executed, 67 from cache and 1,180 up-to-date. Common and navigation test tasks were up-to-date; app tests were restored from cache. This is a successful validation invocation against unchanged implementation, not a claim that every test body ran freshly.

No application/test remediation was necessary, so no redundant device run or full regression rerun was performed. Phase 5's actual API 31 navigation/sync and screenshot evidence and the user's subsequent manual results are carried as prior evidence, not new Phase 6 executions. The three historical ForYou failures were not rerun or declared fixed here.

### Carried validation follow-ups

C6-10 retains the exact Phase 5 ForYou failure names: `forYouScreenPopulatedAndLoading_dark`, `forYouScreenPopulatedAndLoading` and `forYouScreenPopulatedFeed`. They were observed before migration and again in Phase 5; identical pixel differences were not established, and they were neither rerun nor fixed in Phase 6. The existing ignored app navigation test is `navigationBar_multipleBackStackInterests`.

The Android 17 connected UI attempt failed in AndroidX input reflection with `NoSuchMethodException: android.hardware.input.InputManager.getInstance []`; API 31 checks provided the stated device coverage. Phase 7 must preserve these distinctions rather than claiming an entirely green test suite.

Final document reads verified all planned replacements. `git diff --check` passed; the tracked diff is limited to the eight listed migration documents, with this report newly created. The index remains unchanged/empty and HEAD remains the effective reviewed baseline. No application behavior changed.

### Manual verification applicability

Phase 6 changes only migration documentation. There is no newly affected runtime path requiring another manual pass. The existing [Phase 5 manual guide/results](Phase5_migration.report.md#manual-verification--passed-with-an-accepted-messaging-exclusion) remains the behavior evidence and the guide for a future affected-path check. No additional user action is required to close this documentation-only review.

Live production messaging remains skipped by explicit direction; device-wide process death, forced backend retry, performance and complete live-backend coverage remain unclaimed.

## User inputs and decisions

| ID | Context / question | User input | Interpretation and action | Outcome |
| --- | --- | --- | --- | --- |
| U6-01 | Phase 6 execution | “execute phase 6 now.” | Authorized report/source review and safe migration-residue remediation, not Phase 7 execution or dependency removal. | Review, ledger, documentation reconciliation and targeted validation completed. |
| U6-C01 | Carried Phase 5 messaging decision; no repeated question | “let's skip this, i don't think is needed” | Accepted validation exclusion for production messaging, not permission to delete the service or claim delivery tested. | Recorded as C6-11 and carried to final reporting. |
| U6-C02 | Carried Phase 5 manual result | “Works exactly as before, no observable changes.” | Seven listed manual journeys passed; messaging was separately skipped. | Preserved as behavior evidence with its stated limits. |
| U6-C03 | Existing new-file copyright preference | Do not add the AOSP 2026 copyright comment to newly generated files. | Keep the established header policy and original attribution; create no Kotlin files in this phase. | No header or license change. |

No new design/scope question was required: no unresolved runtime migration blocker was found. No unanswered question or inferred approval remains. Known baseline/testing limitations and the approved messaging exclusion are classified explicitly rather than silently marked fixed.

## Files affected

Created:

- [Phase6_migration.report.md](Phase6_migration.report.md).

Modified:

- [PLAN.md](../PLAN.md): Phase 6 result/status and Phase 7 prerequisites.
- [README.md](../discovered_artifacts/README.md): current review status and report index.
- [findings.md](../discovered_artifacts/findings.md): authoritative current-state note.
- [hilt-retention-register.md](../discovered_artifacts/hilt-retention-register.md): independent review confirmation and Phase 7 handoff.
- [hilt-usage-inventory.md](../discovered_artifacts/hilt-usage-inventory.md): current execution status; stable historical IDs retained.
- [dependency-audit.md](../discovered_artifacts/dependency-audit.md): reviewed remaining declaration candidates/approval boundary.
- [module-phase-assignments.md](../discovered_artifacts/module-phase-assignments.md): historical baseline label and retired-helper reconciliation.
- [pure-dagger-alternatives.md](../discovered_artifacts/pure-dagger-alternatives.md): proposal/history label and implemented graph reconciliation.

Deleted: none. Application/build/test/catalog files and previous phase reports are unchanged by this phase.

## Completion gates

- [x] All four migration reports, original discovery inputs and current retention reviewed.
- [x] Every concern mapped to an independently checked closure, accepted policy/exclusion, disclosed validation follow-up or Phase 7 handoff.
- [x] No unresolved cross-module runtime migration blocker found.
- [x] Historical/current-state documentation residue reconciled.
- [x] Relevant validation succeeded, with cache use and prior evidence distinguished.
- [x] User inputs/decisions and verification limits recorded.
- [x] Final documentation consistency and whitespace checked.
- [x] Plan/inventory/retention closeout finalized; Phase 7 remains unstarted.
