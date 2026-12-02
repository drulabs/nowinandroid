# Temporary solution register — Phase 3

Phase 2 is complete; starting HEAD 57f59137ce8f60df2b002d57a85b72b93b889d39. Metro build wiring, dispatcher interop and automated checks passed; both apps passed runnable smoke. User manual acceptance passed: 6/6 journeys, no failures or skips. Both apps must remain runnable after every phase; see verification-strategy.md.

| ID | Planned sites / mechanism | Reason and lifetime rule | Owner / removal condition | Status |
|---|---|---|---|---|
| T01 | Metro convention includeDagger; automatic interop-dagger | Annotation/runtime compatibility; no independent singleton owner | Phase 6: last app foreign annotation/type/generated consumer gone; no Metro interop config/artifact | Active |
| T02 | DaggerConventionPlugin; module KSP and test processor inputs | Only compilations still requiring Dagger-generated factories/roots | Phase 3–6: exact last consumer removed; native compilation passes | Active |
| T03 | Existing Module/facade binding containers and graph composition | Keep explicit assembly across module boundaries | Phase 4/5: native containers replace every legacy include | Active |
| T04 | App DI javax qualifiers/scopes/providers; four dagger.Lazy type sites | Preserve qualifiers, graph caching and deferred initialization | Phase 4/5: native consumers and graph scope checks pass | Active |
| T05 | app/build.gradle.kts enableKClassToClassMapKeyInterop at production/test root compilation | Preserve existing seven ClassKey entries and deferred Class-keyed creator map through root cutover; no new graph owner | Phase 5: native map producers/consumer/tests agree, remove flag | Active in Phase 3 |
| T06 | core:common dispatcher legacy module + Metro graph + public Dagger-facing DispatchersModule adapter | Phase 2 real-path pilot; only static dispatcher values, no scoped service duplication | Phase 3/4: root includes native dispatcher providers, delete forwarding adapter/standalone pilot graph | Active |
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
