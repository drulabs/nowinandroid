# Findings and pending decisions

## Observed baseline

- Branch experiment/metro; HEAD 4cfa68daade91195af31791fb0a17cb1666b1865; clean before planning files.
- Catalog: Dagger 2.59, Kotlin 2.3.0, KSP 2.3.4, AGP 9.3.2.
- DaggerConventionPlugin applies KSP and adds Dagger runtime/compiler.
- AppComponent has explicit modules, singleton scope and qualified Context factory input.
- ActivityComponent is an Activity-scoped child with an Activity input and MainActivity member injection.
- TestAppComponent explicitly selects fake binding modules and exposes graph-local repositories.
- NiaViewModelFactory already delegates ownership/reuse to AndroidX and passes CreationExtras.
- Current settings/source use Navigation3. Earlier generic project instructions mentioning Navigation2 must not drive an unrelated navigation change.
- NiaWorkerFactory delegates SyncWorker creation to an assisted factory.
- IDE searches found additional roots in CommonGraphTest and TestSyncComponent; full inspection pending.
- Gradle plugin implementation code also imports javax.inject; classify this separately from app DI.

## User decisions

- Complete Dagger removal is the final target.
- Metro Dagger interop is temporary.
- Temporary solutions require a removal ledger.
- Each phase and the overall migration require reports.
- Skill creation is last, after migration completion. No skill created during planning.
- Stop and ask if questions arise; do not make unstated assumptions.
- This turn authorizes planning records only.

## Pending Phase 1 investigations

| ID | Investigation | Resolution required before |
|---|---|---|
| D01 | Exact published Metro version compatible with current Kotlin/AGP and test compilation | Build changes |
| D02 | Native binding-container composition and Activity graph-extension route in that release | Graph changes |
| D03 | Real interop pilot boundary with shared instance ownership | Phase 2 |
| D04 | Class versus KClass map keys and deferred provider representation | Factory changes |
| D05 | Native assisted parameter matching and framework member injection details | Factory/root changes |
| D06 | Full Gradle/source-set graph and processor consumer inventory | Processor removal |
| D07 | Baseline commands, available devices and manual acceptance scope | Phase acceptance |

These are technical discovery tasks, not selected implementation decisions. If evidence leaves multiple materially different choices or requires a toolchain/behavior change, stop and ask.

## Risks and historical evidence

The prior migration reports record three ForYou baseline failures, an ignored navigation test, Android 17 input incompatibility and accepted limitations around production messaging, backend retry, full process death and performance. These are historical observations only. Reproduce or explicitly carry forward credible evidence; agree current skips with the user instead of inheriting them silently.

Primary risks: duplicate singleton ownership across an interop boundary; premature processor removal; unsupported module inclusion assumptions; eager ViewModel creation; scope leakage into Activity dependencies; mismatched map keys/assisted inputs; accidental production/fake aggregation; persisted worker incompatibility; untested source sets.

No implementation builds or tests have been run for Metro.
