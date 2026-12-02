# Module phase assignments — Phase 1

## Phase 8 — reusable skill complete

Explicitly authorized 2026-12-03 after accepted/committed Phase 7, starting from clean HEAD ec0204ea948b288d27def2a49c327fe31196b681. Created the generic [Dagger-to-Metro migration skill](../skills/dagger-to-metro-migration/SKILL.md), two references and four reporting templates. Structural validation, relative links, generic-content scan and local scenario review passed; no independent trial migration is claimed. See [Phase 8 report](../reports/Phase8_migration.report.md) and [final addendum](../reports/Final_migration.report.md). Only documentation/skill files changed: Phase 7 runnable evidence and Phase 6 removal audit/temporary closure are carried, not rerun. No new temporary DI entry or application manual pass. Prior failures, exclusions and unresolved audit branches remain unchanged. Earlier phase sections below are historical.

## Phase 7 — complete within the agreed scope

Authorized 2026-12-03 after accepted/committed/pushed Phase 6, clean starting HEAD ad47764a15f2ab5887ebed89f6c8197719dd3093. Final local matrix completed with the same three historical ForYou screenshot failures; other selected suites/builds/app screenshot verification/guards/formatting passed or were up-to-date as recorded. Fresh Activity recreation (1), delegated sync (1), in-memory Room (12) tests and both-app startup/core smoke passed on API 37. The user explicitly reported all six Phase 7 journeys PASS: 6 passed, 0 failed, 0 pending, 0 skipped. Results are specific to Phase 7; Phase 6 acceptance is not inherited. Phase 7 and the code migration are complete within the agreed scope. Phase 6 removal/628-classpath audit and temporary closure are carried from unchanged application/build inputs, not new Phase 7 executions. Phase 8 is deferred. See [Phase 7 report](../reports/Phase7_migration.report.md) and [final migration report](../reports/Final_migration.report.md). Earlier phase entries below are historical.

## Phase 6 — complete within the agreed scope

Authorized on 2026-12-03 from clean HEAD 7fe4a7caf2d5e96248ae5661eb33ca95fa9a6ab3. Unused Dagger convention/registration/catalog aliases removed; README/AGENTS DI metadata reconciled. Fresh metadata audit covers 628 compile/runtime/processor classpaths, including the convention build. No Dagger compiler/Hilt/Metro interop match; app SDK-owned Dagger runtime remains, Room KSP and Gradle javax service injection remain. The known app prod Android-test futures limitation persists. Normal builds, app/navigation tests, both guards/formatting, selected real-device recreation/delegated sync and fresh both-app runnable smoke passed. Common tests were up-to-date, not freshly executed. All temporary DI entries are closed with removal/native or never-activated evidence. The user explicitly reported all six Phase 6 manual journeys PASS: 6 passed, 0 failed, 0 pending, 0 skipped. Phase 6 is complete within the agreed scope. Results are specific to Phase 6; Phase 5 acceptance is not inherited. Historical ForYou failures and excluded checks retain their status. Phase 7 and skill creation are not started. See [Phase 6 report](../reports/Phase6_migration.report.md). Earlier phase entries below are historical.

## Phase 5 — complete within the agreed scope

Actual Phase 5 owners: six feature implementation modules (bookmarks, foryou, interests, search, settings, topic), app and sync:work. Integration: core:navigation factory/tests, Interests list/detail test map literals and build-logic AndroidFeatureImplConventionPlugin. Feature convention now supplies Metro; app/sync no longer apply Dagger or enable interop. Catalog remains a downstream runnable/guard check. No reassignment of Phase 6's unused convention/registration/catalog deletion, included-build audit or final dependency review; no toolchain/storage/navigation redesign.

Authorized from clean committed HEAD bc878f55d61fdedccd2f0b9bf496d972ea3b5660. Native feature/framework/worker conversion and coordinated KClass creator-map changes are implemented. App demo/prod and Catalog builds, selected tests, both guards and formatting passed; real-device recreation/delegated sync and both-app runnable smoke passed. Three historical ForYou screenshot failures remain failures. The user explicitly reported all six Phase 5 manual journeys PASS: 0 failed, 0 pending, 0 skipped. Phase 5 is complete within the agreed scope; excluded checks and historical screenshot failures remain unverified/failed respectively. Phase 6 deletion/audit and reusable skill creation are not started. See [Phase 5 report](../reports/Phase5_migration.report.md). Earlier phase descriptions below are historical.


34 main Gradle modules plus :build-logic:convention = 35. All 38 Gradle scripts (including settings and root) were read. Every module participates in discovery and final verification. One primary phase per row; cross-phase integration is explicitly listed. Counts below refer to the 87 matching Kotlin files, not entire module source counts.

