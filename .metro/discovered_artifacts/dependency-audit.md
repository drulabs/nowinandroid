# Dependency audit — initial evidence

## Observed direct integration

- Catalog version dagger = 2.59; libraries com.google.dagger:dagger and dagger-compiler.
- Catalog project plugin nowinandroid.dagger.
- DaggerConventionPlugin applies KSP and adds implementation runtime plus ksp compiler.
- Convention build registers DaggerConventionPlugin.
- App adds kspTest and kspAndroidTest compiler inputs.
- core/common adds kspTest compiler input.
- sync/work adds kspAndroidTest compiler input.
- Multiple shared modules apply the Dagger convention; feature conventions must be inspected for inherited consumers.
- core/domain directly declares javax.inject.
- No Metro runtime/plugin has been added.

## Phase 1 work

For every alias/version/plugin, record all direct and inherited consumers, source-set/variant configurations and exact deletion condition. Inspect root/included-build plugin classpaths and Room/KSP ownership separately.

Select and pin Metro runtime/plugin consistently, including convention-build classpath needs. Inventory actual configurations with Gradle tooling; do not invent configuration names.

## Resolved audit matrix

Before migration, after root cutover and after final removal, capture relevant resolved runtime/compile/test/processor/build classpaths for:
- app demo/prod production variants, including prod release guard scope;
- app local/shared/device test compositions;
- Catalog and its release dependency guard;
- common local graph test and sync device graph test;
- representative feature/shared modules;
- included build and any remaining KSP/KAPT consumers.

Record exact commands, configurations, versions, transitive paths, exit status, logs and cache/freshness. Query com.google.dagger, Hilt groups and dev.zacsweers.metro:interop-dagger explicitly.

## Final deletion gate

Remove Dagger runtime/compiler aliases and version, convention/registration/plugin consumers and processor options after their last consumer. Remove includeDagger and the extra runtime. Verify resolved absence, not only absent catalog text.

Do not remove KSP globally: Room remains an independent consumer. Do not remove javax.inject blindly from Gradle plugin implementations; classify required non-app use. If a transitive library forces Dagger, stop for a user decision rather than weaken complete-removal acceptance.

Guard/lock updates must reflect reviewed resolved changes. Historical migration documentation may retain Dagger text.
