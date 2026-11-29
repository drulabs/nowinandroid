# Dependency and plugin audit

**✅ Final migration status: complete within the agreed verification scope.** All seven phases are complete. The 12 approved Hilt catalog declarations are removed, source/build/resolved-dependency audits found no active Hilt consumer/artifact within the documented scope, and post-cleanup automated checks passed. The user confirmed all six Phase 7 manual journeys passed and recorded no additional observations. R01–R08 are closed. Production messaging remains skipped; actual backend retry was not verified and explicitly deemed unnecessary. Device-wide process death, unverified backend/message delivery and performance remain unclaimed. See the [Phase 7 results](../reports/Phase7_migration.report.md) and [final migration report](../reports/Final_migration.report.md). Earlier summaries below preserve historical evidence.

## Phase 6 review update

Independently checked current module/convention scripts, graph compositions and the guarded runtime baselines. No active Hilt Gradle consumer or runtime bridge remains; no remaining cross-module dependency prevents the Dagger implementation. The exact remaining catalog candidates are recorded in [Phase 6 / C6-09](../reports/Phase6_migration.report.md#phase-7-removal-candidates-and-prerequisites): seven library aliases, two plugin aliases and three version keys. They remain untouched for Phase 7 approval. Ordinary Dagger and KSP/Room declarations are retained. Targeted dependency guards passed; this review does not replace the final comprehensive configuration audit.

## Phase 5 execution update

Remaining module Hilt dependencies/processors, root plugin application, convention implementation/registration and helper-module wiring are removed. Plain Dagger/KSP now compiles production and test graphs. Both guarded runtime baselines (app prodRelease and Catalog release) were regenerated and verified: ordinary Dagger 2.59 remains; Hilt and AndroidX Hilt artifacts are absent. No library version upgrade was made. The seven library aliases, two plugin aliases and three version keys remain unused in libs.versions.toml for Phase 7's explicit removal approval. See [Phase 5 report](../reports/Phase5_migration.report.md) for exact dependency additions, classpath requirements, validation limits and manual closeout (seven passes; production messaging explicitly skipped by user direction). The audit below is the preserved Phase 1 baseline.

No dependencies were changed. Baseline Dagger/Hilt 2.59; AndroidX Hilt Work/compiler 1.2.0; Hilt lifecycle Compose 1.3.0-alpha02; Kotlin 2.3.0; KSP 2.3.4; AGP 9.3.2; Gradle 9.7.1. Shell Java is 21.0.1; Android Studio's Gradle JDK may differ. Audit is source/configuration based, not a newly resolved dependency graph.

## Catalog candidates

Exact source declarations in [libs.versions.toml](/Users/dru/gitbase/nowinandroid/gradle/libs.versions.toml):

- [L19](/Users/dru/gitbase/nowinandroid/gradle/libs.versions.toml:19): `androidxHiltLifecycleViewModelCompose = "1.3.0-alpha02"`
- [L45](/Users/dru/gitbase/nowinandroid/gradle/libs.versions.toml:45): `hilt = "2.59"`
- [L46](/Users/dru/gitbase/nowinandroid/gradle/libs.versions.toml:46): `hiltExt = "1.2.0"`
- [L100](/Users/dru/gitbase/nowinandroid/gradle/libs.versions.toml:100): `androidx-hilt-lifecycle-viewModelCompose = { group = "androidx.hilt", name = "hilt-lifecycle-viewmodel-compose", version.ref = "androidxHiltLifecycleViewModelCompose" }`
- [L132](/Users/dru/gitbase/nowinandroid/gradle/libs.versions.toml:132): `hilt-android = { group = "com.google.dagger", name = "hilt-android", version.ref = "hilt" }`
- [L133](/Users/dru/gitbase/nowinandroid/gradle/libs.versions.toml:133): `hilt-android-testing = { group = "com.google.dagger", name = "hilt-android-testing", version.ref = "hilt" }`
- [L134](/Users/dru/gitbase/nowinandroid/gradle/libs.versions.toml:134): `hilt-compiler = { group = "com.google.dagger", name = "hilt-compiler", version.ref = "hilt" }`
- [L135](/Users/dru/gitbase/nowinandroid/gradle/libs.versions.toml:135): `hilt-core = { group = "com.google.dagger", name = "hilt-core", version.ref = "hilt" }`
- [L136](/Users/dru/gitbase/nowinandroid/gradle/libs.versions.toml:136): `hilt-ext-compiler = { group = "androidx.hilt", name = "hilt-compiler", version.ref = "hiltExt" }`
- [L137](/Users/dru/gitbase/nowinandroid/gradle/libs.versions.toml:137): `hilt-ext-work = { group = "androidx.hilt", name = "hilt-work", version.ref = "hiltExt" }`
- [L189](/Users/dru/gitbase/nowinandroid/gradle/libs.versions.toml:189): `hilt = { id = "com.google.dagger.hilt.android", version.ref = "hilt" }`
- [L213](/Users/dru/gitbase/nowinandroid/gradle/libs.versions.toml:213): `nowinandroid-hilt = { id = "nowinandroid.hilt" }`

There are **7 Hilt library aliases**, **2 plugin aliases** (external Hilt and project convention), and **3 Hilt-related version keys**. Dagger/Hilt version key `hilt` currently only supports Hilt entries; introduce an explicitly named Dagger version key before removing it or carefully rename references. Do not delete version 2.59 just because the key contains Hilt.

| Candidate | Required action before removal |
| --- | --- |
| hilt-android, hilt-core | All direct Hilt imports and convention applications gone; plain Dagger runtime declared where needed |
| hilt-compiler | Replace Hilt graph processing with dagger-compiler in relevant production/test configurations; remove generated Hilt consumers |
| hilt-android-testing | Replace test rules/applications/annotations/helper setup, including simple render-test @Config usages |
| androidx-hilt-lifecycle-viewModelCompose | Replace every hiltViewModel call and inherited feature-convention dependency |
| hilt-ext-work, hilt-ext-compiler | Replace worker entry point/factory lookup and provide explicit SyncWorker assisted factory |
| external hilt plugin | Remove root apply-false declaration, core:navigation direct alias, convention-injected plugin and every consumer |
| nowinandroid-hilt convention alias/registration/class | Every direct and inherited consumer migrated; add dedicated Dagger convention first |
| hiltExt, androidxHiltLifecycleViewModelCompose versions | No remaining library reference |

## Required pure Dagger wiring

Add `com.google.dagger:dagger` and `com.google.dagger:dagger-compiler` using an aligned Dagger version. Prefer the current pinned version initially; confirm compatibility when compiling the new graph rather than silently upgrading the toolchain. The current official KSP guide describes newer Dagger/KSP versions than this checkout; record that limitation (see dagger-guides.md). Apply Dagger compiler to code-generation source sets including explicit app test components. Hilt test processor configurations are not a substitute for processing new plain Dagger components.

Keep `javax.inject`, `dagger.assisted`, `dagger.Lazy`, scope/qualifier definitions and normal binding annotations. `:core:domain` applies KSP but declares no compiler directly; verify/establish intentional Dagger factory generation for its Inject use cases. Do not assume transitive Hilt magically provides the final compiler configuration.

Keep KSP for Room: AndroidRoomConventionPlugin explicitly applies KSP and supplies room-compiler. The Hilt convention also adds `kotlin.metadata` to KSP; determine whether that extra processor-path dependency is still necessary with the selected Dagger setup before removing its consumer or catalog alias. It shares the Kotlin version, which must remain. Kotlin metadata is not itself Hilt.

## Direct and inherited consumers

### H006: [app/build.gradle.kts](/Users/dru/gitbase/nowinandroid/app/build.gradle.kts)

- L24: `alias(libs.plugins.nowinandroid.hilt)`
- L37: `// Custom test runner to set up Hilt dependency graph`
- L110: `ksp(libs.hilt.compiler)`
- L113: `debugImplementation(projects.uiTestHiltManifest)`
- L115: `kspTest(libs.hilt.compiler)`
- L119: `testImplementation(libs.hilt.android.testing)`
- L134: `androidTestImplementation(libs.hilt.android.testing)`

### H017: [build-logic/convention/build.gradle.kts](/Users/dru/gitbase/nowinandroid/build-logic/convention/build.gradle.kts)

- L98: `register("hilt") {`
- L99: `id = libs.plugins.nowinandroid.hilt.get().pluginId`
- L100: `implementationClass = "HiltConventionPlugin"`

### H018: [build-logic/convention/src/main/kotlin/AndroidFeatureImplConventionPlugin.kt](/Users/dru/gitbase/nowinandroid/build-logic/convention/src/main/kotlin/AndroidFeatureImplConventionPlugin.kt)

- L30: `apply(plugin = "nowinandroid.hilt")`
- L43: `"implementation"(libs.findLibrary("androidx.hilt.lifecycle.viewModelCompose").get())`

### H019: [build-logic/convention/src/main/kotlin/HiltConventionPlugin.kt](/Users/dru/gitbase/nowinandroid/build-logic/convention/src/main/kotlin/HiltConventionPlugin.kt)

- L24: `class HiltConventionPlugin : Plugin<Project> {`
- L30: `"ksp"(libs.findLibrary("hilt.compiler").get())`
- L37: `"implementation"(libs.findLibrary("hilt.core").get())`
- L43: `apply(plugin = "dagger.hilt.android.plugin")`
- L45: `"implementation"(libs.findLibrary("hilt.android").get())`

### H020: [build-logic/convention/src/main/kotlin/com/google/samples/apps/nowinandroid/Jacoco.kt](/Users/dru/gitbase/nowinandroid/build-logic/convention/src/main/kotlin/com/google/samples/apps/nowinandroid/Jacoco.kt)

- L45: `"**/*_Hilt*.class",`
- L46: `"**/Hilt_*.class",`

### H021: [build.gradle.kts](/Users/dru/gitbase/nowinandroid/build.gradle.kts)

- L36: `alias(libs.plugins.hilt) apply false`

### H022: [core/analytics/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/analytics/build.gradle.kts)

- L19: `alias(libs.plugins.nowinandroid.hilt)`

### H025: [core/common/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/common/build.gradle.kts)

- L18: `alias(libs.plugins.nowinandroid.hilt)`

### H028: [core/data-test/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/data-test/build.gradle.kts)

- L18: `alias(libs.plugins.nowinandroid.hilt)`
- L28: `implementation(libs.hilt.android.testing)`

### H030: [core/data/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/data/build.gradle.kts)

- L19: `alias(libs.plugins.nowinandroid.hilt)`

### H036: [core/database/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/database/build.gradle.kts)

- L21: `alias(libs.plugins.nowinandroid.hilt)`

### H039: [core/datastore-test/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/datastore-test/build.gradle.kts)

- L18: `alias(libs.plugins.nowinandroid.hilt)`
- L26: `implementation(libs.hilt.android.testing)`

### H041: [core/datastore/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/datastore/build.gradle.kts)

- L20: `alias(libs.plugins.nowinandroid.hilt)`

### H043: [core/designsystem/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/designsystem/build.gradle.kts)

- L45: `testImplementation(libs.hilt.android.testing)`

### H053: [core/navigation/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/navigation/build.gradle.kts)

- L19: `alias(libs.plugins.nowinandroid.hilt)`
- L20: `alias(libs.plugins.hilt)`

### H054: [core/network/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/network/build.gradle.kts)

- L24: `alias(libs.plugins.nowinandroid.hilt)`

### H059: [core/notifications/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/notifications/build.gradle.kts)

- L18: `alias(libs.plugins.nowinandroid.hilt)`

### H063: [core/screenshot-testing/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/screenshot-testing/build.gradle.kts)

- L19: `alias(libs.plugins.nowinandroid.hilt)`

### H064: [core/testing/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/testing/build.gradle.kts)

- L18: `alias(libs.plugins.nowinandroid.hilt)`
- L35: `implementation(libs.hilt.android.testing)`

### H068: [feature/bookmarks/api/build.gradle.kts](/Users/dru/gitbase/nowinandroid/feature/bookmarks/api/build.gradle.kts)



### H069: [feature/bookmarks/impl/build.gradle.kts](/Users/dru/gitbase/nowinandroid/feature/bookmarks/impl/build.gradle.kts)



### H072: [feature/foryou/api/build.gradle.kts](/Users/dru/gitbase/nowinandroid/feature/foryou/api/build.gradle.kts)



### H073: [feature/foryou/impl/build.gradle.kts](/Users/dru/gitbase/nowinandroid/feature/foryou/impl/build.gradle.kts)

- L36: `testImplementation(libs.hilt.android.testing)`

### H077: [feature/interests/api/build.gradle.kts](/Users/dru/gitbase/nowinandroid/feature/interests/api/build.gradle.kts)



### H078: [feature/interests/impl/build.gradle.kts](/Users/dru/gitbase/nowinandroid/feature/interests/impl/build.gradle.kts)

- L42: `testImplementation(libs.hilt.android.testing)`
- L43: `testImplementation(projects.uiTestHiltManifest)`

### H082: [feature/search/api/build.gradle.kts](/Users/dru/gitbase/nowinandroid/feature/search/api/build.gradle.kts)



### H083: [feature/search/impl/build.gradle.kts](/Users/dru/gitbase/nowinandroid/feature/search/impl/build.gradle.kts)



### H086: [feature/settings/impl/build.gradle.kts](/Users/dru/gitbase/nowinandroid/feature/settings/impl/build.gradle.kts)



### H089: [feature/topic/api/build.gradle.kts](/Users/dru/gitbase/nowinandroid/feature/topic/api/build.gradle.kts)



### H090: [feature/topic/impl/build.gradle.kts](/Users/dru/gitbase/nowinandroid/feature/topic/impl/build.gradle.kts)



### H095: [settings.gradle.kts](/Users/dru/gitbase/nowinandroid/settings.gradle.kts)

- L83: `include(":ui-test-hilt-manifest")`

### H096: [sync/sync-test/build.gradle.kts](/Users/dru/gitbase/nowinandroid/sync/sync-test/build.gradle.kts)

- L18: `alias(libs.plugins.nowinandroid.hilt)`
- L26: `implementation(libs.hilt.android.testing)`

### H098: [sync/work/build.gradle.kts](/Users/dru/gitbase/nowinandroid/sync/work/build.gradle.kts)

- L19: `alias(libs.plugins.nowinandroid.hilt)`
- L30: `ksp(libs.hilt.ext.compiler)`
- L34: `implementation(libs.hilt.ext.work)`
- L43: `androidTestImplementation(libs.hilt.android.testing)`

### H107: [ui-test-hilt-manifest/build.gradle.kts](/Users/dru/gitbase/nowinandroid/ui-test-hilt-manifest/build.gradle.kts)

- L18: `alias(libs.plugins.nowinandroid.hilt)`
- L22: `namespace = "com.google.samples.apps.nowinandroid.uitesthiltmanifest"`

## Non-obvious consumers

- AndroidFeatureImplConventionPlugin applies nowinandroid.hilt and adds AndroidX Hilt lifecycle Compose to **six impl modules plus feature:topic:api**, because that API module also applies the impl convention. The other four API modules do not apply the impl convention; their Hilt exposure is transitive through core:navigation. Their inventory entries are verification targets, not direct plugin-removal sites.
- core:navigation applies both nowinandroid.hilt and libs.plugins.hilt. Inspect both declarations, even though their application may be idempotent.
- app's explicit ksp(hilt.compiler) overlaps the convention's compiler wiring; inspect actual configuration before replacing, and keep the plain compiler only where needed.
- core:screenshot-testing has plugin-only Hilt use and supplies a test theme. Removing Hilt must not remove its theme or Roborazzi APIs.
- app's test runner and sync:work's test runner point at core:testing/NiaTestRunner. The runner itself imports HiltTestApplication. Their string declarations do not contain Hilt, so grep alone would miss them.
- app-nia-catalog/dependencies/releaseRuntimeClasspath.txt and app/dependencies/prodReleaseRuntimeClasspath.txt contain Hilt artifacts. They are dependency-guard baselines, not fresh resolution evidence; regenerate/review after graph cleanup rather than deleting selected lines to hide dependencies.
- Jacoco.kt excludes generated Hilt class names. Review final exclusions separately from dependency removal; preserve other generated Android exclusions.

## Safe removal order

Remove each module's unused Hilt declarations as it migrates, retaining documented temporary adapters when needed. Leave root/convention shared declarations while consumers exist. Phase 5 targets root/test/bootstrap integration; Phase 6 reviews blockers; Phase 7 requests approval for exact remaining dependency cleanup candidates. Final verification must inspect resolved runtime and test classpaths as well as grep, especially through shared test helpers and feature conventions.