| Module | Primary phase | DI integration / work | Direct project edges from build script |
|---|---|---|---|
| :app-nia-catalog | 6 | No DI convention; 0 matching Kotlin files; consumer verification | implementation:core.designsystem; implementation:core.ui |
| :app | 3 | Direct Dagger convention; 12 matching Kotlin files; root/test cutover | implementation:feature.interests.api; implementation:feature.interests.impl; implementation:feature.foryou.api; implementation:feature.foryou.impl; implementation:feature.bookmarks.api; implementation:feature.bookmarks.impl; implementation:feature.topic.api; implementation:feature.topic.impl; implementation:feature.search.api; implementation:feature.search.impl; implementation:feature.settings.impl; implementation:core.common; implementation:core.navigation; implementation:core.ui; implementation:core.designsystem; implementation:core.data; implementation:core.domain; implementation:core.model; implementation:core.analytics; implementation:core.notifications; implementation:sync.work; testImplementation:core.dataTest; testImplementation:core.datastoreTest; testImplementation:core.testing; testImplementation:sync.syncTest; androidTestImplementation:core.testing; androidTestImplementation:core.dataTest; androidTestImplementation:core.datastoreTest; androidTestImplementation:sync.syncTest |
| :benchmarks | 6 | No DI convention; 0 matching Kotlin files; consumer verification | None declared in script; convention/library edges still apply |
| :build-logic:convention | 2 | No DI convention; 4 matching Kotlin files; Metro convention and final retirement | None declared in script; convention/library edges still apply |
| :core:analytics | 4 | Direct Dagger convention; 4 matching Kotlin files; native bindings/factories | None declared in script; convention/library edges still apply |
| :core:common | 4 | Direct Dagger convention; 5 matching Kotlin files; native bindings/factories | None declared in script; convention/library edges still apply |
| :core:data-test | 4 | Direct Dagger convention; 8 matching Kotlin files; native bindings/factories | api:core.data |
| :core:data | 4 | Direct Dagger convention; 10 matching Kotlin files; native bindings/factories | api:core.common; api:core.database; api:core.datastore; api:core.network; implementation:core.analytics; implementation:core.notifications; testImplementation:core.datastoreTest; testImplementation:core.testing |
| :core:database | 4 | Direct Dagger convention; 2 matching Kotlin files; native bindings/factories | api:core.model; implementation:core.common |
| :core:datastore-proto | 6 | No DI convention; 0 matching Kotlin files; consumer verification | None declared in script; convention/library edges still apply |
| :core:datastore-test | 4 | Direct Dagger convention; 1 matching Kotlin files; native bindings/factories | implementation:core.common; implementation:core.datastore |
| :core:datastore | 4 | Direct Dagger convention; 3 matching Kotlin files; native bindings/factories | api:core.datastoreProto; api:core.model; implementation:core.common; testImplementation:core.datastoreTest |
| :core:designsystem | 6 | No DI convention; 0 matching Kotlin files; consumer verification | testImplementation:core.screenshotTesting |
| :core:domain | 4 | Direct Dagger convention; 3 matching Kotlin files; native bindings/factories | api:core.data; api:core.model; testImplementation:core.testing |
| :core:model | 6 | No DI convention; 0 matching Kotlin files; consumer verification | None declared in script; convention/library edges still apply |
| :core:navigation | 6 | No DI convention; 0 matching Kotlin files; consumer verification | None declared in script; convention/library edges still apply |
| :core:network | 4 | Direct Dagger convention; 5 matching Kotlin files; native bindings/factories | api:core.common; api:core.model |
| :core:notifications | 4 | Direct Dagger convention; 4 matching Kotlin files; native bindings/factories | api:core.model; implementation:core.common |
| :core:screenshot-testing | 6 | No DI convention; 0 matching Kotlin files; consumer verification | implementation:core.designsystem |
| :core:testing | 4 | Direct Dagger convention; 2 matching Kotlin files; native bindings/factories | api:core.analytics; api:core.common; api:core.data; api:core.model; api:core.notifications |
| :core:ui | 6 | No DI convention; 0 matching Kotlin files; consumer verification | api:core.analytics; api:core.designsystem; api:core.model; androidTestImplementation:core.testing |
| :feature:bookmarks:api | 6 | No DI convention; 0 matching Kotlin files; consumer verification | None declared in script; convention/library edges still apply |
| :feature:bookmarks:impl | 5 | Inherited Dagger convention; 2 matching Kotlin files; native bindings/factories | implementation:core.data; implementation:feature.bookmarks.api; implementation:feature.topic.api; testImplementation:core.testing; androidTestImplementation:core.testing |
| :feature:foryou:api | 6 | No DI convention; 0 matching Kotlin files; consumer verification | api:core.navigation |
| :feature:foryou:impl | 5 | Inherited Dagger convention; 2 matching Kotlin files; native bindings/factories | implementation:core.domain; implementation:core.notifications; implementation:feature.foryou.api; implementation:feature.topic.api; testImplementation:core.testing; androidTestImplementation:core.testing |
| :feature:interests:api | 6 | No DI convention; 0 matching Kotlin files; consumer verification | None declared in script; convention/library edges still apply |
| :feature:interests:impl | 5 | Inherited Dagger convention; 2 matching Kotlin files; native bindings/factories | implementation:core.domain; implementation:feature.topic.api; implementation:feature.interests.api; testImplementation:core.testing; testImplementation:feature.topic.impl; androidTestImplementation:core.testing |
| :feature:search:api | 6 | No DI convention; 0 matching Kotlin files; consumer verification | implementation:core.domain |
| :feature:search:impl | 5 | Inherited Dagger convention; 2 matching Kotlin files; native bindings/factories | implementation:core.domain; implementation:feature.interests.api; implementation:feature.search.api; implementation:feature.topic.api; testImplementation:core.testing; androidTestImplementation:core.testing |
| :feature:settings:impl | 5 | Inherited Dagger convention; 2 matching Kotlin files; native bindings/factories | implementation:core.data; testImplementation:core.testing |
| :feature:topic:api | 6 | No DI convention; 0 matching Kotlin files; consumer verification | None declared in script; convention/library edges still apply |
| :feature:topic:impl | 5 | Inherited Dagger convention; 2 matching Kotlin files; native bindings/factories | implementation:core.data; implementation:feature.topic.api; testImplementation:core.testing; androidTestImplementation:core.testing |
| :lint | 6 | No DI convention; 0 matching Kotlin files; consumer verification | None declared in script; convention/library edges still apply |
| :sync:sync-test | 4 | Direct Dagger convention; 2 matching Kotlin files; native bindings/factories | implementation:core.data; implementation:sync.work |
| :sync:work | 5 | Direct Dagger convention; 10 matching Kotlin files; native bindings/factories | implementation:core.analytics; implementation:core.common; implementation:core.data; implementation:core.notifications; androidTestImplementation:core.datastoreTest; androidTestImplementation:core.dataTest; androidTestImplementation:core.network; androidTestImplementation:sync.syncTest; androidTestImplementation:core.testing |

