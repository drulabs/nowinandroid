# Hilt usage inventory

**✅ Final migration status: complete within the agreed verification scope.** All seven phases are complete. The 12 approved Hilt catalog declarations are removed, source/build/resolved-dependency audits found no active Hilt consumer/artifact within the documented scope, and post-cleanup automated checks passed. The user confirmed all six Phase 7 manual journeys passed and recorded no additional observations. R01–R08 are closed. Production messaging remains skipped; actual backend retry was not verified and explicitly deemed unnecessary. Device-wide process death, unverified backend/message delivery and performance remain unclaimed. See the [Phase 7 results](../reports/Phase7_migration.report.md) and [final migration report](../reports/Final_migration.report.md). Earlier summaries below preserve historical evidence.

## Phase 6 review status

The current-source review confirms all earlier runtime/test retention boundaries R01–R07 are removed or replaced. No Hilt API or processor-exception matches were found in Kotlin, no Hilt matches in Gradle scripts, and no active helper/convention wiring. Separate production/test graphs, factory owner/extras integration and preserved worker routing were inspected. Original H001–H109 IDs and locations remain historical evidence, not a current source listing. The [Phase 6 report](../reports/Phase6_migration.report.md) records closure evidence, user decisions and validation limits. Unused catalog declarations remain for Phase 7 approval; the final comprehensive audit is still Phase 7.

## Phase 5 execution status

Explicit application/Activity graphs, the remaining ViewModel factory, worker graph access, service dependency setup and test graphs replace all remaining Hilt API usage. All seven temporary adapter files and the Hilt convention/helper source files are deleted; module/root Gradle consumers and obsolete coverage filters are removed. Kotlin Hilt API and Gradle Hilt searches return zero matches; only two unchanged Kotlin fixture values mention Hilt. App prodRelease and Catalog release runtime baselines have no Hilt artifacts and retain Dagger 2.59. Shared catalog declarations remain unused for Phase 7 approval. Automated checks passed except the same three historical ForYou failures; normal app startup/sync also succeeded. The user confirmed seven manual journeys passed with no observable behavioural changes and explicitly requested skipping production messaging; Phase 5 is complete within the agreed scope and delivery remains unverified. See [Phase 5 report](../reports/Phase5_migration.report.md). Older entries/statuses below preserve discovery and prior-phase history, not current source locations or active retention.

## Phase 4 execution status

All 11 feature modules are converted or verified, with zero case-insensitive Hilt grep matches across the full feature directory including Gradle scripts. Six feature ViewModels use ordinary Dagger creator modules and assisted factories; lifecycle ViewModelProvider/CreationExtras preserve entry stores, arguments and saved state. Feature convention and local test Hilt setup are removed. The app's temporary FeatureViewModelsHiltModule and MainActivity/HiltComponentActivity owner injection are new tracked R04 integration sites outside the feature group, for Phase 5 cleanup. Both app flavors and targeted local suites passed except three historically failing ForYou screenshot test names. Final formatting and API 31 app/Interests device tests passed; Android 17 test-input failure is recorded. All six manual journeys passed, as confirmed by the user, with no observable behavioural changes; Phase 4 is complete within scope. Device-wide process death, backend/message delivery and performance verification are not claimed. See the [Phase 4 report](../reports/Phase4_migration.report.md). Entries below preserve Phase 1 source locations/counts rather than describing current code.

## Phase 3 execution status

Shared-data binding modules now use plain Dagger and the project NiaApplicationContext qualifier. Analytics/database/datastore/network/notifications have no active Hilt source/build declarations. Core:data retains six explicitly tracked adapter files plus its Hilt convention/local processor flag for the intermediate graph (R01–R03/R08). Test data/store replacement targets were updated atomically; news/fixture text is unchanged. See [Phase 3 report](../reports/Phase3_migration.report.md). Automated checks passed, and the user confirmed all six manual journeys passed. Phase 3 is complete within its planned scope. Entries below retain Phase 1 baseline counts and source locations.

## Phase 2 execution status

The entries below preserve Phase 1 source locations and counts as baseline evidence. Common module InstallIn sites, navigation/screenshot-testing Hilt plugin declarations, and design-system HiltTestApplication/testing dependencies are now migrated. Domain uses explicit Dagger processing; model/datastore-proto/lint required verification only. New temporary adapters are in core:data (`DispatchersHiltModule`, `CoroutineScopesHiltModule`), and core:testing's dispatcher replacement targets the former. See [Phase 2 report](../reports/Phase2_migration.report.md) and [retention register](hilt-retention-register.md). All eight assigned module directories have zero source/build Hilt grep matches; all five manual journeys subsequently passed, as confirmed by the user, with equivalent observed behavior and no duplicate content or crashes in either application.

Inspected 2026-11-29. Stable IDs identify files, not annotation counts. All discovered matching locations (imports and repeated uses included) are listed. See [replacement map](pure-dagger-alternatives.md).

Search: case-insensitive `hilt`, supplemented by DI imports, annotations, qualifier/accessor searches, all module Gradle files, and manifest/bootstrap inspection. The IDE did not reliably honor glob exclusions; paths were filtered explicitly. `.daggering` is historical; generated/build output and Git internals are outside handwritten counts.

## H001 — Documentation/metadata

Module: `(root)`; primary phase: 5; source set: `configuration/documentation`.

[.google/packaging.yaml](/Users/dru/gitbase/nowinandroid/.google/packaging.yaml)

- [L39](/Users/dru/gitbase/nowinandroid/.google/packaging.yaml:39): `- JetpackHilt`

Alternative: Update architecture/helper documentation and packaging metadata to verified final DI setup during Phases 5–7; retain historical migration records.

## H002 — Documentation/metadata

Module: `(root)`; primary phase: 5; source set: `configuration/documentation`.

[AGENT.md](/Users/dru/gitbase/nowinandroid/AGENT.md)

- [L13](/Users/dru/gitbase/nowinandroid/AGENT.md:13): `-   **Dependency Injection:** Hilt is used for dependency injection throughout the app, simplifying ...`

Alternative: Update architecture/helper documentation and packaging metadata to verified final DI setup during Phases 5–7; retain historical migration records.

## H003 — Documentation/metadata

Module: `(root)`; primary phase: 5; source set: `configuration/documentation`.

[AGENTS.md](/Users/dru/gitbase/nowinandroid/AGENTS.md)

- [L13](/Users/dru/gitbase/nowinandroid/AGENTS.md:13): `-   **Dependency Injection:** Hilt is used for dependency injection throughout the app, simplifying ...`

Alternative: Update architecture/helper documentation and packaging metadata to verified final DI setup during Phases 5–7; retain historical migration records.

## H004 — Documentation/metadata

Module: `(root)`; primary phase: 5; source set: `configuration/documentation`.

[README.md](/Users/dru/gitbase/nowinandroid/README.md)

- [L86](/Users/dru/gitbase/nowinandroid/README.md:86): `[Hilt](https://developer.android.com/training/dependency-injection/hilt-android).`
- [L92](/Users/dru/gitbase/nowinandroid/README.md:92): `Instead, the production implementations can be replaced with test doubles using Hilt's testing APIs`

Alternative: Update architecture/helper documentation and packaging metadata to verified final DI setup during Phases 5–7; retain historical migration records.

## H005 — Dependency baseline

Module: `:app-nia-catalog`; primary phase: 5; source set: `configuration/documentation`.

[app-nia-catalog/dependencies/releaseRuntimeClasspath.txt](/Users/dru/gitbase/nowinandroid/app-nia-catalog/dependencies/releaseRuntimeClasspath.txt)

- [L117](/Users/dru/gitbase/nowinandroid/app-nia-catalog/dependencies/releaseRuntimeClasspath.txt:117): `com.google.dagger:hilt-android:2.59`
- [L118](/Users/dru/gitbase/nowinandroid/app-nia-catalog/dependencies/releaseRuntimeClasspath.txt:118): `com.google.dagger:hilt-core:2.59`

Alternative: Regenerate dependency-guard baseline from final resolved graph after consumer cleanup; verify Dagger remains and Hilt disappears.

## H006 — Build integration

Module: `:app`; primary phase: 5; source set: `configuration/documentation`.

[app/build.gradle.kts](/Users/dru/gitbase/nowinandroid/app/build.gradle.kts)

- [L24](/Users/dru/gitbase/nowinandroid/app/build.gradle.kts:24): `alias(libs.plugins.nowinandroid.hilt)`
- [L37](/Users/dru/gitbase/nowinandroid/app/build.gradle.kts:37): `// Custom test runner to set up Hilt dependency graph`
- [L110](/Users/dru/gitbase/nowinandroid/app/build.gradle.kts:110): `ksp(libs.hilt.compiler)`
- [L113](/Users/dru/gitbase/nowinandroid/app/build.gradle.kts:113): `debugImplementation(projects.uiTestHiltManifest)`
- [L115](/Users/dru/gitbase/nowinandroid/app/build.gradle.kts:115): `kspTest(libs.hilt.compiler)`
- [L119](/Users/dru/gitbase/nowinandroid/app/build.gradle.kts:119): `testImplementation(libs.hilt.android.testing)`
- [L134](/Users/dru/gitbase/nowinandroid/app/build.gradle.kts:134): `androidTestImplementation(libs.hilt.android.testing)`

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H007 — Dependency baseline

Module: `:app`; primary phase: 5; source set: `configuration/documentation`.

[app/dependencies/prodReleaseRuntimeClasspath.txt](/Users/dru/gitbase/nowinandroid/app/dependencies/prodReleaseRuntimeClasspath.txt)

- [L99](/Users/dru/gitbase/nowinandroid/app/dependencies/prodReleaseRuntimeClasspath.txt:99): `androidx.hilt:hilt-common:1.2.0`
- [L100](/Users/dru/gitbase/nowinandroid/app/dependencies/prodReleaseRuntimeClasspath.txt:100): `androidx.hilt:hilt-lifecycle-viewmodel-compose:1.3.0-alpha02`
- [L101](/Users/dru/gitbase/nowinandroid/app/dependencies/prodReleaseRuntimeClasspath.txt:101): `androidx.hilt:hilt-lifecycle-viewmodel:1.3.0-alpha02`
- [L102](/Users/dru/gitbase/nowinandroid/app/dependencies/prodReleaseRuntimeClasspath.txt:102): `androidx.hilt:hilt-work:1.2.0`
- [L194](/Users/dru/gitbase/nowinandroid/app/dependencies/prodReleaseRuntimeClasspath.txt:194): `com.google.dagger:hilt-android:2.59`
- [L195](/Users/dru/gitbase/nowinandroid/app/dependencies/prodReleaseRuntimeClasspath.txt:195): `com.google.dagger:hilt-core:2.59`

Alternative: Regenerate dependency-guard baseline from final resolved graph after consumer cleanup; verify Dagger remains and Hilt disappears.

## H008 — Test integration

Module: `:app`; primary phase: 5; source set: `androidTest`.

[app/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/ui/NavigationTest.kt](/Users/dru/gitbase/nowinandroid/app/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/ui/NavigationTest.kt)

- [L44](/Users/dru/gitbase/nowinandroid/app/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/ui/NavigationTest.kt:44): `import dagger.hilt.android.testing.HiltAndroidRule`
- [L45](/Users/dru/gitbase/nowinandroid/app/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/ui/NavigationTest.kt:45): `import dagger.hilt.android.testing.HiltAndroidTest`
- [L61](/Users/dru/gitbase/nowinandroid/app/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/ui/NavigationTest.kt:61): `@HiltAndroidTest`
- [L68](/Users/dru/gitbase/nowinandroid/app/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/ui/NavigationTest.kt:68): `val hiltRule = HiltAndroidRule(this)`
- [L100](/Users/dru/gitbase/nowinandroid/app/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/ui/NavigationTest.kt:100): `fun setup() = hiltRule.inject()`

Alternative: Replace Hilt rule/application/activity setup with explicit test graph setup before UI launch; simple render tests may use plain Application. Retain assertions, qualifiers, and injection order.

## H009 — Framework injection

Module: `:app`; primary phase: 5; source set: `main`.

[app/src/main/kotlin/com/google/samples/apps/nowinandroid/MainActivity.kt](/Users/dru/gitbase/nowinandroid/app/src/main/kotlin/com/google/samples/apps/nowinandroid/MainActivity.kt)

- [L52](/Users/dru/gitbase/nowinandroid/app/src/main/kotlin/com/google/samples/apps/nowinandroid/MainActivity.kt:52): `import dagger.hilt.android.AndroidEntryPoint`
- [L65](/Users/dru/gitbase/nowinandroid/app/src/main/kotlin/com/google/samples/apps/nowinandroid/MainActivity.kt:65): `@AndroidEntryPoint`

Alternative: Bind current Activity in an activity subcomponent; inject before field access and explicit by viewModels factory use. Recreate activity graph per Activity; retain splash timing and lazy JankStats.

## H010 — ViewModel

Module: `:app`; primary phase: 5; source set: `main`.

[app/src/main/kotlin/com/google/samples/apps/nowinandroid/MainActivityViewModel.kt](/Users/dru/gitbase/nowinandroid/app/src/main/kotlin/com/google/samples/apps/nowinandroid/MainActivityViewModel.kt)

