# Initial module phase assignments

Based on current settings.gradle.kts: 34 main module includes plus the included convention module. This is a settings-based assignment, not a full source/consumer audit. Phase 1 must verify every row and expand build/test dependencies. Every module participates in Phase 1 discovery and final verification; primary phases below identify implementation or focused verification ownership.

| Primary phase | Modules | Intended work |
|---|---|---|
| 2 | :build-logic:convention | Metro convention/plugin wiring and interop policy; retire Dagger convention in Phase 6 |
| 3 | :app | Production/test roots, application and Activity graph ownership; feature map conversion in Phase 5 |
| 4 | :core:analytics, :core:common, :core:data, :core:data-test, :core:database, :core:datastore, :core:datastore-test, :core:domain, :core:network, :core:notifications, :core:testing, :sync:sync-test | Native shared bindings and fake containers |
| 5 | :feature:foryou:impl, :feature:interests:impl, :feature:bookmarks:impl, :feature:topic:impl, :feature:search:impl, :feature:settings:impl, :sync:work | Creator maps, assisted factories, worker/service integration |
| 6 | :app-nia-catalog, :benchmarks, :core:datastore-proto, :core:designsystem, :core:model, :core:navigation, :core:screenshot-testing, :core:ui, :feature:foryou:api, :feature:interests:api, :feature:bookmarks:api, :feature:topic:api, :feature:search:api, :lint | Consumer/build/dependency verification; code edits only if discovery proves necessary |

Counts: 1 convention + 1 app + 12 shared/test-support + 7 feature/sync + 14 verification = 35 under this counting convention. Root aggregators are not modules.

## Cross-phase integration

- CommonGraphTest and sync TestSyncComponent belong to common/sync modules but their roots cut over in Phase 3.
- Shared/feature declarations may need Metro plugin application earlier than their native conversion, so Metro can consume them reliably.
- App graph composition changes alongside Phase 4/5 containers/factories.
- core:navigation's map representation may need a Phase 5 edit even though it otherwise requires verification only.
- Gradle root/catalog/settings and dependency guard files are cross-cutting configuration, not additional modules.

Record each actual cross-phase edit with reason and cleanup owner. Do not convert this provisional matrix into a completion claim.
