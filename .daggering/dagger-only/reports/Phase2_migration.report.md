# Phase 2 migration report

## Status and baseline

- Branch: `experiment/pure-dagger`.
- Baseline commit: `7f3b9b389a76633cb75a9d6538c1a5a4d19d8eb2` (clean working tree at execution start).
- Date: 2026-11-29.
- Implementation: complete for the eight assigned modules, with documented cross-phase integration edits.
- Automated verification: **passed**, including foundation tests, both app flavors, app/Interests tests, formatting, and catalog assembly.
- Manual verification: **passed, user-confirmed for all five journeys**. Main app and Nia Catalog retain the same observed behavior, with no duplicate content or crashes. Phase 2 is complete.
- Phase 3 has not started. No commit or push was performed.

## Scope

Assigned: `:core:common`, `:core:navigation`, `:core:designsystem`, `:core:screenshot-testing`, `:core:domain`, `:core:model`, `:core:datastore-proto`, and `:lint`.

Model, datastore-proto, and lint needed no DI source changes; their code was exercised through tests/compilation. Build logic/catalog are Phase 5-owned prerequisites edited now. The temporary adapters in core:data and replacement reference in core:testing are necessary cross-phase integration edits. App bootstrap, feature ViewModels, data bindings, services and workers remain Hilt-managed for later phases.

## Changes and decisions

1. Added `nowinandroid.dagger` convention using plain Dagger runtime and KSP compiler, without Android Hilt plugin application. Dagger is pinned to 2.59, matching the existing Hilt/Dagger runtime; no Kotlin/KSP/AGP upgrade.
2. Applied that convention to common and domain. Common's modules no longer import/install into Hilt. CoroutineScopesModule is now public so explicit module inclusion works across module boundaries; binding signatures, singleton scope, SupervisorJob and dispatcher selection are unchanged.
3. Added separately includable `DispatchersHiltModule` and `CoroutineScopesHiltModule` in core:data. **Location differs from the initial app-owned adapter proposal:** core:testing already depends on core:data, so its TestInstallIn can replace DispatchersHiltModule without an app dependency cycle. Both the app and shared test graphs see these adapters. No second singleton component was created.
4. Changed TestDispatchersModule's replacement target from the now-pure DispatchersModule to DispatchersHiltModule. Coroutine scope inclusion stays separate, so fake dispatchers are not overridden by an aggregate containing production dispatchers.
5. Removed both Hilt plugin applications from core:navigation; Navigation3 state/store code is unchanged. Removed plugin-only Hilt from screenshot-testing without changing its theme or Roborazzi APIs.
6. Removed design-system Hilt testing dependency. Nine render-test files now use Robolectric's default Application by omitting the Hilt application override; display qualifiers, rendering and assertions remain unchanged.
7. Added two actual Dagger graph tests: production qualified dispatchers/application scope, and test dispatcher substitution with scope isolation across component instances. Common explicitly configures kspTest for these test components.

## Files affected

### Created

- [build-logic/convention/src/main/kotlin/DaggerConventionPlugin.kt](/Users/dru/gitbase/nowinandroid/build-logic/convention/src/main/kotlin/DaggerConventionPlugin.kt)
- [core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/DispatchersHiltModule.kt](/Users/dru/gitbase/nowinandroid/core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/DispatchersHiltModule.kt)
- [core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/CoroutineScopesHiltModule.kt](/Users/dru/gitbase/nowinandroid/core/data/src/main/kotlin/com/google/samples/apps/nowinandroid/core/data/di/CoroutineScopesHiltModule.kt)
- [core/common/src/test/kotlin/com/google/samples/apps/nowinandroid/core/common/network/di/CommonGraphTest.kt](/Users/dru/gitbase/nowinandroid/core/common/src/test/kotlin/com/google/samples/apps/nowinandroid/core/common/network/di/CommonGraphTest.kt)

### Modified