- [L27](/Users/dru/gitbase/nowinandroid/app/src/main/kotlin/com/google/samples/apps/nowinandroid/MainActivityViewModel.kt:27): `import dagger.hilt.android.lifecycle.HiltViewModel`
- [L34](/Users/dru/gitbase/nowinandroid/app/src/main/kotlin/com/google/samples/apps/nowinandroid/MainActivityViewModel.kt:34): `@HiltViewModel`

Alternative: Remove @HiltViewModel. Use lifecycle-aware ViewModelProvider.Factory backed by Dagger: Search requires CreationExtras saved state, Topic requires assisted ID and per-ID key, MainActivity remains activity-owned. Do not construct VMs outside ViewModelProvider.

## H011 — Application bootstrap

Module: `:app`; primary phase: 5; source set: `main`.

[app/src/main/kotlin/com/google/samples/apps/nowinandroid/NiaApplication.kt](/Users/dru/gitbase/nowinandroid/app/src/main/kotlin/com/google/samples/apps/nowinandroid/NiaApplication.kt)

- [L27](/Users/dru/gitbase/nowinandroid/app/src/main/kotlin/com/google/samples/apps/nowinandroid/NiaApplication.kt:27): `import dagger.hilt.android.HiltAndroidApp`
- [L33](/Users/dru/gitbase/nowinandroid/app/src/main/kotlin/com/google/samples/apps/nowinandroid/NiaApplication.kt:33): `@HiltAndroidApp`

Alternative: Create singleton AppComponent before injected field use and Sync.initialize; explicit member injection replaces generated bootstrap. Preserve ImageLoader dagger.Lazy and ProfileVerifierLogger.

## H012 — Graph/module installation

Module: `:app`; primary phase: 5; source set: `main`.

[app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/JankStatsModule.kt](/Users/dru/gitbase/nowinandroid/app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/JankStatsModule.kt)

- [L26](/Users/dru/gitbase/nowinandroid/app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/JankStatsModule.kt:26): `import dagger.hilt.InstallIn`
- [L27](/Users/dru/gitbase/nowinandroid/app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/JankStatsModule.kt:27): `import dagger.hilt.android.components.ActivityComponent`
- [L30](/Users/dru/gitbase/nowinandroid/app/src/main/kotlin/com/google/samples/apps/nowinandroid/di/JankStatsModule.kt:30): `@InstallIn(ActivityComponent::class)`

Alternative: Keep providers and install module in activity subcomponent with bound Activity; preserve lazy creation and avoid Activity references in singleton graph.

## H013 — Test integration

Module: `:app`; primary phase: 5; source set: `testDemo`.

[app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/NiaAppScreenSizesScreenshotTests.kt](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/NiaAppScreenSizesScreenshotTests.kt)

- [L39](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/NiaAppScreenSizesScreenshotTests.kt:39): `import com.google.samples.apps.nowinandroid.uitesthiltmanifest.HiltComponentActivity`
- [L40](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/NiaAppScreenSizesScreenshotTests.kt:40): `import dagger.hilt.android.testing.HiltAndroidRule`
- [L41](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/NiaAppScreenSizesScreenshotTests.kt:41): `import dagger.hilt.android.testing.HiltAndroidTest`
- [L42](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/NiaAppScreenSizesScreenshotTests.kt:42): `import dagger.hilt.android.testing.HiltTestApplication`
- [L63](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/NiaAppScreenSizesScreenshotTests.kt:63): `@Config(application = HiltTestApplication::class, qualifiers = "w1000dp-h1000dp-480dpi")`
- [L65](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/NiaAppScreenSizesScreenshotTests.kt:65): `@HiltAndroidTest`
- [L72](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/NiaAppScreenSizesScreenshotTests.kt:72): `val hiltRule = HiltAndroidRule(this)`
- [L78](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/NiaAppScreenSizesScreenshotTests.kt:78): `val composeTestRule = createAndroidComposeRule<HiltComponentActivity>()`
- [L97](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/NiaAppScreenSizesScreenshotTests.kt:97): `hiltRule.inject()`

Alternative: Replace Hilt rule/application/activity setup with explicit test graph setup before UI launch; simple render tests may use plain Application. Retain assertions, qualifiers, and injection order.

## H014 — Test integration

Module: `:app`; primary phase: 5; source set: `testDemo`.

[app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/NiaAppStateTest.kt](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/NiaAppStateTest.kt)

- [L32](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/NiaAppStateTest.kt:32): `import dagger.hilt.android.testing.HiltAndroidTest`
- [L33](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/NiaAppStateTest.kt:33): `import dagger.hilt.android.testing.HiltTestApplication`
- [L51](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/NiaAppStateTest.kt:51): `@Config(application = HiltTestApplication::class)`
- [L52](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/NiaAppStateTest.kt:52): `@HiltAndroidTest`

Alternative: Replace Hilt rule/application/activity setup with explicit test graph setup before UI launch; simple render tests may use plain Application. Retain assertions, qualifiers, and injection order.

## H015 — Test integration

Module: `:app`; primary phase: 5; source set: `testDemo`.

[app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/SnackbarInsetsScreenshotTests.kt](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/SnackbarInsetsScreenshotTests.kt)

- [L71](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/SnackbarInsetsScreenshotTests.kt:71): `import com.google.samples.apps.nowinandroid.uitesthiltmanifest.HiltComponentActivity`
- [L72](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/SnackbarInsetsScreenshotTests.kt:72): `import dagger.hilt.android.testing.HiltAndroidRule`
- [L73](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/SnackbarInsetsScreenshotTests.kt:73): `import dagger.hilt.android.testing.HiltAndroidTest`
- [L74](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/SnackbarInsetsScreenshotTests.kt:74): `import dagger.hilt.android.testing.HiltTestApplication`
- [L97](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/SnackbarInsetsScreenshotTests.kt:97): `@Config(application = HiltTestApplication::class, qualifiers = "w1000dp-h1000dp-480dpi")`
- [L99](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/SnackbarInsetsScreenshotTests.kt:99): `@HiltAndroidTest`
- [L106](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/SnackbarInsetsScreenshotTests.kt:106): `val hiltRule = HiltAndroidRule(this)`
- [L112](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/SnackbarInsetsScreenshotTests.kt:112): `val composeTestRule = createAndroidComposeRule<HiltComponentActivity>()`
- [L131](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/SnackbarInsetsScreenshotTests.kt:131): `hiltRule.inject()`

Alternative: Replace Hilt rule/application/activity setup with explicit test graph setup before UI launch; simple render tests may use plain Application. Retain assertions, qualifiers, and injection order.

## H016 — Test integration

Module: `:app`; primary phase: 5; source set: `testDemo`.

[app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/SnackbarScreenshotTests.kt](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/SnackbarScreenshotTests.kt)

- [L44](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/SnackbarScreenshotTests.kt:44): `import com.google.samples.apps.nowinandroid.uitesthiltmanifest.HiltComponentActivity`
- [L45](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/SnackbarScreenshotTests.kt:45): `import dagger.hilt.android.testing.HiltAndroidRule`
- [L46](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/SnackbarScreenshotTests.kt:46): `import dagger.hilt.android.testing.HiltAndroidTest`
- [L47](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/SnackbarScreenshotTests.kt:47): `import dagger.hilt.android.testing.HiltTestApplication`
- [L70](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/SnackbarScreenshotTests.kt:70): `@Config(application = HiltTestApplication::class, qualifiers = "w1000dp-h1000dp-480dpi")`
- [L72](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/SnackbarScreenshotTests.kt:72): `@HiltAndroidTest`
- [L79](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/SnackbarScreenshotTests.kt:79): `val hiltRule = HiltAndroidRule(this)`
- [L85](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/SnackbarScreenshotTests.kt:85): `val composeTestRule = createAndroidComposeRule<HiltComponentActivity>()`
- [L104](/Users/dru/gitbase/nowinandroid/app/src/testDemo/kotlin/com/google/samples/apps/nowinandroid/ui/SnackbarScreenshotTests.kt:104): `hiltRule.inject()`

Alternative: Replace Hilt rule/application/activity setup with explicit test graph setup before UI launch; simple render tests may use plain Application. Retain assertions, qualifiers, and injection order.

## H017 — Build integration

Module: `:build-logic:convention`; primary phase: 5; source set: `configuration/documentation`.

[build-logic/convention/build.gradle.kts](/Users/dru/gitbase/nowinandroid/build-logic/convention/build.gradle.kts)

- [L98](/Users/dru/gitbase/nowinandroid/build-logic/convention/build.gradle.kts:98): `register("hilt") {`
- [L99](/Users/dru/gitbase/nowinandroid/build-logic/convention/build.gradle.kts:99): `id = libs.plugins.nowinandroid.hilt.get().pluginId`
- [L100](/Users/dru/gitbase/nowinandroid/build-logic/convention/build.gradle.kts:100): `implementationClass = "HiltConventionPlugin"`

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H018 — Build integration

Module: `:build-logic:convention`; primary phase: 5; source set: `main`.

[build-logic/convention/src/main/kotlin/AndroidFeatureImplConventionPlugin.kt](/Users/dru/gitbase/nowinandroid/build-logic/convention/src/main/kotlin/AndroidFeatureImplConventionPlugin.kt)

- [L30](/Users/dru/gitbase/nowinandroid/build-logic/convention/src/main/kotlin/AndroidFeatureImplConventionPlugin.kt:30): `apply(plugin = "nowinandroid.hilt")`
- [L43](/Users/dru/gitbase/nowinandroid/build-logic/convention/src/main/kotlin/AndroidFeatureImplConventionPlugin.kt:43): `"implementation"(libs.findLibrary("androidx.hilt.lifecycle.viewModelCompose").get())`

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H019 — Build integration

Module: `:build-logic:convention`; primary phase: 5; source set: `main`.

[build-logic/convention/src/main/kotlin/HiltConventionPlugin.kt](/Users/dru/gitbase/nowinandroid/build-logic/convention/src/main/kotlin/HiltConventionPlugin.kt)

- [L24](/Users/dru/gitbase/nowinandroid/build-logic/convention/src/main/kotlin/HiltConventionPlugin.kt:24): `class HiltConventionPlugin : Plugin<Project> {`
- [L30](/Users/dru/gitbase/nowinandroid/build-logic/convention/src/main/kotlin/HiltConventionPlugin.kt:30): `"ksp"(libs.findLibrary("hilt.compiler").get())`
- [L37](/Users/dru/gitbase/nowinandroid/build-logic/convention/src/main/kotlin/HiltConventionPlugin.kt:37): `"implementation"(libs.findLibrary("hilt.core").get())`
- [L43](/Users/dru/gitbase/nowinandroid/build-logic/convention/src/main/kotlin/HiltConventionPlugin.kt:43): `apply(plugin = "dagger.hilt.android.plugin")`
- [L45](/Users/dru/gitbase/nowinandroid/build-logic/convention/src/main/kotlin/HiltConventionPlugin.kt:45): `"implementation"(libs.findLibrary("hilt.android").get())`

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H020 — Build integration

Module: `:build-logic:convention`; primary phase: 5; source set: `main`.

[build-logic/convention/src/main/kotlin/com/google/samples/apps/nowinandroid/Jacoco.kt](/Users/dru/gitbase/nowinandroid/build-logic/convention/src/main/kotlin/com/google/samples/apps/nowinandroid/Jacoco.kt)

- [L45](/Users/dru/gitbase/nowinandroid/build-logic/convention/src/main/kotlin/com/google/samples/apps/nowinandroid/Jacoco.kt:45): `"**/*_Hilt*.class",`
- [L46](/Users/dru/gitbase/nowinandroid/build-logic/convention/src/main/kotlin/com/google/samples/apps/nowinandroid/Jacoco.kt:46): `"**/Hilt_*.class",`

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H021 — Build integration

Module: `(root)`; primary phase: 5; source set: `configuration/documentation`.

[build.gradle.kts](/Users/dru/gitbase/nowinandroid/build.gradle.kts)

- [L36](/Users/dru/gitbase/nowinandroid/build.gradle.kts:36): `alias(libs.plugins.hilt) apply false`

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H022 — Build integration

Module: `:core:analytics`; primary phase: 3; source set: `configuration/documentation`.

[core/analytics/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/analytics/build.gradle.kts)

- [L19](/Users/dru/gitbase/nowinandroid/core/analytics/build.gradle.kts:19): `alias(libs.plugins.nowinandroid.hilt)`

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H023 — Graph/module installation

Module: `:core:analytics`; primary phase: 3; source set: `demo`.

[core/analytics/src/demo/kotlin/com/google/samples/apps/nowinandroid/core/analytics/AnalyticsModule.kt](/Users/dru/gitbase/nowinandroid/core/analytics/src/demo/kotlin/com/google/samples/apps/nowinandroid/core/analytics/AnalyticsModule.kt)

