# Module complexity and phase assignments

**Historical Phase 1 baseline:** 36 build modules (35 main-build modules plus included `:build-logic:convention`). Every original module has one primary phase. Root settings/catalog were shared configuration owned by Phase 5 with prerequisites earlier. The assignments and measurements below preserve the original discovery plan, not an unexecuted current state.

**Phase 6 reconciliation:** Phases 2–5 are complete within the agreed scope. The Hilt helper module was retired in Phase 5; current settings have 34 explicit main module includes plus the convention build (35 under the original counting rule). No source/test metrics were recounted. Phase 6 found no remaining cross-module runtime migration blocker. See the [Phase 6 review ledger](../reports/Phase6_migration.report.md) and current [retention register](hilt-retention-register.md). Phase 7 catalog approval/final verification remain pending.

Metrics: IDE-listed handwritten Kotlin files and their reported whole-file line counts, including tests, comments and whitespace; not executable LOC and not generated protobuf/Room/Hilt code. Hilt annotations count declarations/usages in source, including test-support `main` source sets, not imports or build aliases. Test count is active `@Test` methods, not measured coverage or parameterized execution count. No Java files found. Kotlin metrics total: 309 files, 29629 lines.

| Module                     | Phase | Kotlin files | Lines | Hilt annotations | Test methods | Complexity rationale                                                                               |
|----------------------------|-------|-------------:|------:|-----------------:|-------------:|----------------------------------------------------------------------------------------------------|
| `:app`                     | 5     |           16 |  2444 |                9 |           34 | High: bootstrap, activity graph, VM, real UI tests and deep links                                  |
| `:app-nia-catalog`         | 5     |            2 |   408 |                0 |            0 | Low: no direct DI, transitive runtime baseline through core UI/designsystem                        |
| `:benchmarks`              | 5     |           16 |   938 |                0 |           15 | Low DI / integration verification: startup and navigation consumers                                |
| `:core:analytics`          | 3     |            8 |   287 |                2 |            0 | Medium: demo/prod bindings, singleton stub/Firebase                                                |
| `:core:common`             | 2     |            5 |   203 |                2 |            1 | Low declarations / high fan-out: dispatchers, application CoroutineScope                           |
| `:core:data`               | 3     |           34 |  3164 |                4 |           34 | Medium/high graph connectivity: repositories, monitors, app-scope flow dependencies                |
| `:core:data-test`          | 5     |            8 |   405 |                1 |            0 | Medium/high coupling: seven fake bindings replacing DataModule                                     |
| `:core:database`           | 3     |           20 |  1392 |                3 |           12 | Medium: Room singleton plus five DAO providers                                                     |
| `:core:datastore`          | 3     |           10 |   787 |                2 |           14 | Medium: singleton DataStore, qualified context, test substitution coupling                         |
| `:core:datastore-proto`    | 2     |            0 |     0 |                0 |            0 | Verification-only: protobuf, zero handwritten Kotlin                                               |
| `:core:datastore-test`     | 5     |            2 |    70 |                1 |            0 | Medium coupling: in-memory singleton substitution shared by app tests                              |
| `:core:designsystem`       | 2     |           33 |  4731 |                0 |           29 | Low DI: nine render-test Application substitutions                                                 |
| `:core:domain`             | 2     |            4 |   249 |                0 |            2 | Low DI: three reusable Inject use cases; explicit compiler wiring audit                            |
| `:core:model`              | 2     |            9 |   278 |                0 |            0 | Verification-only: no DI                                                                           |
| `:core:navigation`         | 2     |            3 |   482 |                0 |           14 | Low DI: two Hilt plugin applications, no DI declarations; preserve Navigation3 stores              |
| `:core:network`            | 3     |           12 |   682 |                5 |            2 | Medium: Json, lazy HTTP/image loader, demo/prod bindings                                           |
| `:core:notifications`      | 3     |            5 |   287 |                3 |            0 | Medium: qualified context, no-op vs system notifier                                                |
| `:core:screenshot-testing` | 2     |            1 |   272 |                0 |            0 | Low DI: plugin-only Hilt; keep test theme                                                          |
| `:core:testing`            | 5     |           19 |   976 |                2 |            0 | High coupling: runner, test dispatcher graph, shared fake consumers                                |
| `:core:ui`                 | 5     |           11 |  1404 |                0 |            5 | Medium: lifecycle VM factory and UI call sites                                                     |
| `:feature:foryou:api`      | 4     |            1 |    26 |                0 |            0 | Verification-only direct DI; feature API convention exports core:navigation                        |
| `:feature:foryou:impl`     | 4     |            7 |  1949 |                1 |           25 | High: assisted arguments, saved state/entry integration, UI tests                                  |
| `:feature:interests:api`   | 4     |            1 |    27 |                0 |            0 | Verification-only direct DI; feature API convention exports core:navigation                        |
| `:feature:interests:impl`  | 4     |            8 |  1033 |                2 |           12 | High: assisted arguments, saved state/entry integration, UI tests                                  |
| `:feature:bookmarks:api`   | 4     |            1 |    24 |                0 |            0 | Verification-only direct DI; feature API convention exports core:navigation                        |
| `:feature:bookmarks:impl`  | 4     |            5 |   763 |                1 |           10 | Medium: lifecycle VM factory and UI call sites                                                     |
| `:feature:topic:api`       | 4     |            1 |    31 |                0 |            0 | Low DI but applies impl convention: Hilt/Compose are injected indirectly                           |
| `:feature:topic:impl`      | 4     |            5 |   987 |                1 |           12 | High: assisted arguments, saved state/entry integration, UI tests                                  |
| `:feature:search:api`      | 4     |            1 |    24 |                0 |            0 | Verification-only direct DI; feature API convention exports core:navigation                        |
| `:feature:search:impl`     | 4     |            8 |  1315 |                1 |           16 | Medium: lifecycle VM factory and UI call sites                                                     |
| `:feature:settings:impl`   | 4     |            4 |   671 |                1 |            8 | Medium: lifecycle VM factory and UI call sites                                                     |
| `:lint`                    | 2     |            5 |   576 |                0 |           12 | Verification-only: no DI; test naming checks                                                       |
| `:sync:work`               | 5     |           13 |   699 |                8 |            1 | High: worker delegation, assisted args, service, demo/prod, startup scheduling                     |
| `:sync:sync-test`          | 5     |            2 |    72 |                1 |            0 | Medium coupling: replacement SyncManager/Subscriber                                                |
| `:ui-test-hilt-manifest`   | 5     |            1 |    28 |                1 |            0 | High coupling: helper activity consumed by multiple UI suites                                      |
| `:build-logic:convention`  | 5     |           28 |  1945 |                0 |            0 | High fan-out: Hilt/feature conventions, KSP and coverage filters; prerequisite edits in Phases 2/4 |