- [gradle/libs.versions.toml](/Users/dru/gitbase/nowinandroid/gradle/libs.versions.toml)
- [build-logic/convention/build.gradle.kts](/Users/dru/gitbase/nowinandroid/build-logic/convention/build.gradle.kts)
- [core/common/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/common/build.gradle.kts)
- [core/domain/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/domain/build.gradle.kts)
- [core/navigation/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/navigation/build.gradle.kts)
- [core/screenshot-testing/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/screenshot-testing/build.gradle.kts)
- [core/designsystem/build.gradle.kts](/Users/dru/gitbase/nowinandroid/core/designsystem/build.gradle.kts)
- [core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/network/di/DispatchersModule.kt](/Users/dru/gitbase/nowinandroid/core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/network/di/DispatchersModule.kt)
- [core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/network/di/CoroutineScopesModule.kt](/Users/dru/gitbase/nowinandroid/core/common/src/main/kotlin/com/google/samples/apps/nowinandroid/core/common/network/di/CoroutineScopesModule.kt)
- [core/testing/src/main/kotlin/com/google/samples/apps/nowinandroid/core/testing/di/TestDispatchersModule.kt](/Users/dru/gitbase/nowinandroid/core/testing/src/main/kotlin/com/google/samples/apps/nowinandroid/core/testing/di/TestDispatchersModule.kt)
- [core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/BackgroundScreenshotTests.kt](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/BackgroundScreenshotTests.kt)
- [core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/ButtonScreenshotTests.kt](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/ButtonScreenshotTests.kt)
- [core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/FilterChipScreenshotTests.kt](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/FilterChipScreenshotTests.kt)
- [core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/IconButtonScreenshotTests.kt](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/IconButtonScreenshotTests.kt)
- [core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/LoadingWheelScreenshotTests.kt](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/LoadingWheelScreenshotTests.kt)
- [core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/NavigationScreenshotTests.kt](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/NavigationScreenshotTests.kt)
- [core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/TabsScreenshotTests.kt](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/TabsScreenshotTests.kt)
- [core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/TagScreenshotTests.kt](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/TagScreenshotTests.kt)
- [core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/TopAppBarScreenshotTests.kt](/Users/dru/gitbase/nowinandroid/core/designsystem/src/test/kotlin/com/google/samples/apps/nowinandroid/core/designsystem/TopAppBarScreenshotTests.kt)

### Deleted

None.

Migration records updated separately: this report, PLAN.md, the discovery inventory status, Hilt retention register, discovery index and findings closeout status. Original Phase 1 measurements remain historical baseline data.

## Dependency audit and retained Hilt

- Added catalog `dagger` version 2.59, `dagger` runtime alias, `dagger-compiler` alias, and `nowinandroid-dagger` project plugin alias/registration.
- Common: replaced Hilt convention/core/compiler with Dagger convention/runtime/compiler; added Dagger test processor.
- Domain: replaced bare KSP plugin application with Dagger convention for intentional factory generation. Its existing javax.inject dependency remains valid.
- Navigation: removed nowinandroid.hilt and external hilt plugin declarations; no replacement DI dependency is needed.
- Screenshot-testing: removed Hilt convention/runtime/compiler; no replacement DI dependency is needed.
- Designsystem: removed hilt-android-testing after removing HiltTestApplication overrides.
- Kept all catalog Hilt entries and Hilt convention for remaining consumers. Kept KSP and Room processors. Existing Hilt convention's kotlin.metadata is untouched.
- **R01 active:** two core:data adapters are deliberate temporary Hilt usages; remove when explicit app/test module lists replace Hilt (target Phase 5). Core:testing still uses Hilt TestInstallIn against the dispatcher adapter (R07).
- **R08 active:** domain still consumes Phase 3 data APIs and Phase 5 test support that use Hilt. Transitive Hilt can therefore remain on its classpaths; no claim is made that all resolved classpaths are Hilt-free. Direct Hilt declarations in the eight assigned modules are removed.

## Automated validation

### Foundation checks and consuming app graphs — passed

```text
./gradlew :core:common:test :core:navigation:testDemoDebugUnitTest :core:domain:testDemoDebugUnitTest :core:designsystem:testDemoDebugUnitTest :lint:test :app:assembleDemoDebug :app:assembleProdDebug --continue --console=plain
```

Result: exit 0, BUILD SUCCESSFUL in 3m 40s. Common's generated Dagger test components compiled and both new tests passed. Foundation local tests completed, lint:test was up-to-date, and demo/prod app APK assembly succeeded. Model and protobuf outputs were compiled as dependencies. This establishes both production Hilt graphs remain connected to the converted common modules.

### Integration, formatting and catalog checks