- [L21](/Users/dru/gitbase/nowinandroid/core/analytics/src/demo/kotlin/com/google/samples/apps/nowinandroid/core/analytics/AnalyticsModule.kt:21): `import dagger.hilt.InstallIn`
- [L22](/Users/dru/gitbase/nowinandroid/core/analytics/src/demo/kotlin/com/google/samples/apps/nowinandroid/core/analytics/AnalyticsModule.kt:22): `import dagger.hilt.components.SingletonComponent`
- [L25](/Users/dru/gitbase/nowinandroid/core/analytics/src/demo/kotlin/com/google/samples/apps/nowinandroid/core/analytics/AnalyticsModule.kt:25): `@InstallIn(SingletonComponent::class)`

Alternative: Keep Dagger modules/binds/providers and existing scopes; remove @InstallIn and explicitly include accessible module facades. While consumers remain Hilt-based, use narrow Hilt adapter including converted module; never include real and fake replacement bindings together.

## H024 — Graph/module installation

Module: `:core:analytics`; primary phase: 3; source set: `prod`.

[core/analytics/src/prod/kotlin/com/google/samples/apps/nowinandroid/core/analytics/AnalyticsModule.kt](/Users/dru/gitbase/nowinandroid/core/analytics/src/prod/kotlin/com/google/samples/apps/nowinandroid/core/analytics/AnalyticsModule.kt)

- [L25](/Users/dru/gitbase/nowinandroid/core/analytics/src/prod/kotlin/com/google/samples/apps/nowinandroid/core/analytics/AnalyticsModule.kt:25): `import dagger.hilt.InstallIn`
- [L26](/Users/dru/gitbase/nowinandroid/core/analytics/src/prod/kotlin/com/google/samples/apps/nowinandroid/core/analytics/AnalyticsModule.kt:26): `import dagger.hilt.components.SingletonComponent`
- [L30](/Users/dru/gitbase/nowinandroid/core/analytics/src/prod/kotlin/com/google/samples/apps/nowinandroid/core/analytics/AnalyticsModule.kt:30): `@InstallIn(SingletonComponent::class)`

Alternative: Keep Dagger modules/binds/providers and existing scopes; remove @InstallIn and explicitly include accessible module facades. While consumers remain Hilt-based, use narrow Hilt adapter including converted module; never include real and fake replacement bindings together.

## H025 — Build integration

Module: `:core:common`; primary phase: 2; source set: `configuration/documentation`.

[core/common/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/common/build.gradle.kts)

- [L18](/Users/dru/gitbase/nowinandroid/core/common/build.gradle.kts:18): `alias(libs.plugins.nowinandroid.hilt)`

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H026 — Graph/module installation

Module: `:core:common`; primary phase: 2; source set: `main`.

[core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/network/di/CoroutineScopesModule.kt](/Users/dru/gitbase/nowinandroid/core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/network/di/CoroutineScopesModule.kt)

- [L23](/Users/dru/gitbase/nowinandroid/core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/network/di/CoroutineScopesModule.kt:23): `import dagger.hilt.InstallIn`
- [L24](/Users/dru/gitbase/nowinandroid/core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/network/di/CoroutineScopesModule.kt:24): `import dagger.hilt.components.SingletonComponent`
- [L36](/Users/dru/gitbase/nowinandroid/core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/network/di/CoroutineScopesModule.kt:36): `@InstallIn(SingletonComponent::class)`

Alternative: Keep Dagger modules/binds/providers and existing scopes; remove @InstallIn and explicitly include accessible module facades. While consumers remain Hilt-based, use narrow Hilt adapter including converted module; never include real and fake replacement bindings together.

## H027 — Graph/module installation

Module: `:core:common`; primary phase: 2; source set: `main`.

[core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/network/di/DispatchersModule.kt](/Users/dru/gitbase/nowinandroid/core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/network/di/DispatchersModule.kt)

- [L24](/Users/dru/gitbase/nowinandroid/core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/network/di/DispatchersModule.kt:24): `import dagger.hilt.InstallIn`
- [L25](/Users/dru/gitbase/nowinandroid/core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/network/di/DispatchersModule.kt:25): `import dagger.hilt.components.SingletonComponent`
- [L30](/Users/dru/gitbase/nowinandroid/core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/network/di/DispatchersModule.kt:30): `@InstallIn(SingletonComponent::class)`

Alternative: Keep Dagger modules/binds/providers and existing scopes; remove @InstallIn and explicitly include accessible module facades. While consumers remain Hilt-based, use narrow Hilt adapter including converted module; never include real and fake replacement bindings together.

## H028 — Build integration

Module: `:core:data-test`; primary phase: 5; source set: `configuration/documentation`.

[core/data-test/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/data-test/build.gradle.kts)

- [L18](/Users/dru/gitbase/nowinandroid/core/data-test/build.gradle.kts:18): `alias(libs.plugins.nowinandroid.hilt)`
- [L28](/Users/dru/gitbase/nowinandroid/core/data-test/build.gradle.kts:28): `implementation(libs.hilt.android.testing)`

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H029 — Test integration

Module: `:core:data-test`; primary phase: 5; source set: `main`.

[core/data-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/test/TestDataModule.kt](/Users/dru/gitbase/nowinandroid/core/data-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/test/TestDataModule.kt)

- [L34](/Users/dru/gitbase/nowinandroid/core/data-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/test/TestDataModule.kt:34): `import dagger.hilt.components.SingletonComponent`
- [L35](/Users/dru/gitbase/nowinandroid/core/data-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/test/TestDataModule.kt:35): `import dagger.hilt.testing.TestInstallIn`
- [L38](/Users/dru/gitbase/nowinandroid/core/data-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/test/TestDataModule.kt:38): `@TestInstallIn(`
- [L39](/Users/dru/gitbase/nowinandroid/core/data-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/test/TestDataModule.kt:39): `components = [SingletonComponent::class],`

Alternative: Keep Dagger bindings; use explicit test module selection excluding corresponding real modules instead of automatic Hilt installation/replacement. Preserve per-test fake identity and isolation.

## H030 — Build integration

Module: `:core:data`; primary phase: 3; source set: `configuration/documentation`.

[core/data/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/data/build.gradle.kts)

- [L19](/Users/dru/gitbase/nowinandroid/core/data/build.gradle.kts:19): `alias(libs.plugins.nowinandroid.hilt)`

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H031 — Graph/module installation

Module: `:core:data`; primary phase: 3; source set: `main`.

[core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/DataModule.kt](/Users/dru/gitbase/nowinandroid/core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/DataModule.kt)

- [L35](/Users/dru/gitbase/nowinandroid/core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/DataModule.kt:35): `import dagger.hilt.InstallIn`
- [L36](/Users/dru/gitbase/nowinandroid/core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/DataModule.kt:36): `import dagger.hilt.components.SingletonComponent`
- [L39](/Users/dru/gitbase/nowinandroid/core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/DataModule.kt:39): `@InstallIn(SingletonComponent::class)`

Alternative: Keep Dagger modules/binds/providers and existing scopes; remove @InstallIn and explicitly include accessible module facades. While consumers remain Hilt-based, use narrow Hilt adapter including converted module; never include real and fake replacement bindings together.

## H032 — Graph/module installation

Module: `:core:data`; primary phase: 3; source set: `main`.

[core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/UserNewsResourceRepositoryModule.kt](/Users/dru/gitbase/nowinandroid/core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/UserNewsResourceRepositoryModule.kt)

- [L23](/Users/dru/gitbase/nowinandroid/core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/UserNewsResourceRepositoryModule.kt:23): `import dagger.hilt.InstallIn`
- [L24](/Users/dru/gitbase/nowinandroid/core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/UserNewsResourceRepositoryModule.kt:24): `import dagger.hilt.components.SingletonComponent`
- [L27](/Users/dru/gitbase/nowinandroid/core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/UserNewsResourceRepositoryModule.kt:27): `@InstallIn(SingletonComponent::class)`

Alternative: Keep Dagger modules/binds/providers and existing scopes; remove @InstallIn and explicitly include accessible module facades. While consumers remain Hilt-based, use narrow Hilt adapter including converted module; never include real and fake replacement bindings together.

## H033 — Context qualifier

Module: `:core:data`; primary phase: 3; source set: `main`.

[core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/util/ConnectivityManagerNetworkMonitor.kt](/Users/dru/gitbase/nowinandroid/core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/util/ConnectivityManagerNetworkMonitor.kt)

- [L30](/Users/dru/gitbase/nowinandroid/core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/util/ConnectivityManagerNetworkMonitor.kt:30): `import dagger.hilt.android.qualifiers.ApplicationContext`
- [L40](/Users/dru/gitbase/nowinandroid/core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/util/ConnectivityManagerNetworkMonitor.kt:40): `@ApplicationContext private val context: Context,`

Alternative: Use project-owned javax.inject qualifier for application Context and bind it in AppComponent. Update providers/consumers together; temporarily bridge Hilt-qualified Context for remaining Hilt consumers, without creating a second app graph.

## H034 — Context qualifier

Module: `:core:data`; primary phase: 3; source set: `main`.

[core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/util/TimeZoneMonitor.kt](/Users/dru/gitbase/nowinandroid/core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/util/TimeZoneMonitor.kt)

- [L29](/Users/dru/gitbase/nowinandroid/core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/util/TimeZoneMonitor.kt:29): `import dagger.hilt.android.qualifiers.ApplicationContext`
- [L57](/Users/dru/gitbase/nowinandroid/core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/util/TimeZoneMonitor.kt:57): `@ApplicationContext private val context: Context,`

Alternative: Use project-owned javax.inject qualifier for application Context and bind it in AppComponent. Update providers/consumers together; temporarily bridge Hilt-qualified Context for remaining Hilt consumers, without creating a second app graph.

## H035 — Content/fixture — retain

Module: `:core:data`; primary phase: 3; source set: `test`.

[core/data/src/test/kotlin/com/google/samples/apps/nowinandroid/core/database/model/PopulatedNewsResourceKtTest.kt](/Users/dru/gitbase/nowinandroid/core/data/src/test/kotlin/com/google/samples/apps/nowinandroid/core/database/model/PopulatedNewsResourceKtTest.kt)

- [L32](/Users/dru/gitbase/nowinandroid/core/data/src/test/kotlin/com/google/samples/apps/nowinandroid/core/database/model/PopulatedNewsResourceKtTest.kt:32): `content = "Hilt",`
- [L55](/Users/dru/gitbase/nowinandroid/core/data/src/test/kotlin/com/google/samples/apps/nowinandroid/core/database/model/PopulatedNewsResourceKtTest.kt:55): `content = "Hilt",`

Alternative: Retain verbatim: news/test data, not a DI dependency. Changing it would alter content.

## H036 — Build integration

Module: `:core:database`; primary phase: 3; source set: `configuration/documentation`.

[core/database/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/database/build.gradle.kts)

- [L21](/Users/dru/gitbase/nowinandroid/core/database/build.gradle.kts:21): `alias(libs.plugins.nowinandroid.hilt)`

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H037 — Graph/module installation

Module: `:core:database`; primary phase: 3; source set: `main`.

[core/database/src/main/kotlin/com/google/samples/apps/nowinandroid/core/database/di/DaosModule.kt](/Users/dru/gitbase/nowinandroid/core/database/src/main/kotlin/com/google/samples/apps/nowinandroid/core/database/di/DaosModule.kt)

- [L27](/Users/dru/gitbase/nowinandroid/core/database/src/main/kotlin/com/google/samples/apps/nowinandroid/core/database/di/DaosModule.kt:27): `import dagger.hilt.InstallIn`
- [L28](/Users/dru/gitbase/nowinandroid/core/database/src/main/kotlin/com/google/samples/apps/nowinandroid/core/database/di/DaosModule.kt:28): `import dagger.hilt.components.SingletonComponent`
- [L31](/Users/dru/gitbase/nowinandroid/core/database/src/main/kotlin/com/google/samples/apps/nowinandroid/core/database/di/DaosModule.kt:31): `@InstallIn(SingletonComponent::class)`

Alternative: Keep Dagger modules/binds/providers and existing scopes; remove @InstallIn and explicitly include accessible module facades. While consumers remain Hilt-based, use narrow Hilt adapter including converted module; never include real and fake replacement bindings together.

## H038 — Graph/module installation

Module: `:core:database`; primary phase: 3; source set: `main`.

[core/database/src/main/kotlin/com/google/samples/apps/nowinandroid/core/database/di/DatabaseModule.kt](/Users/dru/gitbase/nowinandroid/core/database/src/main/kotlin/com/google/samples/apps/nowinandroid/core/database/di/DatabaseModule.kt)

- [L24](/Users/dru/gitbase/nowinandroid/core/database/src/main/kotlin/com/google/samples/apps/nowinandroid/core/database/di/DatabaseModule.kt:24): `import dagger.hilt.InstallIn`
- [L25](/Users/dru/gitbase/nowinandroid/core/database/src/main/kotlin/com/google/samples/apps/nowinandroid/core/database/di/DatabaseModule.kt:25): `import dagger.hilt.android.qualifiers.ApplicationContext`
- [L26](/Users/dru/gitbase/nowinandroid/core/database/src/main/kotlin/com/google/samples/apps/nowinandroid/core/database/di/DatabaseModule.kt:26): `import dagger.hilt.components.SingletonComponent`
- [L30](/Users/dru/gitbase/nowinandroid/core/database/src/main/kotlin/com/google/samples/apps/nowinandroid/core/database/di/DatabaseModule.kt:30): `@InstallIn(SingletonComponent::class)`
- [L35](/Users/dru/gitbase/nowinandroid/core/database/src/main/kotlin/com/google/samples/apps/nowinandroid/core/database/di/DatabaseModule.kt:35): `@ApplicationContext context: Context,`

