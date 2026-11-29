# Phase 4 migration report

## Status and baseline

- Baseline: `5e069c8484662712b2cb2b20b7f2f828bf8b5779`, branch `experiment/pure-dagger`; working tree clean and branch aligned with origin when execution started.
- Implementation: all 11 assigned feature modules converted or verified. Six feature ViewModels use plain Dagger factories; all feature source/build Hilt references are removed.
- Automated verification: both app flavors assembled; core navigation, five feature suites and app local tests passed. ForYou has three screenshot failures whose test names match the historical baseline. Final formatting and API 31 device verification passed (app navigation: 11 passed/one existing ignored; Interests: three passed). The Android 17 attempt failed in AndroidX test input reflection, recorded below.
- Manual behavior verification: **passed, user-confirmed for all six journeys, with no observable behavioural changes**. Phase 4 is complete within its planned scope. Known test failures/limitations and temporary compatibility remain documented for later review/cleanup.
- No commit/push performed. Phase 5 has not started.

## Scope and decisions

Assigned: feature:foryou:api/impl, feature:interests:api/impl, feature:bookmarks:api/impl, feature:topic:api/impl, feature:search:api/impl and feature:settings:impl. Four API modules needed verification only; topic:api needed removal of its implementation convention.

1. **Lifecycle remains owned by AndroidX/Navigation3.** `niaViewModel` uses the current LocalViewModelStoreOwner, its default CreationExtras and ViewModelProvider. Navigation entry decorators are unchanged. The graph supplies creators; it does not retain or directly return ViewModel instances outside the owner's store.
2. **Saved state and runtime arguments are explicit.** ForYou and Interests assisted factories now accept SavedStateHandle plus the existing typed NavKey; Search uses an assisted handle factory. Creator modules obtain handles with createSavedStateHandle from the owner's extras. Topic keeps its existing assisted topic ID and explicit ID key. Bookmarks and Settings keep Inject constructors, deferred through Provider until the owner requests a new instance.
3. **Dagger map composition.** Each implementation contributes one NiaViewModelCreator using Provides/IntoMap/ClassKey. The core navigation factory dispatches exact ViewModel classes with a descriptive error for a missing registration. Map entries hold deferred providers/factories, not singleton ViewModels. No dagger.android dependency or library upgrade was added.
4. **One existing dependency graph.** Temporary app FeatureViewModelsHiltModule includes the six ordinary Dagger modules and provides the common factory from the current Hilt root. MainActivity and the existing HiltComponentActivity expose that factory through NiaViewModelFactoryOwner. These small app/helper/core-navigation/build-logic edits are Phase 4 integration prerequisites, although their primary owning phases differ. MainActivityViewModel, application/service/worker bootstrap and JankStats remain unchanged Hilt responsibilities for Phase 5.
5. **Tests no longer require feature Hilt setup.** ForYou screenshot rendering uses the ordinary test application. Interests' five compact/expanded list/detail/back assertions run with ComponentActivity and an explicit factory override. Its fixtures are seeded deterministic in-memory repositories (two named topics, empty news and user data) instead of Hilt-injected fake repositories; original navigation/pane assertions and width qualifiers are retained.
6. **Copyright preference.** The nine new Kotlin files omit AOSP copyright attribution. Existing file headers remain. Formatting corrections used IDE edits; no baseline images were generated and no source file was edited through shell commands.