```text
./gradlew spotlessCheck :app:testDemoDebugUnitTest :feature:interests:impl:testDemoDebugUnitTest :app-nia-catalog:assembleDebug --continue --console=plain
```

Result: exit 0, BUILD SUCCESSFUL in 1m 12s. All Spotless checks passed; app and Interests local UI/test graphs passed, validating the new dispatcher replacement target. Catalog debug APK assembled successfully. No formatting fixes or screenshot baseline changes were needed.

`git diff --check` also passed. Gradle logs for this session: shell-5.log (foundation/build run) and shell-7.log (integration/format/catalog run). Standard module reports are under `<module>/build/reports/tests/<task>/index.html`; these were not used to infer a new coverage percentage.

### Limitations

No device/instrumented tests, performance traces, or new coverage measurement were run. Historical three ForYou screenshot failures are not claimed fixed or reproduced here; that feature suite is outside these checks. Do not generate screenshot baselines. Gradle emitted existing-style AGP disabled-androidTest warnings, Kotlin annotation-target warnings and lint-report deprecation warnings; these did not fail the foundation build.

## Final Hilt grep verification

Android Studio grep pattern `(?i)hilt`, separately scoped to all eight assigned module directories, including source/tests/Gradle scripts: **no matches in each module** after sync. New DaggerConventionPlugin also has no Hilt matches. No exclusions were passed for these module searches; IDE-excluded generated/build outputs are outside source verification.

Additional compatibility search: `DispatchersHiltModule|CoroutineScopesHiltModule` under core finds exactly the two adapter declarations and the import/replacement target in TestDispatchersModule. These are registered R01/R07 exceptions outside assigned modules. Existing root/catalog/Hilt convention and other unmigrated modules intentionally retain Hilt (R08). Ordinary Dagger/Inject annotations are preserved. Whole-repository absence is a Phase 7 criterion, not a Phase 2 claim.

## Manual validation — passed (user-confirmed)

Use the existing installed data if available; do not uninstall or clear storage merely for these checks. Run the newly built demoDebug app from Android Studio (and prodDebug as appropriate to your existing configuration).

| Journey         | Actions                                                                                                          | Expected behavior / affected path                                                                                  |
|-----------------|------------------------------------------------------------------------------------------------------------------|--------------------------------------------------------------------------------------------------------------------|
| Launch and feed | Launch Now in Android; wait for For You to settle. If onboarding is shown, choose a topic and continue as usual. | Same launch/loading/feed behavior; common dispatchers and app CoroutineScope are available to data/sync consumers. |
| Navigation      | For You → Interests → open a topic → Back → switch top-level destination and return.                             | Same detail/back behavior and destination state; Navigation3 owner/store code is unchanged.                        |
| Theme           | Open Settings; change dark/light/system theme, return to the feed, then relaunch.                                | Preference applies and persists with the same behavior; data flows run on the original dispatcher bindings.        |
| Recreation      | With Interests/topic or feed open, rotate the device and navigate Back.                                          | No injection crash, lost destination, unexpected duplicate screen or theme reset.                                  |
| Catalog         | Run app-nia-catalog debug; browse its component examples.                                                        | Components render normally; removing Hilt from screenshot support/designsystem has not changed their UI.           |

All five journeys above were completed by the user. Reported outcome: similar behavior, no duplicate content, and no crashes in the main app or Nia Catalog. IDE context also reports successful build/run for both applications. Device/API and manually tested flavor were not specified; no additional environment coverage is inferred.

## Concerns for later review

- C2-01 / Phase 5: remove core:data compatibility adapters only when final app/test graphs explicitly install pure common modules; update TestDispatchersModule at the same time.
- C2-02 / Phases 3–5: keep production/fake module lists individually selectable; avoid including production dispatchers inside a facade used by tests.
- C2-03 / Phase 7: remove unused remaining Hilt catalog/convention/dependencies only after checking consumers and following the approval rule for final leftovers.
- C2-04 / resolved: the user completed all five documented journeys and confirmed equivalent observed behavior without duplicate content or crashes in either app.

## User inputs

- Authorized Phase 2 execution after committing .daggering; requested behavior parity remains the acceptance baseline.
- Manual results: "manual verification of all 5 journeys complete. similar behaviour no duplicate content or crashes in main app or nia catalog app."
- Outcome: manual validation accepted; Phase 2 closed. Phase 3 requires a separate execution request.