Alternative: Keep Dagger modules/binds/providers and existing scopes; remove @InstallIn and explicitly include accessible module facades. While consumers remain Hilt-based, use narrow Hilt adapter including converted module; never include real and fake replacement bindings together.

## H039 — Build integration

Module: `:core:datastore-test`; primary phase: 5; source set: `configuration/documentation`.

[core/datastore-test/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/datastore-test/build.gradle.kts)

- [L18](/Users/dru/gitbase/nowinandroid/core/datastore-test/build.gradle.kts:18): `alias(libs.plugins.nowinandroid.hilt)`
- [L26](/Users/dru/gitbase/nowinandroid/core/datastore-test/build.gradle.kts:26): `implementation(libs.hilt.android.testing)`

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H040 — Test integration

Module: `:core:datastore-test`; primary phase: 5; source set: `main`.

[core/datastore-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/datastore/test/TestDataStoreModule.kt](/Users/dru/gitbase/nowinandroid/core/datastore-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/datastore/test/TestDataStoreModule.kt)

- [L25](/Users/dru/gitbase/nowinandroid/core/datastore-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/datastore/test/TestDataStoreModule.kt:25): `import dagger.hilt.components.SingletonComponent`
- [L26](/Users/dru/gitbase/nowinandroid/core/datastore-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/datastore/test/TestDataStoreModule.kt:26): `import dagger.hilt.testing.TestInstallIn`
- [L30](/Users/dru/gitbase/nowinandroid/core/datastore-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/datastore/test/TestDataStoreModule.kt:30): `@TestInstallIn(`
- [L31](/Users/dru/gitbase/nowinandroid/core/datastore-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/datastore/test/TestDataStoreModule.kt:31): `components = [SingletonComponent::class],`

Alternative: Keep Dagger bindings; use explicit test module selection excluding corresponding real modules instead of automatic Hilt installation/replacement. Preserve per-test fake identity and isolation.

## H041 — Build integration

Module: `:core:datastore`; primary phase: 3; source set: `configuration/documentation`.

[core/datastore/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/datastore/build.gradle.kts)

- [L20](/Users/dru/gitbase/nowinandroid/core/datastore/build.gradle.kts:20): `alias(libs.plugins.nowinandroid.hilt)`

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H042 — Graph/module installation

Module: `:core:datastore`; primary phase: 3; source set: `main`.

[core/datastore/src/main/kotlin/com/google/samples/apps/nowinandroid/core/datastore/di/DataStoreModule.kt](/Users/dru/gitbase/nowinandroid/core/datastore/src/main/kotlin/com/google/samples/apps/nowinandroid/core/datastore/di/DataStoreModule.kt)

- [L31](/Users/dru/gitbase/nowinandroid/core/datastore/src/main/kotlin/com/google/samples/apps/nowinandroid/core/datastore/di/DataStoreModule.kt:31): `import dagger.hilt.InstallIn`
- [L32](/Users/dru/gitbase/nowinandroid/core/datastore/src/main/kotlin/com/google/samples/apps/nowinandroid/core/datastore/di/DataStoreModule.kt:32): `import dagger.hilt.android.qualifiers.ApplicationContext`
- [L33](/Users/dru/gitbase/nowinandroid/core/datastore/src/main/kotlin/com/google/samples/apps/nowinandroid/core/datastore/di/DataStoreModule.kt:33): `import dagger.hilt.components.SingletonComponent`
- [L39](/Users/dru/gitbase/nowinandroid/core/datastore/src/main/kotlin/com/google/samples/apps/nowinandroid/core/datastore/di/DataStoreModule.kt:39): `@InstallIn(SingletonComponent::class)`
- [L45](/Users/dru/gitbase/nowinandroid/core/datastore/src/main/kotlin/com/google/samples/apps/nowinandroid/core/datastore/di/DataStoreModule.kt:45): `@ApplicationContext context: Context,`

Alternative: Keep Dagger modules/binds/providers and existing scopes; remove @InstallIn and explicitly include accessible module facades. While consumers remain Hilt-based, use narrow Hilt adapter including converted module; never include real and fake replacement bindings together.

## H043 — Build integration

Module: `:core:designsystem`; primary phase: 2; source set: `configuration/documentation`.

[core/designsystem/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/designsystem/build.gradle.kts)

- [L45](/Users/dru/gitbase/nowinandroid/core/designsystem/build.gradle.kts:45): `testImplementation(libs.hilt.android.testing)`

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H044 — Test integration

Module: `:core:designsystem`; primary phase: 2; source set: `test`.

[core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/BackgroundScreenshotTests.kt](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/BackgroundScreenshotTests.kt)

- [L28](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/BackgroundScreenshotTests.kt:28): `import dagger.hilt.android.testing.HiltTestApplication`
- [L39](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/BackgroundScreenshotTests.kt:39): `@Config(application = HiltTestApplication::class, qualifiers = "480dpi")`

Alternative: Replace Hilt rule/application/activity setup with explicit test graph setup before UI launch; simple render tests may use plain Application. Retain assertions, qualifiers, and injection order.

## H045 — Test integration

Module: `:core:designsystem`; primary phase: 2; source set: `test`.

[core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/ButtonScreenshotTests.kt](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/ButtonScreenshotTests.kt)

- [L28](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/ButtonScreenshotTests.kt:28): `import dagger.hilt.android.testing.HiltTestApplication`
- [L39](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/ButtonScreenshotTests.kt:39): `@Config(application = HiltTestApplication::class, qualifiers = "480dpi")`

Alternative: Replace Hilt rule/application/activity setup with explicit test graph setup before UI launch; simple render tests may use plain Application. Retain assertions, qualifiers, and injection order.

## H046 — Test integration

Module: `:core:designsystem`; primary phase: 2; source set: `test`.

[core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/FilterChipScreenshotTests.kt](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/FilterChipScreenshotTests.kt)

- [L38](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/FilterChipScreenshotTests.kt:38): `import dagger.hilt.android.testing.HiltTestApplication`
- [L49](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/FilterChipScreenshotTests.kt:49): `@Config(application = HiltTestApplication::class, qualifiers = "480dpi")`

Alternative: Replace Hilt rule/application/activity setup with explicit test graph setup before UI launch; simple render tests may use plain Application. Retain assertions, qualifiers, and injection order.

## H047 — Test integration

Module: `:core:designsystem`; primary phase: 2; source set: `test`.

[core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/IconButtonScreenshotTests.kt](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/IconButtonScreenshotTests.kt)

- [L27](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/IconButtonScreenshotTests.kt:27): `import dagger.hilt.android.testing.HiltTestApplication`
- [L38](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/IconButtonScreenshotTests.kt:38): `@Config(application = HiltTestApplication::class, qualifiers = "480dpi")`

Alternative: Replace Hilt rule/application/activity setup with explicit test graph setup before UI launch; simple render tests may use plain Application. Retain assertions, qualifiers, and injection order.

## H048 — Test integration

Module: `:core:designsystem`; primary phase: 2; source set: `test`.

[core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/LoadingWheelScreenshotTests.kt](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/LoadingWheelScreenshotTests.kt)

- [L29](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/LoadingWheelScreenshotTests.kt:29): `import dagger.hilt.android.testing.HiltTestApplication`
- [L40](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/LoadingWheelScreenshotTests.kt:40): `@Config(application = HiltTestApplication::class, qualifiers = "480dpi")`

Alternative: Replace Hilt rule/application/activity setup with explicit test graph setup before UI launch; simple render tests may use plain Application. Retain assertions, qualifiers, and injection order.

## H049 — Test integration

Module: `:core:designsystem`; primary phase: 2; source set: `test`.

[core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/NavigationScreenshotTests.kt](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/NavigationScreenshotTests.kt)

- [L37](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/NavigationScreenshotTests.kt:37): `import dagger.hilt.android.testing.HiltTestApplication`
- [L48](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/NavigationScreenshotTests.kt:48): `@Config(application = HiltTestApplication::class, qualifiers = "480dpi")`

Alternative: Replace Hilt rule/application/activity setup with explicit test graph setup before UI launch; simple render tests may use plain Application. Retain assertions, qualifiers, and injection order.

## H050 — Test integration

Module: `:core:designsystem`; primary phase: 2; source set: `test`.

[core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/TabsScreenshotTests.kt](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/TabsScreenshotTests.kt)

- [L35](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/TabsScreenshotTests.kt:35): `import dagger.hilt.android.testing.HiltTestApplication`
- [L46](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/TabsScreenshotTests.kt:46): `@Config(application = HiltTestApplication::class, qualifiers = "480dpi")`

Alternative: Replace Hilt rule/application/activity setup with explicit test graph setup before UI launch; simple render tests may use plain Application. Retain assertions, qualifiers, and injection order.

## H051 — Test integration

Module: `:core:designsystem`; primary phase: 2; source set: `test`.

[core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/TagScreenshotTests.kt](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/TagScreenshotTests.kt)

- [L32](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/TagScreenshotTests.kt:32): `import dagger.hilt.android.testing.HiltTestApplication`
- [L43](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/TagScreenshotTests.kt:43): `@Config(application = HiltTestApplication::class, qualifiers = "480dpi")`

Alternative: Replace Hilt rule/application/activity setup with explicit test graph setup before UI launch; simple render tests may use plain Application. Retain assertions, qualifiers, and injection order.

## H052 — Test integration

Module: `:core:designsystem`; primary phase: 2; source set: `test`.

[core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/TopAppBarScreenshotTests.kt](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/TopAppBarScreenshotTests.kt)

- [L34](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/TopAppBarScreenshotTests.kt:34): `import dagger.hilt.android.testing.HiltTestApplication`
- [L46](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/TopAppBarScreenshotTests.kt:46): `@Config(application = HiltTestApplication::class, qualifiers = "480dpi")`

Alternative: Replace Hilt rule/application/activity setup with explicit test graph setup before UI launch; simple render tests may use plain Application. Retain assertions, qualifiers, and injection order.

## H053 — Build integration

Module: `:core:navigation`; primary phase: 2; source set: `configuration/documentation`.

[core/navigation/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/navigation/build.gradle.kts)

- [L19](/Users/dru/gitbase/nowinandroid/core/navigation/build.gradle.kts:19): `alias(libs.plugins.nowinandroid.hilt)`
- [L20](/Users/dru/gitbase/nowinandroid/core/navigation/build.gradle.kts:20): `alias(libs.plugins.hilt)`

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H054 — Build integration

Module: `:core:network`; primary phase: 3; source set: `configuration/documentation`.

[core/network/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/network/build.gradle.kts)

- [L24](/Users/dru/gitbase/nowinandroid/core/network/build.gradle.kts:24): `alias(libs.plugins.nowinandroid.hilt)`

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H055 — Graph/module installation

Module: `:core:network`; primary phase: 3; source set: `demo`.

[core/network/src/demo/kotlin/com/google/samples/apps/nowinandroid/core/network/di/FlavoredNetworkModule.kt](/Users/dru/gitbase/nowinandroid/core/network/src/demo/kotlin/com/google/samples/apps/nowinandroid/core/network/di/FlavoredNetworkModule.kt)

- [L23](/Users/dru/gitbase/nowinandroid/core/network/src/demo/kotlin/com/google/samples/apps/nowinandroid/core/network/di/FlavoredNetworkModule.kt:23): `import dagger.hilt.InstallIn`
- [L24](/Users/dru/gitbase/nowinandroid/core/network/src/demo/kotlin/com/google/samples/apps/nowinandroid/core/network/di/FlavoredNetworkModule.kt:24): `import dagger.hilt.components.SingletonComponent`
- [L27](/Users/dru/gitbase/nowinandroid/core/network/src/demo/kotlin/com/google/samples/apps/nowinandroid/core/network/di/FlavoredNetworkModule.kt:27): `@InstallIn(SingletonComponent::class)`

Alternative: Keep Dagger modules/binds/providers and existing scopes; remove @InstallIn and explicitly include accessible module facades. While consumers remain Hilt-based, use narrow Hilt adapter including converted module; never include real and fake replacement bindings together.

## H056 — Content/fixture — retain

Module: `:core:network`; primary phase: 3; source set: `main`.

[core/network/src/main/assets/news.json](/Users/dru/gitbase/nowinandroid/core/network/src/main/assets/news.json)

