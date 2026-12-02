# Phase 6 resolved metadata audit

2026-12-03, starting HEAD 7fe4a7caf2d5e96248ae5661eb33ca95fa9a6ab3 with Phase 6 removal edits. Fresh evidence; no previous phase dependency pass inherited.

[Opt-in audit script](phase6-dependency-audit.init.gradle) inspects configurations that are resolvable and whose names end in compileClasspath, runtimeClasspath or processorClasspath (case insensitive). It traverses metadata resolution results, reports Dagger/Hilt/Metro interop/injection API/Room compiler coordinates and unresolved edges. It does not inspect APK bytecode, download every artifact, audit nonmatching tool configurations or prove unresolved graphs complete.

Main build [shell-176](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-176.log): **624 classpaths across 34 modules**; root plus nine parent projects report zero classpaths (44 project tasks in total). Includes demo/prod, debug/release and extra app build types, local/device-test, Java annotation processor and KSP processor configurations wherever defined. The independent included build [shell-177](/Users/dru/.android/studio/agent/conversations/nowinandroid-9862ed5c402d093ac1b679a25301e9/c507a750-1da7-4ed9-852b-a28683855c5d/session/agent/shell-logs/shell-177.log) adds **4 convention classpaths**, with validatePlugins passing. Total **628 inspected classpaths**.

## Scope by module

| Module | Classpaths inspected |
|---|---|
| :app | 36 |
| :app-nia-catalog | 12 |
| :benchmarks | 12 |
| :lint | 4 |
| :core:analytics | 18 |
| :core:common | 4 |
| :core:data | 18 |
| :core:data-test | 18 |
| :core:database | 32 |
| :core:datastore | 18 |
| :core:datastore-proto | 4 |
| :core:datastore-test | 18 |
| :core:designsystem | 18 |
| :core:domain | 18 |
| :core:model | 4 |
| :core:navigation | 18 |
| :core:network | 18 |
| :core:notifications | 18 |
| :core:screenshot-testing | 18 |
| :core:testing | 18 |
| :core:ui | 24 |
| :sync:sync-test | 18 |
| :sync:work | 24 |
| :feature:bookmarks:api | 18 |
| :feature:bookmarks:impl | 24 |
| :feature:foryou:api | 18 |
| :feature:foryou:impl | 24 |
| :feature:interests:api | 18 |
| :feature:interests:impl | 24 |
| :feature:search:api | 18 |
| :feature:search:impl | 24 |
| :feature:settings:impl | 24 |
| :feature:topic:api | 18 |
| :feature:topic:impl | 24 |
| :convention (included build) | 4 |

## Findings

- No dagger-compiler, Hilt artifact or Metro interop artifact in the inspected resolved metadata.
- Dagger runtime **2.43.2** occurs only in ten app runtime classpaths: demo/prod Debug, Release, BenchmarkRelease, NonMinifiedRelease and DebugUnitTest. Fresh shell-181 dependencyInsight confirms firebase-perf:21.0.3 → dagger:2.43.2; no direct project DI path. Do not exclude Firebase Performance 21.0.3.
- javax.inject remains in third-party metadata in some configurations. No direct project application DI alias/import remains; Gradle RootPlugin/Badging imports are intentional API service injection (E02).
- All eight database KSP processor classpaths retain **Room compiler 2.8.3**, with no Dagger compiler. Empty Android Java annotation processor configurations are inspected too.
- Included convention compile/runtime/testCompile/testRuntime classpaths have no matched DI artifact or unresolved edge.

## Known unresolved graph

Six reported selectors, all confined to **:app prodDebugAndroidTestRuntimeClasspath**: concurrent-futures-ktx 1.1.0, 1.2.0, strictly 1.1.0; concurrent-futures 1.0.0, 1.1.0, strictly 1.1.0. This matches the pre-migration futures-constraint limitation. Report task success does not establish complete resolution for that configuration; no absence proof is claimed for its unresolved branches. All other inspected configurations report no unresolved dependency edges.

Main audit passed in 1m7s (48 tasks: 45 executed, 3 up-to-date). Included audit/plugin validation passed in 17s (5 tasks: 3 executed, 2 up-to-date). Audit commands use --no-configuration-cache and -Dorg.gradle.unsafe.isolated-projects=false for model inspection only; normal project settings remain unchanged.