## Dependency order and integration ownership

- Phase 2 pilot: build-logic + core:common dispatcher bindings. Apply Metro to common and introduce a temporary Dagger-facing dispatcher adapter; app retains its authoritative Dagger singleton root. No other singleton graph is introduced.
- Phase 3: app production and shared test roots, Activity child, common's two test roots, sync device-test root, bootstrap consumers and test runners. Apply Metro to upstream DI modules as needed before native conversion; retain generated Dagger factories only while still consumed.
- Phase 4: common → database/datastore/network/analytics/notifications → data → domain; data-test/datastore-test/testing/sync-test containers change with their consumers. Root composition edits in app are necessary at each container boundary. Preserve Room processor and proto generation.
- Phase 5: six feature modules + app creator map + core:navigation Class/KClass lookup/test changes + sync factories. Module owner remains Phase 5 even when root wiring was done in Phase 3.
- Phase 6: app and Catalog dependency guard baselines, all direct/inherited convention consumers, root plugin classpath, catalog declarations. Keep Firebase Performance and required transitives. Catalog depends on core:ui → core:analytics; no direct DI convention is needed for Catalog itself.
- Verification-only feature APIs may have transitive data/domain dependencies; no need to apply Metro merely because a dependency uses it. Graph/annotation-declaring compilations require the plugin; plain consumers do not necessarily do so.
- Included-build plugin source compiles for JVM 17, while the current Gradle daemon runs JDK 21. Phase 2 corrected the proposed compile-classpath route: root apply-false supplies Metro at runtime; the convention references only its plugin ID. Do not apply Metro to Gradle service-injection classes.

Baseline commands and per-phase checks: verification-strategy.md. All phase boundaries must leave both applications runnable. This assignment is the discovered execution route; implementation results may refine it with recorded reasons.

## Phase 2 update

Build logic and core:common dispatcher pilot implemented. Common keeps Dagger processors for existing roots; Metro owns only the new graph. Shared native conversion remains Phase 4, root conversion Phase 3. Both apps build and run; user manual acceptance passed (6/6 journeys); Phase 2 complete.

See [Phase 2 report](../reports/Phase2_migration.report.md) for commands, evidence and remaining acceptance.

## Phase 3 update

Root cutover spans app, common test roots and sync device-test root. Early integration applies Metro/interop to core:database, core:datastore, core:network, core:analytics, core:datastore-test and core:testing to preserve upstream provider metadata/ownership. Their native binding conversion remains Phase 4. Existing explicit module/fake selections and parent/child contracts are preserved. Class map conversion stays Phase 5; T05 is active until then. Catalog remains a consumer, with runtime guard changes inherited from analytics.

See [Phase 3 report](../reports/Phase3_migration.report.md).

## Phase 4 update

Native conversion implemented for core:common, analytics, data, data-test, database, datastore, datastore-test, domain, network, notifications, testing and sync:sync-test. These modules now apply Metro without the Dagger convention or includeDagger; Room processing remains in database. Sync work service dependencies/containers and TestSyncComponent's scope are native, while NiaWorkerFactory/SyncWorkerModule/SyncWorker assisted work remains Phase 5 with sync interop intact. Necessary integration edits convert AppInfrastructureModule and production/test root scope to native AppScope. Existing primary phase assignments remain; no Phase 5 execution.

See [Phase 4 report](../reports/Phase4_migration.report.md).