- [L2644](/Users/dru/gitbase/nowinandroid/core/network/src/main/assets/news.json:2644): `"content": "learn about performing synchronous work and how to make it work with Kotlin data class s...`
- [L3255](/Users/dru/gitbase/nowinandroid/core/network/src/main/assets/news.json:3255): `"title": "Introduction to Hilt",`
- [L3256](/Users/dru/gitbase/nowinandroid/core/network/src/main/assets/news.json:3256): `"content": "Learn how to add and use Hilt for dependency injection in your Android app, best practic...`
- [L4130](/Users/dru/gitbase/nowinandroid/core/network/src/main/assets/news.json:4130): `"title": "Migrating from Dagger to Hilt",`
- [L4131](/Users/dru/gitbase/nowinandroid/core/network/src/main/assets/news.json:4131): `"content": "While you will eventually want to migrate all your existing Dagger modules over to Hilt’...`
- [L4160](/Users/dru/gitbase/nowinandroid/core/network/src/main/assets/news.json:4160): `"title": "Hilt extensions",`
- [L4161](/Users/dru/gitbase/nowinandroid/core/network/src/main/assets/news.json:4161): `"content": "This episode explains how to write your own Hilt Extensions. Hilt Extensions allow you t...`
- [L4162](/Users/dru/gitbase/nowinandroid/core/network/src/main/assets/news.json:4162): `"url": "https://medium.com/androiddevelopers/hilt-extensions-in-the-mad-skills-series-f2ed6fcba5fe",`
- [L4206](/Users/dru/gitbase/nowinandroid/core/network/src/main/assets/news.json:4206): `"title": "Hilt under the hood",`
- [L4207](/Users/dru/gitbase/nowinandroid/core/network/src/main/assets/news.json:4207): `"content": "This episode dives into how the Hilt annotation processors generate code, and how the Hi...`
- [L4208](/Users/dru/gitbase/nowinandroid/core/network/src/main/assets/news.json:4208): `"url": "https://medium.com/androiddevelopers/mad-skills-series-hilt-under-the-hood-9d89ee227059",`
- [L4417](/Users/dru/gitbase/nowinandroid/core/network/src/main/assets/news.json:4417): `"title": "Create an application CoroutineScope using Hilt",`
- [L4418](/Users/dru/gitbase/nowinandroid/core/network/src/main/assets/news.json:4418): `"content": "Learn how to create an applicatioon-scoped CoroutineScope using Hilt, and how to inject ...`
- [L4419](/Users/dru/gitbase/nowinandroid/core/network/src/main/assets/news.json:4419): `"url": "https://medium.com/androiddevelopers/create-an-application-coroutinescope-using-hilt-dd444e7...`

Alternative: Retain verbatim: news/test data, not a DI dependency. Changing it would alter content.

## H057 — Graph/module installation

Module: `:core:network`; primary phase: 3; source set: `main`.

[core/network/src/main/kotlin/com/google/samples/apps/nowinandroid/core/network/di/NetworkModule.kt](/Users/dru/gitbase/nowinandroid/core/network/src/main/kotlin/com/google/samples/apps/nowinandroid/core/network/di/NetworkModule.kt)

- [L28](/Users/dru/gitbase/nowinandroid/core/network/src/main/kotlin/com/google/samples/apps/nowinandroid/core/network/di/NetworkModule.kt:28): `import dagger.hilt.InstallIn`
- [L29](/Users/dru/gitbase/nowinandroid/core/network/src/main/kotlin/com/google/samples/apps/nowinandroid/core/network/di/NetworkModule.kt:29): `import dagger.hilt.android.qualifiers.ApplicationContext`
- [L30](/Users/dru/gitbase/nowinandroid/core/network/src/main/kotlin/com/google/samples/apps/nowinandroid/core/network/di/NetworkModule.kt:30): `import dagger.hilt.components.SingletonComponent`
- [L38](/Users/dru/gitbase/nowinandroid/core/network/src/main/kotlin/com/google/samples/apps/nowinandroid/core/network/di/NetworkModule.kt:38): `@InstallIn(SingletonComponent::class)`
- [L50](/Users/dru/gitbase/nowinandroid/core/network/src/main/kotlin/com/google/samples/apps/nowinandroid/core/network/di/NetworkModule.kt:50): `@ApplicationContext context: Context,`
- [L80](/Users/dru/gitbase/nowinandroid/core/network/src/main/kotlin/com/google/samples/apps/nowinandroid/core/network/di/NetworkModule.kt:80): `@ApplicationContext application: Context,`

Alternative: Keep Dagger modules/binds/providers and existing scopes; remove @InstallIn and explicitly include accessible module facades. While consumers remain Hilt-based, use narrow Hilt adapter including converted module; never include real and fake replacement bindings together.

## H058 — Graph/module installation

Module: `:core:network`; primary phase: 3; source set: `prod`.

[core/network/src/prod/kotlin/com/google/samples/apps/nowinandroid/core/network/di/FlavoredNetworkModule.kt](/Users/dru/gitbase/nowinandroid/core/network/src/prod/kotlin/com/google/samples/apps/nowinandroid/core/network/di/FlavoredNetworkModule.kt)

- [L23](/Users/dru/gitbase/nowinandroid/core/network/src/prod/kotlin/com/google/samples/apps/nowinandroid/core/network/di/FlavoredNetworkModule.kt:23): `import dagger.hilt.InstallIn`
- [L24](/Users/dru/gitbase/nowinandroid/core/network/src/prod/kotlin/com/google/samples/apps/nowinandroid/core/network/di/FlavoredNetworkModule.kt:24): `import dagger.hilt.components.SingletonComponent`
- [L27](/Users/dru/gitbase/nowinandroid/core/network/src/prod/kotlin/com/google/samples/apps/nowinandroid/core/network/di/FlavoredNetworkModule.kt:27): `@InstallIn(SingletonComponent::class)`

Alternative: Keep Dagger modules/binds/providers and existing scopes; remove @InstallIn and explicitly include accessible module facades. While consumers remain Hilt-based, use narrow Hilt adapter including converted module; never include real and fake replacement bindings together.

## H059 — Build integration

Module: `:core:notifications`; primary phase: 3; source set: `configuration/documentation`.

[core/notifications/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/notifications/build.gradle.kts)

- [L18](/Users/dru/gitbase/nowinandroid/core/notifications/build.gradle.kts:18): `alias(libs.plugins.nowinandroid.hilt)`

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H060 — Graph/module installation

Module: `:core:notifications`; primary phase: 3; source set: `demo`.

[core/notifications/src/demo/kotlin/com/google/samples/apps/nowinandroid/core/notifications/NotificationsModule.kt](/Users/dru/gitbase/nowinandroid/core/notifications/src/demo/kotlin/com/google/samples/apps/nowinandroid/core/notifications/NotificationsModule.kt)

- [L21](/Users/dru/gitbase/nowinandroid/core/notifications/src/demo/kotlin/com/google/samples/apps/nowinandroid/core/notifications/NotificationsModule.kt:21): `import dagger.hilt.InstallIn`
- [L22](/Users/dru/gitbase/nowinandroid/core/notifications/src/demo/kotlin/com/google/samples/apps/nowinandroid/core/notifications/NotificationsModule.kt:22): `import dagger.hilt.components.SingletonComponent`
- [L25](/Users/dru/gitbase/nowinandroid/core/notifications/src/demo/kotlin/com/google/samples/apps/nowinandroid/core/notifications/NotificationsModule.kt:25): `@InstallIn(SingletonComponent::class)`

Alternative: Keep Dagger modules/binds/providers and existing scopes; remove @InstallIn and explicitly include accessible module facades. While consumers remain Hilt-based, use narrow Hilt adapter including converted module; never include real and fake replacement bindings together.

## H061 — Context qualifier

Module: `:core:notifications`; primary phase: 3; source set: `main`.

[core/notifications/src/main/kotlin/com/google/samples/apps/nowinandroid/core/notifications/SystemTrayNotifier.kt](/Users/dru/gitbase/nowinandroid/core/notifications/src/main/kotlin/com/google/samples/apps/nowinandroid/core/notifications/SystemTrayNotifier.kt)

- [L36](/Users/dru/gitbase/nowinandroid/core/notifications/src/main/kotlin/com/google/samples/apps/nowinandroid/core/notifications/SystemTrayNotifier.kt:36): `import dagger.hilt.android.qualifiers.ApplicationContext`
- [L57](/Users/dru/gitbase/nowinandroid/core/notifications/src/main/kotlin/com/google/samples/apps/nowinandroid/core/notifications/SystemTrayNotifier.kt:57): `@ApplicationContext private val context: Context,`

Alternative: Use project-owned javax.inject qualifier for application Context and bind it in AppComponent. Update providers/consumers together; temporarily bridge Hilt-qualified Context for remaining Hilt consumers, without creating a second app graph.

## H062 — Graph/module installation

Module: `:core:notifications`; primary phase: 3; source set: `prod`.

[core/notifications/src/prod/kotlin/com/google/samples/apps/nowinandroid/core/notifications/NotificationsModule.kt](/Users/dru/gitbase/nowinandroid/core/notifications/src/prod/kotlin/com/google/samples/apps/nowinandroid/core/notifications/NotificationsModule.kt)

- [L21](/Users/dru/gitbase/nowinandroid/core/notifications/src/prod/kotlin/com/google/samples/apps/nowinandroid/core/notifications/NotificationsModule.kt:21): `import dagger.hilt.InstallIn`
- [L22](/Users/dru/gitbase/nowinandroid/core/notifications/src/prod/kotlin/com/google/samples/apps/nowinandroid/core/notifications/NotificationsModule.kt:22): `import dagger.hilt.components.SingletonComponent`
- [L25](/Users/dru/gitbase/nowinandroid/core/notifications/src/prod/kotlin/com/google/samples/apps/nowinandroid/core/notifications/NotificationsModule.kt:25): `@InstallIn(SingletonComponent::class)`

Alternative: Keep Dagger modules/binds/providers and existing scopes; remove @InstallIn and explicitly include accessible module facades. While consumers remain Hilt-based, use narrow Hilt adapter including converted module; never include real and fake replacement bindings together.

## H063 — Build integration

Module: `:core:screenshot-testing`; primary phase: 2; source set: `configuration/documentation`.

[core/screenshot-testing/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/screenshot-testing/build.gradle.kts)

- [L19](/Users/dru/gitbase/nowinandroid/core/screenshot-testing/build.gradle.kts:19): `alias(libs.plugins.nowinandroid.hilt)`

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H064 — Build integration

Module: `:core:testing`; primary phase: 5; source set: `configuration/documentation`.

[core/testing/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/testing/build.gradle.kts)

- [L18](/Users/dru/gitbase/nowinandroid/core/testing/build.gradle.kts:18): `alias(libs.plugins.nowinandroid.hilt)`
- [L35](/Users/dru/gitbase/nowinandroid/core/testing/build.gradle.kts:35): `implementation(libs.hilt.android.testing)`

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H065 — Test integration

Module: `:core:testing`; primary phase: 5; source set: `main`.

[core/testing/src/main/kotlin/com/google/samples/apps/nowinandroid/core/testing/NiaTestRunner.kt](/Users/dru/gitbase/nowinandroid/core/testing/src/main/kotlin/com/google/samples/apps/nowinandroid/core/testing/NiaTestRunner.kt)

- [L22](/Users/dru/gitbase/nowinandroid/core/testing/src/main/kotlin/com/google/samples/apps/nowinandroid/core/testing/NiaTestRunner.kt:22): `import dagger.hilt.android.testing.HiltTestApplication`
- [L29](/Users/dru/gitbase/nowinandroid/core/testing/src/main/kotlin/com/google/samples/apps/nowinandroid/core/testing/NiaTestRunner.kt:29): `super.newApplication(cl, HiltTestApplication::class.java.name, context)`

Alternative: Replace Hilt rule/application/activity setup with explicit test graph setup before UI launch; simple render tests may use plain Application. Retain assertions, qualifiers, and injection order.

## H066 — Test integration

Module: `:core:testing`; primary phase: 5; source set: `main`.

[core/testing/src/main/kotlin/com/google/samples/apps/nowinandroid/core/testing/di/TestDispatcherModule.kt](/Users/dru/gitbase/nowinandroid/core/testing/src/main/kotlin/com/google/samples/apps/nowinandroid/core/testing/di/TestDispatcherModule.kt)

- [L21](/Users/dru/gitbase/nowinandroid/core/testing/src/main/kotlin/com/google/samples/apps/nowinandroid/core/testing/di/TestDispatcherModule.kt:21): `import dagger.hilt.InstallIn`
- [L22](/Users/dru/gitbase/nowinandroid/core/testing/src/main/kotlin/com/google/samples/apps/nowinandroid/core/testing/di/TestDispatcherModule.kt:22): `import dagger.hilt.components.SingletonComponent`
- [L28](/Users/dru/gitbase/nowinandroid/core/testing/src/main/kotlin/com/google/samples/apps/nowinandroid/core/testing/di/TestDispatcherModule.kt:28): `@InstallIn(SingletonComponent::class)`

Alternative: Keep Dagger bindings; use explicit test module selection excluding corresponding real modules instead of automatic Hilt installation/replacement. Preserve per-test fake identity and isolation.

## H067 — Test integration

Module: `:core:testing`; primary phase: 5; source set: `main`.

[core/testing/src/main/kotlin/com/google/samples/apps/nowinandroid/core/testing/di/TestDispatchersModule.kt](/Users/dru/gitbase/nowinandroid/core/testing/src/main/kotlin/com/google/samples/apps/nowinandroid/core/testing/di/TestDispatchersModule.kt)

