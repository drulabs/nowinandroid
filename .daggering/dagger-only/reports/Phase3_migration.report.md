# Phase 3 migration report

## Status and baseline

- Baseline commit: `82a7da87843a931fe92dadca15fccba15f6e7825`, branch `experiment/pure-dagger`.
- PLAN.md already had uncommitted completion-indicator edits at execution start; preserved. An unrelated dagger-guides.md formatting diff appeared during execution and was not edited by this phase.
- Implementation: complete for planned data binding conversion, with an intentional Hilt compatibility exception in core:data.
- Automated verification: passed for the requested local tests and both app flavor assemblies; formatting passed after import-order fixes; all 12 Room database device tests passed.
- Manual behavior verification: **passed, user-confirmed for all six journeys**. Phase 3 is complete within its planned scope; temporary Hilt compatibility remains tracked for later cleanup.
- No commit/push performed. Phase 4 has not started.

## Modules and architecture

Assigned modules: core:analytics, core:database, core:datastore, core:network, core:notifications and core:data.

Five modules now use the plain Dagger convention and contain no active Hilt code or Gradle dependency/plugin declarations. Core:data's repository modules and monitor context dependencies are converted, but it still hosts the temporary adapters required by the remaining Hilt application/test graph. Its Hilt convention/compiler remains intentional (R01/R02/R03/R08). Do not describe core:data or the whole project as Hilt-free.

### Decisions

