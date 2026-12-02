# Temporary solution register — Phase 4

Phase 4 implementation, automated/device checks and both-app runnable smoke passed from starting HEAD 1bb9c73f05d7c4e7444a56f1bd398a597fddea82. All six Phase 4 user manual journeys explicitly passed: 0 failed, 0 pending, 0 skipped. Phase 4 is complete within the agreed scope. Excluded checks remain unverified, and carried temporary entries remain active until their removal gates pass. Prior phase records below are historical; their acceptance is not inherited. Both apps must remain runnable after every phase; see verification-strategy.md and the Phase 4 report.

| ID | Planned sites / mechanism | Reason and lifetime rule | Owner / removal condition | Status |
|---|---|---|---|---|
| T01 | app and sync/work includeDagger; automatic interop-dagger; retired in native shared modules | Annotation/runtime compatibility; no independent singleton owner | Phase 6: last app foreign annotation/type/generated consumer gone; no Metro interop config/artifact | Active |
| T02 | App/sync and inherited feature DaggerConventionPlugin processing; retired in native shared modules, Room KSP retained | Only compilations still requiring Dagger-generated factories/roots | Phase 3–6: exact last consumer removed; native compilation passes | Active |
| T03 | Remaining app/feature map modules and SyncWorkerModule; shared container composition native | Keep explicit assembly across module boundaries | Phase 4/5: native containers replace every legacy include | Active |
| T04 | Remaining app/feature/worker javax injection/provider/Activity scope sites; two app dagger.Lazy sites after shared network conversion | Preserve qualifiers, graph caching and deferred initialization | Phase 4/5: native consumers and graph scope checks pass | Active |
| T05 | app/build.gradle.kts enableKClassToClassMapKeyInterop at production/test root compilation | Preserve existing seven ClassKey entries and deferred Class-keyed creator map through root cutover; no new graph owner | Phase 5: native map producers/consumer/tests agree, remove flag | Active in Phase 3 |
| T06 | Native DispatchersModule replaces the forwarding adapter; LegacyDispatchersModule and MetroDispatchersGraph deleted | Direct native IO/Default values preserve behavior; no second graph | Native common graph tests and app/test graph compilation passed in shell-115; no source references to retired pilot | Removed in Phase 4 |
| T07 | Any additional root/test/source-set adapter | Add only when needed; log exact site and graph ownership | Named owner phase and consumer-based removal condition required | Reserved; not active |

For each introduced entry add exact file/declaration, phase/commit, mechanism, scope owners, alternatives, runtime smoke evidence, blockers, deletion test and final status. Planned → active → removed/native replacement. Report every carried entry after each phase. Never close solely because a phase ended.

## Permanent scope classification — not a temporary workaround

E01: Firebase Performance 21.0.3 remains unchanged, including Dagger/Javax/Jakarta dependencies it requires. The user explicitly confirmed this. Remove project-owned Dagger DI/compilers/interop while preserving required third-party transitives. E01 is a permanent accepted dependency boundary, not migration debt to remove later. Do not investigate replacement SDKs or exclude dependencies to achieve a zero-artifact claim.

E02: RootPlugin/Badging javax injection is Gradle service injection, not application DI. Keep it and classify it in the final audit.

## Phase 2 active implementation record

- T01: core/common/build.gradle.kts enables includeDagger via MetroPluginExtension; root plugin alias and MetroConventionPlugin load Metro 1.6.0. Remove interop after last foreign consumer in Phase 6.
- T02: existing Dagger convention/main/test processors remain authoritative for all existing components, including common test roots. Metro generates only the new dispatcher pilot graph; no competing component generation.
- T03/T04: LegacyDispatchersModule retains dagger.Module/Provides and existing javax Dispatcher qualifier. Scope-free IO/Default values only; no app singleton duplication. Native replacement in Phase 4.
- T06: DispatchersModule forwards to MetroDispatchersGraph, which consumes only LegacyDispatchersModule. Delete forwarding adapter/legacy module/standalone graph in Phase 3/4 after native graph assembly. CommonGraphTest passed boundary identity and existing graph-local scope checks.
- Build integration correction: Metro 1.6.0 plugin artifacts target Java 21 and cannot be placed on convention compileClasspath targeting Java 17. The convention references only the plugin ID; root apply-false plugin classpath supplies it at runtime. No Java/Kotlin target change or compatibility suppression. Initial compile failure retained in Phase 2 report.

Both apps passed API 37 startup/core interaction smoke. See [Phase 2 report](../reports/Phase2_migration.report.md) for exact files, tests, dependency reports and runtime evidence. User manual acceptance passed: 6/6 journeys, no failures or skips. Phase 2 complete.