- [L25](/Users/dru/gitbase/nowinandroid/core/testing/src/main/kotlin/com/google/samples/apps/nowinandroid/core/testing/di/TestDispatchersModule.kt:25): `import dagger.hilt.components.SingletonComponent`
- [L26](/Users/dru/gitbase/nowinandroid/core/testing/src/main/kotlin/com/google/samples/apps/nowinandroid/core/testing/di/TestDispatchersModule.kt:26): `import dagger.hilt.testing.TestInstallIn`
- [L31](/Users/dru/gitbase/nowinandroid/core/testing/src/main/kotlin/com/google/samples/apps/nowinandroid/core/testing/di/TestDispatchersModule.kt:31): `@TestInstallIn(`
- [L32](/Users/dru/gitbase/nowinandroid/core/testing/src/main/kotlin/com/google/samples/apps/nowinandroid/core/testing/di/TestDispatchersModule.kt:32): `components = [SingletonComponent::class],`

Alternative: Keep Dagger bindings; use explicit test module selection excluding corresponding real modules instead of automatic Hilt installation/replacement. Preserve per-test fake identity and isolation.

## H068 — Build integration

Module: `:feature:bookmarks:api`; primary phase: 4; source set: `configuration/documentation`.

[feature/bookmarks/api/build.gradle.kts](/Users/dru/gitbase/nowinandroid/feature/bookmarks/api/build.gradle.kts)

- Indirect usage through feature convention; see dependency audit and module matrix.

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H069 — Build integration

Module: `:feature:bookmarks:impl`; primary phase: 4; source set: `configuration/documentation`.

[feature/bookmarks/impl/build.gradle.kts](/Users/dru/gitbase/nowinandroid/feature/bookmarks/impl/build.gradle.kts)

- Indirect usage through feature convention; see dependency audit and module matrix.

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H070 — Compose factory call

Module: `:feature:bookmarks:impl`; primary phase: 4; source set: `main`.

[feature/bookmarks/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/bookmarks/impl/BookmarksScreen.kt](/Users/dru/gitbase/nowinandroid/feature/bookmarks/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/bookmarks/impl/BookmarksScreen.kt)

- [L59](/Users/dru/gitbase/nowinandroid/feature/bookmarks/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/bookmarks/impl/BookmarksScreen.kt:59): `import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel`
- [L84](/Users/dru/gitbase/nowinandroid/feature/bookmarks/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/bookmarks/impl/BookmarksScreen.kt:84): `viewModel: BookmarksViewModel = hiltViewModel(),`

Alternative: Use lifecycle viewModel(factory=...) with the same owner and key. Pass factory contracts through entry/screen integration, retaining Topic ID keys and ForYou/Interests NavKey arguments. Preserve explicitly supplied test ViewModels.

## H071 — ViewModel

Module: `:feature:bookmarks:impl`; primary phase: 4; source set: `main`.

[feature/bookmarks/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/bookmarks/impl/BookmarksViewModel.kt](/Users/dru/gitbase/nowinandroid/feature/bookmarks/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/bookmarks/impl/BookmarksViewModel.kt)

- [L29](/Users/dru/gitbase/nowinandroid/feature/bookmarks/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/bookmarks/impl/BookmarksViewModel.kt:29): `import dagger.hilt.android.lifecycle.HiltViewModel`
- [L38](/Users/dru/gitbase/nowinandroid/feature/bookmarks/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/bookmarks/impl/BookmarksViewModel.kt:38): `@HiltViewModel`

Alternative: Remove @HiltViewModel. Use lifecycle-aware ViewModelProvider.Factory backed by Dagger: Search requires CreationExtras saved state, Topic requires assisted ID and per-ID key, MainActivity remains activity-owned. Do not construct VMs outside ViewModelProvider.

## H072 — Build integration

Module: `:feature:foryou:api`; primary phase: 4; source set: `configuration/documentation`.

[feature/foryou/api/build.gradle.kts](/Users/dru/gitbase/nowinandroid/feature/foryou/api/build.gradle.kts)

- Indirect usage through feature convention; see dependency audit and module matrix.

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H073 — Build integration

Module: `:feature:foryou:impl`; primary phase: 4; source set: `configuration/documentation`.

[feature/foryou/impl/build.gradle.kts](/Users/dru/gitbase/nowinandroid/feature/foryou/impl/build.gradle.kts)

- [L36](/Users/dru/gitbase/nowinandroid/feature/foryou/impl/build.gradle.kts:36): `testImplementation(libs.hilt.android.testing)`

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H074 — ViewModel

Module: `:feature:foryou:impl`; primary phase: 4; source set: `main`.

[feature/foryou/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/foryou/impl/ForYouViewModel.kt](/Users/dru/gitbase/nowinandroid/feature/foryou/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/foryou/impl/ForYouViewModel.kt)

- [L36](/Users/dru/gitbase/nowinandroid/feature/foryou/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/foryou/impl/ForYouViewModel.kt:36): `import dagger.hilt.android.lifecycle.HiltViewModel`
- [L47](/Users/dru/gitbase/nowinandroid/feature/foryou/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/foryou/impl/ForYouViewModel.kt:47): `@HiltViewModel(assistedFactory = ForYouViewModel.Factory::class)`

Alternative: Remove @HiltViewModel. Provide SavedStateHandle via CreationExtras.createSavedStateHandle() inside ViewModelProvider.Factory; pass handle and runtime NavKey through Dagger assisted creation (extend assisted factory or use per-VM subcomponent). Preserve restored state and entry ownership; never substitute a new empty handle on recreation.

## H075 — Compose factory call

Module: `:feature:foryou:impl`; primary phase: 4; source set: `main`.

[feature/foryou/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/foryou/impl/navigation/ForYouEntryProvider.kt](/Users/dru/gitbase/nowinandroid/feature/foryou/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/foryou/impl/navigation/ForYouEntryProvider.kt)

- [L19](/Users/dru/gitbase/nowinandroid/feature/foryou/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/foryou/impl/navigation/ForYouEntryProvider.kt:19): `import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel`
- [L32](/Users/dru/gitbase/nowinandroid/feature/foryou/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/foryou/impl/navigation/ForYouEntryProvider.kt:32): `viewModel = hiltViewModel<ForYouViewModel, ForYouViewModel.Factory> { it.create(key) },`

Alternative: Use lifecycle viewModel(factory=...) with the same owner and key. Pass factory contracts through entry/screen integration, retaining Topic ID keys and ForYou/Interests NavKey arguments. Preserve explicitly supplied test ViewModels.

## H076 — Test integration

Module: `:feature:foryou:impl`; primary phase: 4; source set: `test`.

[feature/foryou/impl/src/test/kotlin/com/google/samples/apps/nowinandroid/feature/foryou/impl/ForYouScreenScreenshotTests.kt](/Users/dru/gitbase/nowinandroid/feature/foryou/impl/src/test/kotlin/com/google/samples/apps/nowinandroid/feature/foryou/impl/ForYouScreenScreenshotTests.kt)

- [L36](/Users/dru/gitbase/nowinandroid/feature/foryou/impl/src/test/kotlin/com/google/samples/apps/nowinandroid/feature/foryou/impl/ForYouScreenScreenshotTests.kt:36): `import dagger.hilt.android.testing.HiltTestApplication`
- [L53](/Users/dru/gitbase/nowinandroid/feature/foryou/impl/src/test/kotlin/com/google/samples/apps/nowinandroid/feature/foryou/impl/ForYouScreenScreenshotTests.kt:53): `@Config(application = HiltTestApplication::class)`

Alternative: Replace Hilt rule/application/activity setup with explicit test graph setup before UI launch; simple render tests may use plain Application. Retain assertions, qualifiers, and injection order.

## H077 — Build integration

Module: `:feature:interests:api`; primary phase: 4; source set: `configuration/documentation`.

[feature/interests/api/build.gradle.kts](/Users/dru/gitbase/nowinandroid/feature/interests/api/build.gradle.kts)

- Indirect usage through feature convention; see dependency audit and module matrix.

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H078 — Build integration

Module: `:feature:interests:impl`; primary phase: 4; source set: `configuration/documentation`.

[feature/interests/impl/build.gradle.kts](/Users/dru/gitbase/nowinandroid/feature/interests/impl/build.gradle.kts)

- [L42](/Users/dru/gitbase/nowinandroid/feature/interests/impl/build.gradle.kts:42): `testImplementation(libs.hilt.android.testing)`
- [L43](/Users/dru/gitbase/nowinandroid/feature/interests/impl/build.gradle.kts:43): `testImplementation(projects.uiTestHiltManifest)`

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H079 — ViewModel

Module: `:feature:interests:impl`; primary phase: 4; source set: `main`.

[feature/interests/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/interests/impl/InterestsViewModel.kt](/Users/dru/gitbase/nowinandroid/feature/interests/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/interests/impl/InterestsViewModel.kt)

- [L30](/Users/dru/gitbase/nowinandroid/feature/interests/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/interests/impl/InterestsViewModel.kt:30): `import dagger.hilt.android.lifecycle.HiltViewModel`
- [L37](/Users/dru/gitbase/nowinandroid/feature/interests/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/interests/impl/InterestsViewModel.kt:37): `@HiltViewModel(assistedFactory = InterestsViewModel.Factory::class)`

Alternative: Remove @HiltViewModel. Provide SavedStateHandle via CreationExtras.createSavedStateHandle() inside ViewModelProvider.Factory; pass handle and runtime NavKey through Dagger assisted creation (extend assisted factory or use per-VM subcomponent). Preserve restored state and entry ownership; never substitute a new empty handle on recreation.

## H080 — Compose factory call

Module: `:feature:interests:impl`; primary phase: 4; source set: `main`.

[feature/interests/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/interests/impl/navigation/InterestsEntryProvider.kt](/Users/dru/gitbase/nowinandroid/feature/interests/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/interests/impl/navigation/InterestsEntryProvider.kt)

- [L21](/Users/dru/gitbase/nowinandroid/feature/interests/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/interests/impl/navigation/InterestsEntryProvider.kt:21): `import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel`
- [L38](/Users/dru/gitbase/nowinandroid/feature/interests/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/interests/impl/navigation/InterestsEntryProvider.kt:38): `val viewModel = hiltViewModel<InterestsViewModel, InterestsViewModel.Factory> {`

Alternative: Use lifecycle viewModel(factory=...) with the same owner and key. Pass factory contracts through entry/screen integration, retaining Topic ID keys and ForYou/Interests NavKey arguments. Preserve explicitly supplied test ViewModels.

## H081 — Test integration

Module: `:feature:interests:impl`; primary phase: 4; source set: `test`.

[feature/interests/impl/src/test/kotlin/com/google/samples/apps/nowinandroid/interests/impl/InterestsListDetailScreenTest.kt](/Users/dru/gitbase/nowinandroid/feature/interests/impl/src/test/kotlin/com/google/samples/apps/nowinandroid/interests/impl/InterestsListDetailScreenTest.kt)

- [L46](/Users/dru/gitbase/nowinandroid/feature/interests/impl/src/test/kotlin/com/google/samples/apps/nowinandroid/interests/impl/InterestsListDetailScreenTest.kt:46): `import com.google.samples.apps.nowinandroid.uitesthiltmanifest.HiltComponentActivity`
- [L47](/Users/dru/gitbase/nowinandroid/feature/interests/impl/src/test/kotlin/com/google/samples/apps/nowinandroid/interests/impl/InterestsListDetailScreenTest.kt:47): `import dagger.hilt.android.testing.HiltAndroidRule`
- [L48](/Users/dru/gitbase/nowinandroid/feature/interests/impl/src/test/kotlin/com/google/samples/apps/nowinandroid/interests/impl/InterestsListDetailScreenTest.kt:48): `import dagger.hilt.android.testing.HiltAndroidTest`
- [L49](/Users/dru/gitbase/nowinandroid/feature/interests/impl/src/test/kotlin/com/google/samples/apps/nowinandroid/interests/impl/InterestsListDetailScreenTest.kt:49): `import dagger.hilt.android.testing.HiltTestApplication`
- [L64](/Users/dru/gitbase/nowinandroid/feature/interests/impl/src/test/kotlin/com/google/samples/apps/nowinandroid/interests/impl/InterestsListDetailScreenTest.kt:64): `@HiltAndroidTest`
- [L66](/Users/dru/gitbase/nowinandroid/feature/interests/impl/src/test/kotlin/com/google/samples/apps/nowinandroid/interests/impl/InterestsListDetailScreenTest.kt:66): `@Config(application = HiltTestApplication::class, sdk = [35])`
- [L70](/Users/dru/gitbase/nowinandroid/feature/interests/impl/src/test/kotlin/com/google/samples/apps/nowinandroid/interests/impl/InterestsListDetailScreenTest.kt:70): `val hiltRule = HiltAndroidRule(this)`
- [L73](/Users/dru/gitbase/nowinandroid/feature/interests/impl/src/test/kotlin/com/google/samples/apps/nowinandroid/interests/impl/InterestsListDetailScreenTest.kt:73): `val composeTestRule = createAndroidComposeRule<HiltComponentActivity>()`
- [L91](/Users/dru/gitbase/nowinandroid/feature/interests/impl/src/test/kotlin/com/google/samples/apps/nowinandroid/interests/impl/InterestsListDetailScreenTest.kt:91): `hiltRule.inject()`

