# Verification strategy

Status: proposed matrix; exact tasks, available devices and manual scope must be established in Phase 1. No Metro checks have run.

## Mandatory runnable-app gate after every phase

Both `:app` and `:app-nia-catalog` must remain buildable, installable and runnable after every phase, with demo/prod app configurations preserved. A broken application blocks phase completion; fixing it cannot be deferred to a later migration phase.

At the end of each implementation phase, build relevant variants, install and launch both applications on a supported device/emulator, and exercise agreed startup/core navigation smoke journeys plus the changed DI path. Record variants, device/API, startup/crashes, journey results and evidence. A successful build alone is insufficient.

For discovery, review and documentation-only phases with unchanged application/build inputs, recent applicable runtime evidence may be carried forward with its original date/checkout and limitations. Never label carried evidence as a new run. If runtime verification is unavailable, the gate remains pending; stop and ask the user for direction.

## Automated evidence

| Area                | Planned evidence                                                                                                                     |
|---------------------|--------------------------------------------------------------------------------------------------------------------------------------|
| Build               | App assembleDemoDebug and assembleProdDebug; Catalog debug/release as applicable; local and Android test graph compilation           |
| Baseline regression | Existing affected local suites; compare known ForYou failures with pre-change evidence                                               |
| Graph identity      | Same app-scoped instance across consumers, distinct Activity child ownership and test graph isolation                                |
| ViewModels          | Existing owner/key behavior, deferred creators, assisted navigation inputs, CreationExtras and saved-state restoration               |
| Work                | Explicit factory construction and delegated sync reaching success on supported device; persisted wrapper/input identity source audit |
| Storage             | Room/DataStore tests and existing-data startup without clearing application storage                                                  |
| UI                  | App verifyRoborazziDemoDebug; supported-device navigation tests; preserve ignored tests honestly                                     |
| Build hygiene       | Relevant dependency guards and formatting checks; no screenshot baselines generated locally                                          |
| Removal             | Source/build audit plus resolved production/test/processor/included-build classpath checks                                           |

Use actual discovered Gradle task names. Candidate commands include ./gradlew :app:assembleDemoDebug :app:assembleProdDebug and ./gradlew :app:verifyRoborazziDemoDebug; confirm availability and add exact module test tasks in Phase 1. Run build/test commands sequentially. Use the Android tooling skill only if its device/CLI workflow is actually needed later.

Run baseline before edits, focused checks per phase and a final post-cleanup matrix. Record executed/cached/up-to-date counts where meaningful. A cached task is not a fresh execution claim.

## Proposed manual journeys — confirm scope in Phase 1

1. Existing-data launch: follows, bookmarks, preferences and feed persist after upgrade.
2. Navigation/features: For You, Interests, Topic, Search, Bookmarks and Settings work; back-stack behavior remains.
3. Lifecycle/deep links: recreation, destination arguments, Topic ownership and restoration behave as before.
4. Sync/offline recovery: refresh, offline display, reconnection and worker completion.
5. Fresh startup/onboarding: initial graph and first sync work on separate test data/device without destroying existing-data evidence.
6. Catalog: launch and sample components behave as before.
7. Production messaging, real backend retry, process death and performance: discuss feasibility and required scope; do not presume previous skips apply.

At each applicable phase, provide concrete paths and expected behavior, then record individual results and observations. If user feedback is required but missing, acceptance is pending.

## Result handling

Separate migration regressions from reproducible baseline failures. Do not weaken assertions, ignore new failures, reset storage or rewrite visual baselines to pass. An unavailable device/backend remains a limitation requiring an explicit acceptance decision.

Maintain exact command, checkout, variant, device/API, exit code, result counts, log path, warnings and cache state. Audit exclusions must be named. Historical reports are prior evidence and never a substitute for claimed Metro execution.