The factory implementation follows [AndroidX ViewModel factory/CreationExtras guidance](https://developer.android.com/topic/libraries/architecture/viewmodel/viewmodel-factories) and retains [Navigation3 entry state ownership](https://developer.android.com/guide/navigation/navigation-3/save-state). The project-specific map/host transport is our implementation choice.

## Files affected

### Created source and test files

- [core/navigation/src/main/kotlin/com/google/samples/apps/nowinandroid/core/navigation/NiaViewModelFactory.kt](/Users/dru/gitbase/nowinandroid/core/navigation/src/main/kotlin/com/google/samples/apps/nowinandroid/core/navigation/NiaViewModelFactory.kt)
- [feature/bookmarks/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/bookmarks/impl/BookmarksViewModelModule.kt](/Users/dru/gitbase/nowinandroid/feature/bookmarks/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/bookmarks/impl/BookmarksViewModelModule.kt)
- [feature/foryou/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/foryou/impl/ForYouViewModelModule.kt](/Users/dru/gitbase/nowinandroid/feature/foryou/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/foryou/impl/ForYouViewModelModule.kt)
- [feature/interests/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/interests/impl/InterestsViewModelModule.kt](/Users/dru/gitbase/nowinandroid/feature/interests/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/interests/impl/InterestsViewModelModule.kt)
- [feature/search/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/search/impl/SearchViewModelModule.kt](/Users/dru/gitbase/nowinandroid/feature/search/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/search/impl/SearchViewModelModule.kt)
- [feature/settings/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/settings/impl/SettingsViewModelModule.kt](/Users/dru/gitbase/nowinandroid/feature/settings/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/settings/impl/SettingsViewModelModule.kt)
- [feature/topic/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/topic/impl/TopicViewModelModule.kt](/Users/dru/gitbase/nowinandroid/feature/topic/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/topic/impl/TopicViewModelModule.kt)
- [app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/FeatureViewModelsHiltModule.kt](/Users/dru/gitbase/nowinandroid/app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/FeatureViewModelsHiltModule.kt)
- [core/navigation/src/test/kotlin/com/google/samples/apps/nowinandroid/core/navigation/NiaViewModelFactoryTest.kt](/Users/dru/gitbase/nowinandroid/core/navigation/src/test/kotlin/com/google/samples/apps/nowinandroid/core/navigation/NiaViewModelFactoryTest.kt)

### Modified source and build files

- [build-logic/convention/src/main/kotlin/AndroidFeatureImplConventionPlugin.kt](/Users/dru/gitbase/nowinandroid/build-logic/convention/src/main/kotlin/AndroidFeatureImplConventionPlugin.kt)
- [core/navigation/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/navigation/build.gradle.kts)
- [feature/bookmarks/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/bookmarks/impl/BookmarksViewModel.kt](/Users/dru/gitbase/nowinandroid/feature/bookmarks/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/bookmarks/impl/BookmarksViewModel.kt)
- [feature/foryou/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/foryou/impl/ForYouViewModel.kt](/Users/dru/gitbase/nowinandroid/feature/foryou/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/foryou/impl/ForYouViewModel.kt)
- [feature/interests/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/interests/impl/InterestsViewModel.kt](/Users/dru/gitbase/nowinandroid/feature/interests/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/interests/impl/InterestsViewModel.kt)
- [feature/search/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/search/impl/SearchViewModel.kt](/Users/dru/gitbase/nowinandroid/feature/search/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/search/impl/SearchViewModel.kt)
- [feature/settings/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/settings/impl/SettingsViewModel.kt](/Users/dru/gitbase/nowinandroid/feature/settings/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/settings/impl/SettingsViewModel.kt)
- [feature/topic/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/topic/impl/TopicViewModel.kt](/Users/dru/gitbase/nowinandroid/feature/topic/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/topic/impl/TopicViewModel.kt)
- [feature/bookmarks/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/bookmarks/impl/BookmarksScreen.kt](/Users/dru/gitbase/nowinandroid/feature/bookmarks/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/bookmarks/impl/BookmarksScreen.kt)
- [feature/search/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/search/impl/SearchScreen.kt](/Users/dru/gitbase/nowinandroid/feature/search/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/search/impl/SearchScreen.kt)
- [feature/settings/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/settings/impl/SettingsDialog.kt](/Users/dru/gitbase/nowinandroid/feature/settings/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/settings/impl/SettingsDialog.kt)
- [feature/topic/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/topic/impl/TopicScreen.kt](/Users/dru/gitbase/nowinandroid/feature/topic/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/topic/impl/TopicScreen.kt)
- [feature/foryou/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/foryou/impl/navigation/ForYouEntryProvider.kt](/Users/dru/gitbase/nowinandroid/feature/foryou/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/foryou/impl/navigation/ForYouEntryProvider.kt)
- [feature/interests/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/interests/impl/navigation/InterestsEntryProvider.kt](/Users/dru/gitbase/nowinandroid/feature/interests/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/interests/impl/navigation/InterestsEntryProvider.kt)
- [feature/topic/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/topic/impl/navigation/TopicEntryProvider.kt](/Users/dru/gitbase/nowinandroid/feature/topic/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/topic/impl/navigation/TopicEntryProvider.kt)
- [feature/foryou/impl/build.gradle.kts](/Users/dru/gitbase/nowinandroid/feature/foryou/impl/build.gradle.kts)
- [feature/interests/impl/build.gradle.kts](/Users/dru/gitbase/nowinandroid/feature/interests/impl/build.gradle.kts)
- [feature/topic/api/build.gradle.kts](/Users/dru/gitbase/nowinandroid/feature/topic/api/build.gradle.kts)
- [app/src/main/kotlin/com/google/samples/apps/nowinandroid/MainActivity.kt](/Users/dru/gitbase/nowinandroid/app/src/main/kotlin/com/google/samples/apps/nowinandroid/MainActivity.kt)
- [ui-test-hilt-manifest/src/main/kotlin/com/google/samples/apps/nowinandroid/uitesthiltmanifest/HiltComponentActivity.kt](/Users/dru/gitbase/nowinandroid/ui-test-hilt-manifest/src/main/kotlin/com/google/samples/apps/nowinandroid/uitesthiltmanifest/HiltComponentActivity.kt)
- [ui-test-hilt-manifest/build.gradle.kts](/Users/dru/gitbase/nowinandroid/ui-test-hilt-manifest/build.gradle.kts)
- [feature/foryou/impl/src/test/kotlin/com/google/samples/apps/nowinandroid/feature/foryou/impl/ForYouScreenScreenshotTests.kt](/Users/dru/gitbase/nowinandroid/feature/foryou/impl/src/test/kotlin/com/google/samples/apps/nowinandroid/feature/foryou/impl/ForYouScreenScreenshotTests.kt)
- [feature/interests/impl/src/test/kotlin/com/google/samples/apps/nowinandroid/interests/impl/InterestsListDetailScreenTest.kt](/Users/dru/gitbase/nowinandroid/feature/interests/impl/src/test/kotlin/com/google/samples/apps/nowinandroid/interests/impl/InterestsListDetailScreenTest.kt)

### Deleted

None.

### Migration records

This report, PLAN.md, discovery index, findings, Hilt inventory execution status and retention register. Phase 1 measurements and source locations remain historical.

## Dependency changes and retained Hilt

- Shared feature implementation convention applies nowinandroid.dagger instead of nowinandroid.hilt and no longer adds AndroidX Hilt ViewModel Compose.
- Removed explicit Hilt testing from ForYou/Interests; Interests uses the standard Compose test manifest instead of the Hilt helper and no longer depends on core:data-test.
- Topic API now uses only the feature API convention, removing its accidental implementation/Hilt/Compose build wiring.
- Added explicit core:navigation access in the implementation convention; core:navigation exposes lifecycle ViewModel Compose and declares its Robolectric test dependencies. The existing test helper declares core:navigation for the owner contract.
- No shared version-catalog alias/version was deleted. The Hilt Compose alias/version is now a cleanup candidate; other Hilt entries still have application/sync/test consumers. Final shared cleanup follows the plan's Phase 7 approval step.
- Direct feature Hilt use is removed. Dependencies through core:data and shared test infrastructure may still expose Hilt transitively; this is not a claim that the entire resolved feature/application graph is Hilt-free.
- **R04 active:** app FeatureViewModelsHiltModule and factory field injection into the two Activity hosts. Phase 5 must include the same feature modules in explicit app/test components, provide NiaViewModelFactory there, replace host injection, then delete this adapter. Do not create a second application singleton graph.
- **R07/R08:** app/helper/runner and fake replacements remain Hilt-based; feature implementation convention and feature tests no longer need them directly. R01–R03 and R05–R06 remain as previously tracked.

## Automated verification

### Builds and local tests

```text
./gradlew :app:assembleDemoDebug :app:assembleProdDebug :core:navigation:testDemoDebugUnitTest :feature:bookmarks:impl:testDemoDebugUnitTest :feature:foryou:impl:testDemoDebugUnitTest :feature:interests:impl:testDemoDebugUnitTest :feature:topic:impl:testDemoDebugUnitTest :feature:search:impl:testDemoDebugUnitTest :feature:settings:impl:testDemoDebugUnitTest :app:testDemoDebugUnitTest --continue --console=plain
```

Exit 1 after 5m 1s. Both app assemblies and all listed test tasks except ForYou passed. Three new core-navigation tests verify store/key reuse and isolation, onCleared, saved-state restoration into a fresh owner and missing-creator diagnostics. Interests' five list/detail/back tests passed with the explicit factory setup.

ForYou: 18 cases completed, 15 passed, three failed:
- forYouScreenPopulatedAndLoading_dark
- forYouScreenPopulatedAndLoading
- forYouScreenPopulatedFeed

These same three test names were recorded as failing before migration. The current failures are AssertionErrors in the screenshot checks; identical pixel differences were not independently established. No assertions/baselines were changed to force a pass. This command is not reported as fully successful.

### Connected Android 17 attempt

```text
./gradlew spotlessCheck :app:connectedDemoDebugAndroidTest :feature:interests:impl:connectedDemoDebugAndroidTest --continue --console=plain
```

Exit 1. Both device test tasks failed with AndroidX test setup/input reflection error `NoSuchMethodException: android.hardware.input.InputManager.getInstance []` on Pixel_10_Pro_XL(AVD), Android 17. These results do not validate UI behavior. Spotless additionally found two blank-line issues in SearchViewModel/MainActivity; both were corrected using IDE edits. No production or dependency change was made to work around the device test failure.

### API 31 retry and final formatting

The repository's shorthand task pixel6api31aospDebugAndroidTest was ambiguous between demo/prod, so that attempt stopped at task selection before running tests. Retried with explicit variants:

```text
./gradlew spotlessCheck :app:pixel6api31aospDemoDebugAndroidTest :feature:interests:impl:pixel6api31aospDemoDebugAndroidTest --continue --console=plain
```

Exit 0, **BUILD SUCCESSFUL in 2m 28s**. All Spotless checks passed. On the Gradle-managed API 31 Pixel 6, app navigation reported 12 tests, zero failures and one existing ignored multiple-back-stack test (11 passed); all three Interests instrumentation tests passed. The five compact/expanded Interests list/detail tests are separate local Robolectric tests and also passed in the first command. Gradle installed the required API 31 system image; no project dependency or SDK version setting was changed. Nonfatal SDK device-table warnings appeared during setup.

`git diff --check` passed after implementation/record updates. Final inspection found only the intended source/build and migration-record edits; nothing was staged or committed.

Logs: shell-17.log (builds/local tests), shell-18.log (connected/format attempt), shell-19.log (ambiguous task), shell-20.log (explicit API 31 retry), in the Android Studio conversation's session/agent/shell-logs directory. Standard reports are under each module's build/reports. No coverage percentage was measured.

## Final Hilt residue verification

IDE case-insensitive grep `(?i)hilt` across the complete feature directory, including all 11 modules' Gradle scripts, returned **no matches** after migration. The six former Hilt ViewModel annotations, seven Compose lookup calls, feature test setup and convention-supplied Hilt integration are replaced. Existing four API modules required no source edits; topic API configuration was corrected.

The app adapter/host and existing app/helper Hilt bootstrap are intentional residues outside the feature group, tracked above and in the retention register. Historical discovery/docs are retained.

## Manual verification — passed, user-confirmed

Use existing application data. Run the newly built demoDebug app without uninstalling or clearing storage; use prodDebug only with the normal configured backend.

| Journey                  | Actions                                                                                                                                                                                                    | Expected result                                                                                        |
|--------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|--------------------------------------------------------------------------------------------------------|
| For You and onboarding   | Launch; if onboarding appears, follow topics/continue normally. Scroll feed, switch tabs and return.                                                                                                       | Same feed, selection and scroll/back-stack behavior; no duplicate content or loading stall.            |
| Interests and topic IDs  | Interests → topic A → Back → topic B → Back. Repeat A; on a tablet/wide window, check list/detail if available.                                                                                            | Correct ID/content each time, separate topic state and normal list/detail/back behavior.               |
| Bookmarks                | Bookmark a feed item → Bookmarks → remove → Undo; switch tabs and return.                                                                                                                                  | Same saved state, undo and navigation behavior.                                                        |
| Search and saved state   | Search for existing content → open a topic/result → Back. Rotate with query open, background/return and revisit Search.                                                                                    | Query/results and recent searches behave as before; restored screen has the correct owner/state.       |
| Settings                 | Open Settings from each top-level destination; change a preference, dismiss, relaunch.                                                                                                                     | Correct dialog/return screen and persisted preference; no factory/injection crash.                     |
| Recreation and deep link | Rotate with topic detail open; use Back and switch tabs. Open an existing app notification/deep link with a valid news ID: https://www.nowinandroid.apps.samples.google.com/foryou/{linkedNewsResourceId}. | Same destination, selected item, back stack and state restoration; no duplicate screen or wrong topic. |

### User-reported results

| Journey                  | Result |
|--------------------------|--------|
| For You and onboarding   | Pass   |
| Interests and topic IDs  | Pass   |
| Bookmarks                | Pass   |
| Search and saved state   | Pass   |
| Settings                 | Pass   |
| Recreation and deep link | Pass   |

The user confirmed all six journeys passed and reported **no observable behavioural changes**. Device-wide process death, backend/message delivery and performance verification are explicitly not claimed. The targeted saved-state owner test remains separate from device-wide process-death validation. No additional device/variant coverage is inferred from this feedback.

## Concerns and follow-up

- All six manual journeys passed, as reported by the user, with no observable behavioural changes. Device-wide process death, backend/message delivery and performance verification remain outside the claimed coverage.
- Three historically failing screenshot test names remain unresolved; record their baseline status at final review.
- Android 17 connected UI tests could not validate behavior because of the test input reflection failure. The API 31 retry passed, providing device navigation coverage; Android 17 automated UI compatibility remains an environment/testing concern. Existing ignored app navigation test remains ignored; no assertion/skip was added to bypass a failure.
- Temporary app and test-helper Hilt integration must be removed atomically with Phase 5 explicit graphs; keep creator bindings and intended fake identity consistent.
- CreationExtras runtime arguments are an internal typed-by-call-site contract. Registration/call changes must update together. Existing entry keys and assisted parameter types are retained.
- No unrelated graph, persistence, network, worker identity, UI state logic or Navigation3 decorator changes were made.

## Completion gates

- [x] Feature bindings/factories and callers migrated and integrated into the current app.
- [x] All 11 feature module directories have zero Hilt grep matches, including build scripts.
- [x] Both app flavors assemble; targeted lifecycle/factory and five feature/app local test suites pass.
- [x] Final formatting/API 31 device results reviewed; Android 17 failure and existing ignored test recorded.
- [x] User manual journeys completed and reported; all six passed with no observable behavioural changes.
- [x] Phase 4 complete within scope; known test failures/limitations and temporary Hilt integration remain recorded. Phase 5 awaits separate authorization.