Alternative: Replace Hilt rule/application/activity setup with explicit test graph setup before UI launch; simple render tests may use plain Application. Retain assertions, qualifiers, and injection order.

## H082 — Build integration

Module: `:feature:search:api`; primary phase: 4; source set: `configuration/documentation`.

[feature/search/api/build.gradle.kts](/Users/dru/gitbase/nowinandroid/feature/search/api/build.gradle.kts)

- Indirect usage through feature convention; see dependency audit and module matrix.

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H083 — Build integration

Module: `:feature:search:impl`; primary phase: 4; source set: `configuration/documentation`.

[feature/search/impl/build.gradle.kts](/Users/dru/gitbase/nowinandroid/feature/search/impl/build.gradle.kts)

- Indirect usage through feature convention; see dependency audit and module matrix.

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H084 — Compose factory call

Module: `:feature:search:impl`; primary phase: 4; source set: `main`.

[feature/search/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/search/impl/SearchScreen.kt](/Users/dru/gitbase/nowinandroid/feature/search/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/search/impl/SearchScreen.kt)

- [L81](/Users/dru/gitbase/nowinandroid/feature/search/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/search/impl/SearchScreen.kt:81): `import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel`
- [L104](/Users/dru/gitbase/nowinandroid/feature/search/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/search/impl/SearchScreen.kt:104): `searchViewModel: SearchViewModel = hiltViewModel(),`

Alternative: Use lifecycle viewModel(factory=...) with the same owner and key. Pass factory contracts through entry/screen integration, retaining Topic ID keys and ForYou/Interests NavKey arguments. Preserve explicitly supplied test ViewModels.

## H085 — ViewModel

Module: `:feature:search:impl`; primary phase: 4; source set: `main`.

[feature/search/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/search/impl/SearchViewModel.kt](/Users/dru/gitbase/nowinandroid/feature/search/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/search/impl/SearchViewModel.kt)

- [L31](/Users/dru/gitbase/nowinandroid/feature/search/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/search/impl/SearchViewModel.kt:31): `import dagger.hilt.android.lifecycle.HiltViewModel`
- [L42](/Users/dru/gitbase/nowinandroid/feature/search/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/search/impl/SearchViewModel.kt:42): `@HiltViewModel`

Alternative: Remove @HiltViewModel. Use lifecycle-aware ViewModelProvider.Factory backed by Dagger: Search requires CreationExtras saved state, Topic requires assisted ID and per-ID key, MainActivity remains activity-owned. Do not construct VMs outside ViewModelProvider.

## H086 — Build integration

Module: `:feature:settings:impl`; primary phase: 4; source set: `configuration/documentation`.

[feature/settings/impl/build.gradle.kts](/Users/dru/gitbase/nowinandroid/feature/settings/impl/build.gradle.kts)

- Indirect usage through feature convention; see dependency audit and module matrix.

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H087 — Compose factory call

Module: `:feature:settings:impl`; primary phase: 4; source set: `main`.

[feature/settings/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/settings/impl/SettingsDialog.kt](/Users/dru/gitbase/nowinandroid/feature/settings/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/settings/impl/SettingsDialog.kt)

- [L55](/Users/dru/gitbase/nowinandroid/feature/settings/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/settings/impl/SettingsDialog.kt:55): `import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel`
- [L76](/Users/dru/gitbase/nowinandroid/feature/settings/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/settings/impl/SettingsDialog.kt:76): `viewModel: SettingsViewModel = hiltViewModel(),`

Alternative: Use lifecycle viewModel(factory=...) with the same owner and key. Pass factory contracts through entry/screen integration, retaining Topic ID keys and ForYou/Interests NavKey arguments. Preserve explicitly supplied test ViewModels.

## H088 — ViewModel

Module: `:feature:settings:impl`; primary phase: 4; source set: `main`.

[feature/settings/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/settings/impl/SettingsViewModel.kt](/Users/dru/gitbase/nowinandroid/feature/settings/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/settings/impl/SettingsViewModel.kt)

- [L26](/Users/dru/gitbase/nowinandroid/feature/settings/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/settings/impl/SettingsViewModel.kt:26): `import dagger.hilt.android.lifecycle.HiltViewModel`
- [L35](/Users/dru/gitbase/nowinandroid/feature/settings/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/settings/impl/SettingsViewModel.kt:35): `@HiltViewModel`

Alternative: Remove @HiltViewModel. Use lifecycle-aware ViewModelProvider.Factory backed by Dagger: Search requires CreationExtras saved state, Topic requires assisted ID and per-ID key, MainActivity remains activity-owned. Do not construct VMs outside ViewModelProvider.

## H089 — Build integration

Module: `:feature:topic:api`; primary phase: 4; source set: `configuration/documentation`.

[feature/topic/api/build.gradle.kts](/Users/dru/gitbase/nowinandroid/feature/topic/api/build.gradle.kts)

- Indirect usage through feature convention; see dependency audit and module matrix.

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H090 — Build integration

Module: `:feature:topic:impl`; primary phase: 4; source set: `configuration/documentation`.

[feature/topic/impl/build.gradle.kts](/Users/dru/gitbase/nowinandroid/feature/topic/impl/build.gradle.kts)

- Indirect usage through feature convention; see dependency audit and module matrix.

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H091 — Compose factory call

Module: `:feature:topic:impl`; primary phase: 4; source set: `main`.

[feature/topic/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/topic/impl/TopicScreen.kt](/Users/dru/gitbase/nowinandroid/feature/topic/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/topic/impl/TopicScreen.kt)

- [L53](/Users/dru/gitbase/nowinandroid/feature/topic/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/topic/impl/TopicScreen.kt:53): `import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel`
- [L80](/Users/dru/gitbase/nowinandroid/feature/topic/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/topic/impl/TopicScreen.kt:80): `viewModel: TopicViewModel = hiltViewModel(),`

Alternative: Use lifecycle viewModel(factory=...) with the same owner and key. Pass factory contracts through entry/screen integration, retaining Topic ID keys and ForYou/Interests NavKey arguments. Preserve explicitly supplied test ViewModels.

## H092 — ViewModel

Module: `:feature:topic:impl`; primary phase: 4; source set: `main`.

[feature/topic/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/topic/impl/TopicViewModel.kt](/Users/dru/gitbase/nowinandroid/feature/topic/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/topic/impl/TopicViewModel.kt)

- [L33](/Users/dru/gitbase/nowinandroid/feature/topic/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/topic/impl/TopicViewModel.kt:33): `import dagger.hilt.android.lifecycle.HiltViewModel`
- [L42](/Users/dru/gitbase/nowinandroid/feature/topic/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/topic/impl/TopicViewModel.kt:42): `@HiltViewModel(assistedFactory = TopicViewModel.Factory::class)`

Alternative: Remove @HiltViewModel. Use lifecycle-aware ViewModelProvider.Factory backed by Dagger: Search requires CreationExtras saved state, Topic requires assisted ID and per-ID key, MainActivity remains activity-owned. Do not construct VMs outside ViewModelProvider.

## H093 — Compose factory call

Module: `:feature:topic:impl`; primary phase: 4; source set: `main`.

[feature/topic/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/topic/impl/navigation/TopicEntryProvider.kt](/Users/dru/gitbase/nowinandroid/feature/topic/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/topic/impl/navigation/TopicEntryProvider.kt)

- [L21](/Users/dru/gitbase/nowinandroid/feature/topic/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/topic/impl/navigation/TopicEntryProvider.kt:21): `import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel`
- [L41](/Users/dru/gitbase/nowinandroid/feature/topic/impl/src/main/kotlin/com/google/samples/apps/nowinandroid/feature/topic/impl/navigation/TopicEntryProvider.kt:41): `viewModel = hiltViewModel<TopicViewModel, Factory>(`

Alternative: Use lifecycle viewModel(factory=...) with the same owner and key. Pass factory contracts through entry/screen integration, retaining Topic ID keys and ForYou/Interests NavKey arguments. Preserve explicitly supplied test ViewModels.

## H094 — Catalog

Module: `(root)`; primary phase: 5; source set: `configuration/documentation`.

[gradle/libs.versions.toml](/Users/dru/gitbase/nowinandroid/gradle/libs.versions.toml)

- [L19](/Users/dru/gitbase/nowinandroid/gradle/libs.versions.toml:19): `androidxHiltLifecycleViewModelCompose = "1.3.0-alpha02"`
- [L45](/Users/dru/gitbase/nowinandroid/gradle/libs.versions.toml:45): `hilt = "2.59"`
- [L46](/Users/dru/gitbase/nowinandroid/gradle/libs.versions.toml:46): `hiltExt = "1.2.0"`
- [L100](/Users/dru/gitbase/nowinandroid/gradle/libs.versions.toml:100): `androidx-hilt-lifecycle-viewModelCompose = { group = "androidx.hilt", name = "hilt-lifecycle-viewmod...`
- [L132](/Users/dru/gitbase/nowinandroid/gradle/libs.versions.toml:132): `hilt-android = { group = "com.google.dagger", name = "hilt-android", version.ref = "hilt" }`
- [L133](/Users/dru/gitbase/nowinandroid/gradle/libs.versions.toml:133): `hilt-android-testing = { group = "com.google.dagger", name = "hilt-android-testing", version.ref = "...`
- [L134](/Users/dru/gitbase/nowinandroid/gradle/libs.versions.toml:134): `hilt-compiler = { group = "com.google.dagger", name = "hilt-compiler", version.ref = "hilt" }`
- [L135](/Users/dru/gitbase/nowinandroid/gradle/libs.versions.toml:135): `hilt-core = { group = "com.google.dagger", name = "hilt-core", version.ref = "hilt" }`
- [L136](/Users/dru/gitbase/nowinandroid/gradle/libs.versions.toml:136): `hilt-ext-compiler = { group = "androidx.hilt", name = "hilt-compiler", version.ref = "hiltExt" }`
- [L137](/Users/dru/gitbase/nowinandroid/gradle/libs.versions.toml:137): `hilt-ext-work = { group = "androidx.hilt", name = "hilt-work", version.ref = "hiltExt" }`
- [L189](/Users/dru/gitbase/nowinandroid/gradle/libs.versions.toml:189): `hilt = { id = "com.google.dagger.hilt.android", version.ref = "hilt" }`
- [L213](/Users/dru/gitbase/nowinandroid/gradle/libs.versions.toml:213): `nowinandroid-hilt = { id = "nowinandroid.hilt" }`

Alternative: See dependency-audit.md for plain Dagger runtime/compiler replacements and safe alias/version cleanup.

## H095 — Build integration

Module: `(root)`; primary phase: 5; source set: `configuration/documentation`.

[settings.gradle.kts](/Users/dru/gitbase/nowinandroid/settings.gradle.kts)

- [L83](/Users/dru/gitbase/nowinandroid/settings.gradle.kts:83): `include(":ui-test-hilt-manifest")`

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H096 — Build integration

Module: `:sync:sync-test`; primary phase: 5; source set: `configuration/documentation`.

[sync/sync-test/build.gradle.kts](/Users/dru/gitbase/nowinandroid/sync/sync-test/build.gradle.kts)

- [L18](/Users/dru/gitbase/nowinandroid/sync/sync-test/build.gradle.kts:18): `alias(libs.plugins.nowinandroid.hilt)`
- [L26](/Users/dru/gitbase/nowinandroid/sync/sync-test/build.gradle.kts:26): `implementation(libs.hilt.android.testing)`

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H097 — Test integration

Module: `:sync:sync-test`; primary phase: 5; source set: `main`.

[sync/sync-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/sync/test/TestSyncModule.kt](/Users/dru/gitbase/nowinandroid/sync/sync-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/sync/test/TestSyncModule.kt)

- [L25](/Users/dru/gitbase/nowinandroid/sync/sync-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/sync/test/TestSyncModule.kt:25): `import dagger.hilt.components.SingletonComponent`
- [L26](/Users/dru/gitbase/nowinandroid/sync/sync-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/sync/test/TestSyncModule.kt:26): `import dagger.hilt.testing.TestInstallIn`
- [L29](/Users/dru/gitbase/nowinandroid/sync/sync-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/sync/test/TestSyncModule.kt:29): `@TestInstallIn(`
- [L30](/Users/dru/gitbase/nowinandroid/sync/sync-test/src/main/kotlin/com/google/samples/apps/nowinandroid/core/sync/test/TestSyncModule.kt:30): `components = [SingletonComponent::class],`

Alternative: Keep Dagger bindings; use explicit test module selection excluding corresponding real modules instead of automatic Hilt installation/replacement. Preserve per-test fake identity and isolation.

## H098 — Build integration

Module: `:sync:work`; primary phase: 5; source set: `configuration/documentation`.

[sync/work/build.gradle.kts](/Users/dru/gitbase/nowinandroid/sync/work/build.gradle.kts)

- [L19](/Users/dru/gitbase/nowinandroid/sync/work/build.gradle.kts:19): `alias(libs.plugins.nowinandroid.hilt)`
- [L30](/Users/dru/gitbase/nowinandroid/sync/work/build.gradle.kts:30): `ksp(libs.hilt.ext.compiler)`
- [L34](/Users/dru/gitbase/nowinandroid/sync/work/build.gradle.kts:34): `implementation(libs.hilt.ext.work)`
- [L43](/Users/dru/gitbase/nowinandroid/sync/work/build.gradle.kts:43): `androidTestImplementation(libs.hilt.android.testing)`

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H099 — Test integration