1. **Explicit binding facades:** public AnalyticsBindingsModule, DatabaseBindingsModule, NetworkBindingsModule, NotificationsBindingsModule and UserNewsResourceBindingsModule include the existing internal modules. Implementation types remain internal. Flavor-specific modules keep their current same-name demo/prod selection. DataStoreModule and DataModule already have usable public module contracts.
2. **Application context:** added a plain javax.inject NiaApplicationContext qualifier in common. Database, DataStore, network, notifier and data monitors now request it. ApplicationContextHiltModule provides it from Hilt's existing application context, preserving the actual Context instance. Sync's remaining Hilt-qualified consumer is unchanged.
3. **One active singleton graph:** converted modules are included into the existing Hilt graph; no independent application Dagger component is created. Existing scope annotations, unscoped repositories, lazy HTTP/ImageLoader construction, database name, DataStore file/migrations and flow behavior are unchanged.
4. **Independent test replacements:** DataHiltModule installs DataModule; DataStoreHiltModule installs DataStoreModule. Fake modules now replace these adapters. Neither real binding set is hidden inside the nonreplaceable SharedBindingsHiltModule, which includes only analytics/database/network/notification/user-news bindings.
5. **Adapter location:** adapters remain in core:data so app and shared test helpers can reach them. Datastore-test now explicitly depends on core:data to name DataStoreHiltModule. This is temporary coupling, scheduled for removal with explicit test graphs.
6. **Mixed-module processor setting:** core:data locally enables `dagger.hilt.disableModulesHaveInstallInCheck=true` while pure Dagger modules and Hilt adapters coexist. This avoids adding Hilt annotations back to the pure binding modules. It is scoped to this module and must be removed with its Hilt compiler. [Official Hilt flag documentation](https://dagger.dev/hilt/flags.html).
7. **Explicit AndroidX dependency:** removing Hilt exposed notifications' reliance on transitive AndroidX Core. Added an explicit androidx.core.ktx dependency; no behavior changes or library upgrade.
8. **Copyright preference:** all five new source files omit AOSP attribution. Spotless Kotlin license-header steps now run only when source already contains Copyright, preserving existing headers while not adding them to newly authored files. Kotlin formatting remains enabled; existing source headers were retained. No formatting Apply task or shell-based source edits were used.

## Files affected

### Created

- [core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/di/NiaApplicationContext.kt](/Users/dru/gitbase/nowinandroid/core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/di/NiaApplicationContext.kt)
- [core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/DataHiltModule.kt](/Users/dru/gitbase/nowinandroid/core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/DataHiltModule.kt)
- [core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/DataStoreHiltModule.kt](/Users/dru/gitbase/nowinandroid/core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/DataStoreHiltModule.kt)
- [core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/SharedBindingsHiltModule.kt](/Users/dru/gitbase/nowinandroid/core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/SharedBindingsHiltModule.kt)
- [core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/ApplicationContextHiltModule.kt](/Users/dru/gitbase/nowinandroid/core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/ApplicationContextHiltModule.kt)

### Modified

- [core/analytics/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/analytics/build.gradle.kts)
- [core/database/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/database/build.gradle.kts)
- [core/datastore/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/datastore/build.gradle.kts)
- [core/network/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/network/build.gradle.kts)
- [core/notifications/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/notifications/build.gradle.kts)
- [core/analytics/src/demo/kotlin/com/google/samples/apps/nowinandroid/core/analytics/AnalyticsModule.kt](/Users/dru/gitbase/nowinandroid/core/analytics/src/demo/kotlin/com/google/samples/apps/nowinandroid/core/analytics/AnalyticsModule.kt)
- [core/analytics/src/prod/kotlin/com/google/samples/apps/nowinandroid/core/analytics/AnalyticsModule.kt](/Users/dru/gitbase/nowinandroid/core/analytics/src/prod/kotlin/com/google/samples/apps/nowinandroid/core/analytics/AnalyticsModule.kt)
- [core/database/src/main/kotlin/com/google/samples/apps/nowinandroid/core/database/di/DaosModule.kt](/Users/dru/gitbase/nowinandroid/core/database/src/main/kotlin/com/google/samples/apps/nowinandroid/core/database/di/DaosModule.kt)
- [core/database/src/main/kotlin/com/google/samples/apps/nowinandroid/core/database/di/DatabaseModule.kt](/Users/dru/gitbase/nowinandroid/core/database/src/main/kotlin/com/google/samples/apps/nowinandroid/core/database/di/DatabaseModule.kt)
- [core/datastore/src/main/kotlin/com/google/samples/apps/nowinandroid/core/datastore/di/DataStoreModule.kt](/Users/dru/gitbase/nowinandroid/core/datastore/src/main/kotlin/com/google/samples/apps/nowinandroid/core/datastore/di/DataStoreModule.kt)
- [core/network/src/main/kotlin/com/google/samples/apps/nowinandroid/core/network/di/NetworkModule.kt](/Users/dru/gitbase/nowinandroid/core/network/src/main/kotlin/com/google/samples/apps/nowinandroid/core/network/di/NetworkModule.kt)
- [core/network/src/demo/kotlin/com/google/samples/apps/nowinandroid/core/network/di/FlavoredNetworkModule.kt](/Users/dru/gitbase/nowinandroid/core/network/src/demo/kotlin/com/google/samples/apps/nowinandroid/core/network/di/FlavoredNetworkModule.kt)
- [core/network/src/prod/kotlin/com/google/samples/apps/nowinandroid/core/network/di/FlavoredNetworkModule.kt](/Users/dru/gitbase/nowinandroid/core/network/src/prod/kotlin/com/google/samples/apps/nowinandroid/core/network/di/FlavoredNetworkModule.kt)
- [core/notifications/src/demo/kotlin/com/google/samples/apps/nowinandroid/core/notifications/NotificationsModule.kt](/Users/dru/gitbase/nowinandroid/core/notifications/src/demo/kotlin/com/google/samples/apps/nowinandroid/core/notifications/NotificationsModule.kt)
- [core/notifications/src/prod/kotlin/com/google/samples/apps/nowinandroid/core/notifications/NotificationsModule.kt](/Users/dru/gitbase/nowinandroid/core/notifications/src/prod/kotlin/com/google/samples/apps/nowinandroid/core/notifications/NotificationsModule.kt)
- [core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/DataModule.kt](/Users/dru/gitbase/nowinandroid/core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/DataModule.kt)
- [core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/UserNewsResourceRepositoryModule.kt](/Users/dru/gitbase/nowinandroid/core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/UserNewsResourceRepositoryModule.kt)
- [core/notifications/src/main/kotlin/com/google/samples/apps/nowinandroid/core/notifications/SystemTrayNotifier.kt](/Users/dru/gitbase/nowinandroid/core/notifications/src/main/kotlin/com/google/samples/apps/nowinandroid/core/notifications/SystemTrayNotifier.kt)
- [core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/util/ConnectivityManagerNetworkMonitor.kt](/Users/dru/gitbase/nowinandroid/core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/util/ConnectivityManagerNetworkMonitor.kt)
- [core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/util/TimeZoneMonitor.kt](/Users/dru/gitbase/nowinandroid/core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/util/TimeZoneMonitor.kt)
- [core/data/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/data/build.gradle.kts)
- [core/data-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/test/TestDataModule.kt](/Users/dru/gitbase/nowinandroid/core/data-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/test/TestDataModule.kt)
- [core/datastore-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/datastore/test/TestDataStoreModule.kt](/Users/dru/gitbase/nowinandroid/core/datastore-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/datastore/test/TestDataStoreModule.kt)
- [build-logic/convention/src/main/kotlin/com/google/samples/apps/nowinandroid/Spotless.kt](/Users/dru/gitbase/nowinandroid/build-logic/convention/src/main/kotlin/com/google/samples/apps/nowinandroid/Spotless.kt)
- [core/datastore-test/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/datastore-test/build.gradle.kts)

Public facades were added to existing module files; they did not require new flavor source files. Migration records updated separately: this report, PLAN.md, retention register, discovery inventory status, findings and index. Phase 1 measurements remain historical.

### Deleted

None.

## Dependencies and retained compatibility

- Replaced nowinandroid.hilt with nowinandroid.dagger in analytics, database, datastore, network and notifications. Thus their direct Hilt runtime/compiler/plugin wiring is removed.
- Kept core:data's Hilt convention, which supplies Dagger processing while its temporary Hilt adapters remain. Do not apply two processors merely to label the module migrated.
- Added core:common dependency to database for the context qualifier; AndroidX Core directly to notifications; core:data to datastore-test for the replacement adapter.
- Kept Room compiler/KSP, normal Dagger runtime/compiler, javax.inject, all existing Hilt catalog entries still used elsewhere, and the existing common dispatcher/scope adapters.
- Core:data and test helpers can still expose Hilt transitively. Root app, feature factories, sync/service and test-bootstrap conversion belong to later phases.
- Cleanup targets: remove all six core:data Hilt adapter files (including the two from Phase 2), retarget explicit fake composition, remove the local Hilt processor flag and dependency/plugin wiring at Phase 5 cutover. Phase 6 reviews any remaining blockers; Phase 7 approval governs remaining unused dependency cleanup.

## Automated verification

### Main validation command

```text
./gradlew :core:data:testDemoDebugUnitTest :core:datastore:testDemoDebugUnitTest :core:network:testDemoDebugUnitTest :app:assembleDemoDebug :app:assembleProdDebug :app:testDemoDebugUnitTest :feature:interests:impl:testDemoDebugUnitTest spotlessCheck --continue --console=plain
```

The local test tasks, both APK assemblies, and app/Interests Hilt integration tests passed. The command exited 1 solely for six Spotless task failures on import ordering in changed files. Imports were then corrected using IDE file edits; no assertions or screenshot baselines were changed.

The earlier attempt without Spotless exposed notifications' missing explicit AndroidX Core dependency. That attempt was stopped after the failure to avoid continuing obsolete work; it is not counted as a pass. The corrected run above validated the fix.

### Final formatting and device command — passed

```text
./gradlew spotlessCheck :core:database:connectedDemoDebugAndroidTest --continue --console=plain
```

Exit 0, BUILD SUCCESSFUL in 29s. All formatting checks passed; **12 tests started and 12 finished successfully on Pixel_10_Pro_XL(AVD), Android 17**. These are the existing database instrumentation tests; they validate Room/DAO behavior, not every app journey.

`git diff --check` passed. Logs are shell-11.log (initial interrupted attempt), shell-12.log (successful tests/builds with formatting failures), and shell-13.log (final formatting/device pass) in the Android Studio session shell logs. Normal module test reports are under each module's build/reports. No new coverage measurement was made.

### Validation limits

No broad performance benchmark, production backend/message-delivery test, or complete device UI regression suite was run. Existing app behavior parity still requires the manual checks below. Historical ForYou screenshot failures were neither modified nor claimed fixed; that suite was not run. No screenshot baselines were generated.

## Final Hilt residue verification

IDE grep pattern `(?i)hilt`, separately across all six module directories including Gradle scripts:

| Module        | Result                                                                                                                  |
|---------------|-------------------------------------------------------------------------------------------------------------------------|
| analytics     | No matches                                                                                                              |
| database      | No matches                                                                                                              |
| datastore     | No matches                                                                                                              |
| notifications | No matches                                                                                                              |
| network       | Only unchanged news.json article content/URLs; no DI/Gradle matches                                                     |
| data          | Six documented Hilt adapter files, Hilt convention and temporary processor flag/comment; unchanged test-fixture strings |

Data adapters: ApplicationContextHiltModule, CoroutineScopesHiltModule, DataHiltModule, DataStoreHiltModule, DispatchersHiltModule and SharedBindingsHiltModule. All are required by the intermediate app/test graph and tracked under R01–R03/R08. Changed fake replacements in core:data-test and core:datastore-test remain Hilt-based (R07). News/fixture strings were preserved to avoid changing content.

Existing core common/model/domain/navigation and other modules were not globally scrubbed. Generated/build output, Git history and historical migration prose are outside active-code residue assertions. No whole-project zero-Hilt claim is made.

## Manual validation — passed (user-confirmed)

Keep existing app data; do not uninstall/clear storage just to test. Use the newly built demoDebug app, plus prodDebug where your normal backend configuration supports it.

| Journey                     | Actions                                                                                              | Expected result                                                                          |
|-----------------------------|------------------------------------------------------------------------------------------------------|------------------------------------------------------------------------------------------|
| Existing data and launch    | Launch with existing data. If onboarding is still shown, choose/follow topics and continue normally. | Same loading/feed behavior; existing selections and preferences preserved.               |
| Follow and feed             | Interests → follow/unfollow a topic → For You → topic details → Back.                                | Feed and followed state update consistently, without duplicates or stuck loading.        |
| Bookmark persistence        | Bookmark an article → Bookmarks → restart app → verify bookmark → remove/undo as usual.              | Bookmark state persists and undo behaves as before.                                      |
| Settings persistence        | Change theme/settings → restart app.                                                                 | Saved settings apply and persist; no accidental recreation of the DataStore or database. |
| Search                      | Search for existing content → open a result → Back → repeat search/recent queries.                   | Results and recent-search behavior match baseline.                                       |
| Images and offline recovery | Check feed images; briefly disconnect connectivity → use cached content → reconnect.                 | Images/cached content and offline indication behave as before; normal updates recover.   |

The user confirmed that all six journeys above passed. These checks cover the new qualifier path, unchanged storage/network bindings and repository flows. IDE context also reports a successful app build/run. Device/API and manually tested flavor were not specified; no additional production messaging coverage is inferred.

## Concerns and cleanup ledger

- C3-01 / Phase 5: remove core:data Hilt adapters and module-local InstallIn-check flag only when app/test graphs explicitly include pure module sets. R01–R03 remain active.
- C3-02 / Phase 5: remove datastore-test → core:data coupling with the explicit test graph conversion; its purpose is only adapter replacement lookup.
- C3-03 / Phases 4–5: keep fake data/store replacements separate from SharedBindingsHiltModule; avoid accidental real/fake duplicate bindings.
- C3-04 / resolved: the user completed all six documented manual journeys and confirmed they passed.
- C3-05 / later review: license-header checks intentionally skip headerless Kotlin files per user preference; existing headers and formatting still checked.

## User inputs

- Authorized Phase 3 execution after Phase 2 automated/manual completion.
- Requested no AOSP copyright attribution in newly generated files; honored for this phase.
- Manual Phase 3 results: "Manual verification complete, all 6 phase 3 journeys passed."
- Outcome: Phase 3 closed with automated and manual verification passed. Phase 4 requires a separate execution request.