## Phase 3 active work

Starting HEAD 733dc4ae5869ae2241f576578549161816f9a14d, clean experiment/metro. T01 extended to app and sync:work root compilations, plus core:database, core:datastore, core:network, core:analytics, core:datastore-test and core:testing upstream provider processing. The latter test modules were added after a real within-graph fake-storage sharing regression; AppGraphTest then passed. Native annotation conversion remains Phase 4. T05 enabled only in app to retain the existing Class-keyed ViewModel creator map. All roots/Activity child move to native graph/factory APIs; legacy binding lifetimes remain graph-owned through interop.

T09 — removed during Phase 3: an experimental stable @JvmName on the internal DataStore provider resolved factory lookup but did not resolve the wider Provider<Context> code-generation failure. It was removed. Final integration applies Metro/interop to Database, DataStore and Network together; demo app/shared test/sync device-test graph compilation passes without the name bridge (shell-84). Provider implementations, visibility, storage names and qualifiers remain unchanged. Native bindings stay Phase 4.

T02 update: removed explicit common kspTest, app kspTest/kspAndroidTest and sync kspAndroidTest Dagger compiler declarations after source audit found only Metro test graph declarations. Main Dagger processing remains for upstream legacy constructors/modules/member injectors/assisted factories; Metro alone generates roots. Resolved reports in shell-104 confirm all three common/app/sync test processor classpaths still contain dagger-compiler:2.59 through inherited main ksp inputs. Explicit declarations were redundant; T02 remains active until those owners retire processing. No zero-processor claim.

Phase 3 automated and both-app runnable gates passed, including real-device Activity recreation and delegated sync. All six user manual journeys explicitly passed; Phase 3 is complete. Excluded checks remain unverified. See [Phase 3 report](../reports/Phase3_migration.report.md). T01–T06 and T08 remain active; T07 reserved; T09 removed. No new service-scope adapter or toolchain override.

## T08 — interop-selected runtime versions

Active in Phase 2: Metro interop 1.6.0 selects Dagger runtime 2.60.1 and Kotlin stdlib/common 2.4.20. Declared Dagger compiler 2.59 and Kotlin compiler 2.3.0 remain unchanged. App prodReleaseRuntimeClasspath guard records the reviewed changes. Catalog guard was unchanged in Phase 2; in Phase 3 analytics processing now brings the same five Metro coordinates and Dagger/stdlib version replacements into Catalog. Both guards passed after reviewing this actual delta. No forced versions/exclusions. Phase 6 owns re-audit when interop is removed: retire this selection as migration debt, distinguish remaining SDK-required Dagger paths, and review actual resolved guards. E01 Firebase Performance 21.0.3 remains unchanged.

## Phase 4 active work

Authorized from clean HEAD 1bb9c73f05d7c4e7444a56f1bd398a597fddea82. Convert shared Module/Binds/Provides/Inject/qualifier/scope sites to native Metro; remove shared Dagger processing/interop when no foreign consumers remain. Root scope and AppInfrastructureModule integration edits are necessary to consume native shared containers. Use AppScope/SingleIn for shared application lifetimes; ApplicationScope remains the CoroutineScope qualifier. Replace shared dagger.Lazy with Kotlin Lazy while retaining deferred construction. T06 retired: both pilot files deleted and public DispatchersModule is a direct native BindingContainer. Shared tests and root/test compilation passed. Existing Activity scope, feature map/provider/assisted sites and SyncWorker assisted factory remain Phase 5; app/sync interop and their main processors remain tracked under T01/T02/T04/T05 until those consumers are converted. No behavior/toolchain/Firebase/storage change or new bridge introduced. T01/T02 retired in common, analytics, data/data-test, database, datastore/datastore-test, domain, network, notifications, testing and sync-test; verify native runtime and Room-only processor reports. App/sync/feature interop/processing remains.

Automatic approval review rejected attempted annotation/binding edits to NiaWorkerFactory and SyncWorkerModule because those sites belong to Phase 5. Both files remain unchanged; their current Dagger interop path is retained rather than bypassing review. This is a scoped deferral, not an unresolved Phase 4 build defect.

Catalog guard now removes Dagger, the three Metro interop artifacts and both injection API artifacts; stdlib/common resolves back to 2.3.0. Metro runtime/runtime-jvm 1.6.0 remains. App guard/runtime selections are unchanged while app/sync interop remains. T08 stays active only for remaining interop consumers; no dependency exclusions/forced versions.