## Dependency evidence

These are direct `projects.*` references from module Gradle files, including test configurations. They are not a fully resolved runtime graph. API convention additionally exports `:core:navigation`; feature implementation convention applies Hilt and supplies core UI/designsystem, lifecycle and Hilt Compose dependencies. `:feature:topic:api` unexpectedly applies both API and implementation conventions; account for it explicitly.

- `:app`: `feature.interests.api`, `feature.interests.impl`, `feature.foryou.api`, `feature.foryou.impl`, `feature.bookmarks.api`, `feature.bookmarks.impl`, `feature.topic.api`, `feature.topic.impl`, `feature.search.api`, `feature.search.impl`, `feature.settings.impl`, `core.common`, `core.ui`, `core.designsystem`, `core.data`, `core.model`, `core.analytics`, `core.notifications`, `sync.work`, `uiTestHiltManifest`, `core.dataTest`, `core.datastoreTest`, `sync.syncTest`, `core.screenshotTesting`, `core.testing`, `benchmarks`.
- `:app-nia-catalog`: `core.designsystem`, `core.ui`.
- `:benchmarks`: no direct projects.* references.
- `:core:analytics`: no direct projects.* references.
- `:core:common`: no direct projects.* references.
- `:core:data`: `core.common`, `core.database`, `core.datastore`, `core.network`, `core.analytics`, `core.notifications`, `core.datastoreTest`, `core.testing`.
- `:core:data-test`: `core.data`.
- `:core:database`: `core.model`.
- `:core:datastore`: `core.datastoreProto`, `core.model`, `core.common`, `core.datastoreTest`.
- `:core:datastore-proto`: no direct projects.* references.
- `:core:datastore-test`: `core.common`, `core.datastore`.
- `:core:designsystem`: `lint`, `core.screenshotTesting`.
- `:core:domain`: `core.data`, `core.model`, `core.testing`.
- `:core:model`: no direct projects.* references.
- `:core:navigation`: no direct projects.* references.
- `:core:network`: `core.common`, `core.model`.
- `:core:notifications`: `core.model`, `core.common`.
- `:core:screenshot-testing`: `core.designsystem`.
- `:core:testing`: `core.analytics`, `core.common`, `core.data`, `core.model`, `core.notifications`.
- `:core:ui`: `core.analytics`, `core.designsystem`, `core.model`, `core.testing`.
- `:feature:foryou:api`: `core.navigation`; see inherited convention dependencies above.
- `:feature:foryou:impl`: `core.domain`, `core.notifications`, `feature.foryou.api`, `feature.topic.api`, `core.testing`, `core.screenshotTesting`; see inherited convention dependencies above.
- `:feature:interests:api`: no direct projects.* references; see inherited convention dependencies above.
- `:feature:interests:impl`: `core.domain`, `feature.topic.api`, `feature.interests.api`, `core.testing`, `core.dataTest`, `uiTestHiltManifest`, `feature.topic.impl`; see inherited convention dependencies above.
- `:feature:bookmarks:api`: no direct projects.* references; see inherited convention dependencies above.
- `:feature:bookmarks:impl`: `core.data`, `feature.bookmarks.api`, `feature.topic.api`, `core.testing`; see inherited convention dependencies above.
- `:feature:topic:api`: no direct projects.* references; see inherited convention dependencies above.
- `:feature:topic:impl`: `core.data`, `feature.topic.api`, `core.testing`; see inherited convention dependencies above.
- `:feature:search:api`: `core.domain`; see inherited convention dependencies above.
- `:feature:search:impl`: `core.domain`, `feature.interests.api`, `feature.search.api`, `feature.topic.api`, `core.testing`; see inherited convention dependencies above.
- `:feature:settings:impl`: `core.data`, `core.testing`; see inherited convention dependencies above.
- `:lint`: no direct projects.* references.
- `:sync:work`: `core.analytics`, `core.data`, `core.notifications`, `core.testing`.
- `:sync:sync-test`: `core.data`, `sync.work`.
- `:ui-test-hilt-manifest`: no direct projects.* references.
- `:build-logic:convention`: no direct projects.* references.