Module: `:sync:work`; primary phase: 5; source set: `androidTest`.

[sync/work/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/sync/workers/SyncWorkerTest.kt](/Users/dru/gitbase/nowinandroid/sync/work/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/sync/workers/SyncWorkerTest.kt)

- [L26](/Users/dru/gitbase/nowinandroid/sync/work/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/sync/workers/SyncWorkerTest.kt:26): `import dagger.hilt.android.testing.HiltAndroidRule`
- [L27](/Users/dru/gitbase/nowinandroid/sync/work/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/sync/workers/SyncWorkerTest.kt:27): `import dagger.hilt.android.testing.HiltAndroidTest`
- [L33](/Users/dru/gitbase/nowinandroid/sync/work/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/sync/workers/SyncWorkerTest.kt:33): `@HiltAndroidTest`
- [L37](/Users/dru/gitbase/nowinandroid/sync/work/src/androidTest/kotlin/com/google/samples/apps/nowinandroid/sync/workers/SyncWorkerTest.kt:37): `val hiltRule = HiltAndroidRule(this)`

Alternative: Replace Hilt rule/application/activity setup with explicit test graph setup before UI launch; simple render tests may use plain Application. Retain assertions, qualifiers, and injection order.

## H100 — Graph/module installation

Module: `:sync:work`; primary phase: 5; source set: `demo`.

[sync/work/src/demo/kotlin/com/google/samples/apps/nowinandroid/sync/di/SyncModule.kt](/Users/dru/gitbase/nowinandroid/sync/work/src/demo/kotlin/com/google/samples/apps/nowinandroid/sync/di/SyncModule.kt)

- [L25](/Users/dru/gitbase/nowinandroid/sync/work/src/demo/kotlin/com/google/samples/apps/nowinandroid/sync/di/SyncModule.kt:25): `import dagger.hilt.InstallIn`
- [L26](/Users/dru/gitbase/nowinandroid/sync/work/src/demo/kotlin/com/google/samples/apps/nowinandroid/sync/di/SyncModule.kt:26): `import dagger.hilt.components.SingletonComponent`
- [L29](/Users/dru/gitbase/nowinandroid/sync/work/src/demo/kotlin/com/google/samples/apps/nowinandroid/sync/di/SyncModule.kt:29): `@InstallIn(SingletonComponent::class)`

Alternative: Keep Dagger modules/binds/providers and existing scopes; remove @InstallIn and explicitly include accessible module facades. While consumers remain Hilt-based, use narrow Hilt adapter including converted module; never include real and fake replacement bindings together.

## H101 — Context qualifier

Module: `:sync:work`; primary phase: 5; source set: `main`.

[sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/status/WorkManagerSyncManager.kt](/Users/dru/gitbase/nowinandroid/sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/status/WorkManagerSyncManager.kt)

- [L27](/Users/dru/gitbase/nowinandroid/sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/status/WorkManagerSyncManager.kt:27): `import dagger.hilt.android.qualifiers.ApplicationContext`
- [L37](/Users/dru/gitbase/nowinandroid/sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/status/WorkManagerSyncManager.kt:37): `@ApplicationContext private val context: Context,`

Alternative: Use project-owned javax.inject qualifier for application Context and bind it in AppComponent. Update providers/consumers together; temporarily bridge Hilt-qualified Context for remaining Hilt consumers, without creating a second app graph.

## H102 — Worker

Module: `:sync:work`; primary phase: 5; source set: `main`.

[sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/DelegatingWorker.kt](/Users/dru/gitbase/nowinandroid/sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/DelegatingWorker.kt)

- [L20](/Users/dru/gitbase/nowinandroid/sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/DelegatingWorker.kt:20): `import androidx.hilt.work.HiltWorkerFactory`
- [L25](/Users/dru/gitbase/nowinandroid/sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/DelegatingWorker.kt:25): `import dagger.hilt.EntryPoint`
- [L26](/Users/dru/gitbase/nowinandroid/sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/DelegatingWorker.kt:26): `import dagger.hilt.InstallIn`
- [L27](/Users/dru/gitbase/nowinandroid/sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/DelegatingWorker.kt:27): `import dagger.hilt.android.EntryPointAccessors`
- [L28](/Users/dru/gitbase/nowinandroid/sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/DelegatingWorker.kt:28): `import dagger.hilt.components.SingletonComponent`
- [L32](/Users/dru/gitbase/nowinandroid/sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/DelegatingWorker.kt:32): `* An entry point to retrieve the [HiltWorkerFactory] at runtime`
- [L34](/Users/dru/gitbase/nowinandroid/sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/DelegatingWorker.kt:34): `@EntryPoint`
- [L35](/Users/dru/gitbase/nowinandroid/sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/DelegatingWorker.kt:35): `@InstallIn(SingletonComponent::class)`
- [L36](/Users/dru/gitbase/nowinandroid/sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/DelegatingWorker.kt:36): `interface HiltWorkerFactoryEntryPoint {`
- [L37](/Users/dru/gitbase/nowinandroid/sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/DelegatingWorker.kt:37): `fun hiltWorkerFactory(): HiltWorkerFactory`
- [L52](/Users/dru/gitbase/nowinandroid/sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/DelegatingWorker.kt:52): `* A worker that delegates sync to another [CoroutineWorker] constructed with a [HiltWorkerFactory].`
- [L69](/Users/dru/gitbase/nowinandroid/sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/DelegatingWorker.kt:69): `EntryPointAccessors.fromApplication<HiltWorkerFactoryEntryPoint>(appContext)`
- [L70](/Users/dru/gitbase/nowinandroid/sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/DelegatingWorker.kt:70): `.hiltWorkerFactory()`

Alternative: Preserve DelegatingWorker identity and stored work data key. Replace Hilt entry-point lookup with an application graph contract returning plain WorkerFactory. Add SyncWorker Dagger assisted factory for Context/WorkerParameters; preserve retry, foreground info, delegation, constraints, unique work.

## H103 — Worker

Module: `:sync:work`; primary phase: 5; source set: `main`.

[sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/SyncWorker.kt](/Users/dru/gitbase/nowinandroid/sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/SyncWorker.kt)

- [L20](/Users/dru/gitbase/nowinandroid/sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/SyncWorker.kt:20): `import androidx.hilt.work.HiltWorker`
- [L50](/Users/dru/gitbase/nowinandroid/sync/work/src/main/kotlin/com/google/samples/apps/nowinandroid/sync/workers/SyncWorker.kt:50): `@HiltWorker`

Alternative: Preserve DelegatingWorker identity and stored work data key. Replace Hilt entry-point lookup with an application graph contract returning plain WorkerFactory. Add SyncWorker Dagger assisted factory for Context/WorkerParameters; preserve retry, foreground info, delegation, constraints, unique work.

## H104 — Graph/module installation

Module: `:sync:work`; primary phase: 5; source set: `prod`.

[sync/work/src/prod/kotlin/com/google/samples/apps/nowinandroid/sync/di/SyncModule.kt](/Users/dru/gitbase/nowinandroid/sync/work/src/prod/kotlin/com/google/samples/apps/nowinandroid/sync/di/SyncModule.kt)

- [L29](/Users/dru/gitbase/nowinandroid/sync/work/src/prod/kotlin/com/google/samples/apps/nowinandroid/sync/di/SyncModule.kt:29): `import dagger.hilt.InstallIn`
- [L30](/Users/dru/gitbase/nowinandroid/sync/work/src/prod/kotlin/com/google/samples/apps/nowinandroid/sync/di/SyncModule.kt:30): `import dagger.hilt.components.SingletonComponent`
- [L34](/Users/dru/gitbase/nowinandroid/sync/work/src/prod/kotlin/com/google/samples/apps/nowinandroid/sync/di/SyncModule.kt:34): `@InstallIn(SingletonComponent::class)`

Alternative: Keep Dagger modules/binds/providers and existing scopes; remove @InstallIn and explicitly include accessible module facades. While consumers remain Hilt-based, use narrow Hilt adapter including converted module; never include real and fake replacement bindings together.

## H105 — Framework injection

Module: `:sync:work`; primary phase: 5; source set: `prod`.

[sync/work/src/prod/kotlin/com/google/samples/apps/nowinandroid/sync/services/SyncNotificationsService.kt](/Users/dru/gitbase/nowinandroid/sync/work/src/prod/kotlin/com/google/samples/apps/nowinandroid/sync/services/SyncNotificationsService.kt)

- [L22](/Users/dru/gitbase/nowinandroid/sync/work/src/prod/kotlin/com/google/samples/apps/nowinandroid/sync/services/SyncNotificationsService.kt:22): `import dagger.hilt.android.AndroidEntryPoint`
- [L27](/Users/dru/gitbase/nowinandroid/sync/work/src/prod/kotlin/com/google/samples/apps/nowinandroid/sync/services/SyncNotificationsService.kt:27): `@AndroidEntryPoint`

Alternative: Explicitly inject service from application graph contract before callback field access; preserve Firebase filtering and Sync.initialize.

## H106 — Documentation/metadata

Module: `:ui-test-hilt-manifest`; primary phase: 5; source set: `configuration/documentation`.

[ui-test-hilt-manifest/README.md](/Users/dru/gitbase/nowinandroid/ui-test-hilt-manifest/README.md)

- [L1](/Users/dru/gitbase/nowinandroid/ui-test-hilt-manifest/README.md:1): `# ':ui-test-hilt-manifest'`
- [L14](/Users/dru/gitbase/nowinandroid/ui-test-hilt-manifest/README.md:14): `:ui-test-hilt-manifest[ui-test-hilt-manifest]:::android-library`

Alternative: Update architecture/helper documentation and packaging metadata to verified final DI setup during Phases 5–7; retain historical migration records.

## H107 — Build integration

Module: `:ui-test-hilt-manifest`; primary phase: 5; source set: `configuration/documentation`.

[ui-test-hilt-manifest/build.gradle.kts](/Users/dru/gitbase/nowinandroid/ui-test-hilt-manifest/build.gradle.kts)

- [L18](/Users/dru/gitbase/nowinandroid/ui-test-hilt-manifest/build.gradle.kts:18): `alias(libs.plugins.nowinandroid.hilt)`
- [L22](/Users/dru/gitbase/nowinandroid/ui-test-hilt-manifest/build.gradle.kts:22): `namespace = "com.google.samples.apps.nowinandroid.uitesthiltmanifest"`

Alternative: Replace direct/inherited Hilt runtime/compiler/testing/plugin wiring with Dagger/KSP wiring where generation is needed. Remove Compose Hilt from feature convention; retain Room KSP. See dependency audit and phase matrix.

## H108 — Manifest/test helper

Module: `:ui-test-hilt-manifest`; primary phase: 5; source set: `main`.

[ui-test-hilt-manifest/src/main/AndroidManifest.xml](/Users/dru/gitbase/nowinandroid/ui-test-hilt-manifest/src/main/AndroidManifest.xml)

- [L26](/Users/dru/gitbase/nowinandroid/ui-test-hilt-manifest/src/main/AndroidManifest.xml:26): `android:name=".HiltComponentActivity"`

Alternative: Use ordinary ComponentActivity helper and explicit test application/graph setup; update manifest class/package and consumers together. Preserve production registrations.

## H109 — Test activity

Module: `:ui-test-hilt-manifest`; primary phase: 5; source set: `main`.

[ui-test-hilt-manifest/src/main/kotlin/com/google/samples/apps/nowinandroid/uitesthiltmanifest/HiltComponentActivity.kt](/Users/dru/gitbase/nowinandroid/ui-test-hilt-manifest/src/main/kotlin/com/google/samples/apps/nowinandroid/uitesthiltmanifest/HiltComponentActivity.kt)

- [L17](/Users/dru/gitbase/nowinandroid/ui-test-hilt-manifest/src/main/kotlin/com/google/samples/apps/nowinandroid/uitesthiltmanifest/HiltComponentActivity.kt:17): `package com.google.samples.apps.nowinandroid.uitesthiltmanifest`
- [L20](/Users/dru/gitbase/nowinandroid/ui-test-hilt-manifest/src/main/kotlin/com/google/samples/apps/nowinandroid/uitesthiltmanifest/HiltComponentActivity.kt:20): `import dagger.hilt.android.AndroidEntryPoint`
- [L26](/Users/dru/gitbase/nowinandroid/ui-test-hilt-manifest/src/main/kotlin/com/google/samples/apps/nowinandroid/uitesthiltmanifest/HiltComponentActivity.kt:26): `@AndroidEntryPoint`
- [L27](/Users/dru/gitbase/nowinandroid/ui-test-hilt-manifest/src/main/kotlin/com/google/samples/apps/nowinandroid/uitesthiltmanifest/HiltComponentActivity.kt:27): `class HiltComponentActivity : ComponentActivity()`

Alternative: Replace HiltComponentActivity with ordinary ComponentActivity and explicit test factory provisioning; update helper module/manifest/consumers together.