## Phase 2 — foundations (8 modules)

- `:core:common`
- `:core:navigation`
- `:core:designsystem`
- `:core:screenshot-testing`
- `:core:model`
- `:core:datastore-proto`
- `:core:domain`
- `:lint`

Introduce dedicated Dagger runtime/compiler convention without mutating remaining Hilt consumers globally. Build-logic/catalog prerequisite edits are recorded against their Phase 5 owner. Convert common modules, then use a **temporary app-owned Hilt adapter including the pure modules**. For test graphs, split the common facade so dispatcher replacement remains selective: do not install real dispatchers through an aggregate that defeats `@TestInstallIn`. Shared test adapter changes may be needed in core:testing; record out-of-group integration edits. Remove plugin-only Hilt from navigation/screenshot helper; replace simple render-test Hilt Applications. Domain needs explicit generation audit for its Inject classes, not a global KSP removal.

Automated targets (planned, not run): `./gradlew :core:common:test :core:navigation:testDemoDebugUnitTest :core:domain:testDemoDebugUnitTest :core:designsystem:testDemoDebugUnitTest :lint:test :app:assembleDemoDebug :app:assembleProdDebug`. Split sequential invocations if needed for diagnosis. Keep screenshot baseline failures separate. Manual: launch → For You → Interests → open topic → back; Settings → change theme → return; rotate and confirm navigation/theme behavior. Verify catalog app still displays design-system components where buildable.

## Phase 3 — shared data (6 modules)

- `:core:analytics`
- `:core:database`
- `:core:datastore`
- `:core:network`
- `:core:notifications`
- `:core:data`

Convert dependency order: analytics / database / datastore / network / notifications, then data. Retain scopes and lazy image/HTTP setup; expose public facade modules rather than implementations. Introduce application Context qualifier in common (cross-phase integration edit). Bridge old/new qualified context at the active Hilt root and adapt test replacement references atomically. Real module adapters must be separately replaceable in Hilt tests; do not inadvertently include real persistence alongside in-memory bindings. Same flavor module FQNs can preserve demo/prod selection.

Automated: `./gradlew :core:data:testDemoDebugUnitTest :core:datastore:testDemoDebugUnitTest :core:network:testDemoDebugUnitTest :app:assembleDemoDebug :app:assembleProdDebug`; relevant database device tests using configured managed-device task after verifying task availability. Manual: complete onboarding → follow topic → verify feed → bookmark → Bookmarks → restart app → verify persisted selection/bookmark/theme; search populated content; offline/online indicator recovery; images load. Prod service notifications require Phase 5 integration validation.

## Phase 4 — all feature modules (11 modules)

All five feature API modules and six implementation modules. Migrate topic's API convention misuse explicitly. Common factory transport/API contract and app composition wiring may require small cross-phase edits in core:navigation and app. Supply feature factories from the **existing Hilt-owned application dependencies** via a temporary app adapter until the final app cutover; do not instantiate an independent singleton Dagger graph in parallel. Pure Dagger constructs the VMs through owner-aware factory contracts; Hilt ViewModel metadata must be removed for migrated VMs.

ForYou/Interests need both runtime NavKey and per-VM SavedStateHandle; Search also needs saved state. A suitable design is Dagger assisted handle/key factories wrapped in ViewModelProvider.Factory using CreationExtras. Topic must retain its explicit ID key. Keep Navigation3 entry decorators and scopes. Temporary runner/test helper adaptations are owned by Phase 5 but may be prerequisites here; no screen should depend on a future, unavailable factory.

Automated: affected `:feature:<name>:impl:testDemoDebugUnitTest` for bookmarks/foryou/interests/topic/search/settings, consuming app builds for demo/prod, targeted UI/screenshot tests where available. Add owner/key, assisted argument and saved-state restoration checks. Manual: For You/onboarding; Interests → topic A → back → topic B; tablet list/detail if available; bookmark/unbookmark/undo; Search → type → open result → back; Settings → update preference. Rotate/recreate with query/detail open; verify state and back stack. Use app's existing deep-link URL shape from notification constants for deep-link checks.

## Phase 5 — application, sync, and test integration (11 modules)

- `:app`
- `:app-nia-catalog`
- `:benchmarks`
- `:core:data-test`
- `:core:datastore-test`
- `:core:testing`
- `:core:ui`
- `:sync:work`
- `:sync:sync-test`
- `:ui-test-hilt-manifest`
- `:build-logic:convention`

Create one final AppComponent and activity subcomponent; switch NiaApplication and MainActivity, MainActivityViewModel factory, sync WorkerFactory/entry lookup and prod messaging service together so no split singleton graph exists. Keep DelegatingWorker identity and work name/data keys to support persisted scheduled work. Replace four fake replacement modules and runner/test activity with explicit test graphs that install fakes instead of production modules; ensure test graph is ready before UI launch. Remove temporary adapters and Hilt feature/build conventions only when the last consumer is gone. Review catalog runtime baseline, docs and packaging metadata. Remaining unused dependency removal follows Phase 7 approval rule if not already removed within authorized module migration.

Automated: `./gradlew :app:assembleDemoDebug :app:assembleProdDebug testDemoDebugUnitTest :core:common:test :lint:test`; relevant app/sync/UI device tests and screenshot verification (no baseline generation). Manual: fresh and existing-data startup, complete journey from Phases 2–4, background/relaunch, deep-link opening, sync completion/retry, and prod message-triggered sync where an appropriate environment exists. App-nia-catalog and benchmark/profile source consumers are verification-only unless actual dependency cleanup requires changes.

## Conditions for concrete execution plans

Commands above are intended Gradle targets inferred from current conventions/source; task availability and device environment must be checked when executing. No new test run or coverage measurement was performed in discovery. Exact file-edit sequences and final design choices are to be refined before each migration phase, with all prerequisites and retention entries accounted for. Full behavior parity remains the acceptance criterion, not merely successful compilation.
