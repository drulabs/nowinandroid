# Metro guide and official sources

Consulted 2026-12-01. The /latest/ documentation is mutable; Phase 1 must pin the chosen release and verify its corresponding documentation/source before edits.

| Official source | Use |
|---|---|
| https://zacsweers.github.io/metro/latest/ | Overview and plugin identity |
| https://zacsweers.github.io/metro/latest/compatibility/ | Kotlin/compiler/IDE compatibility |
| https://zacsweers.github.io/metro/latest/adoption/ | Incremental adoption and full removal |
| https://zacsweers.github.io/metro/latest/interop/ | Dagger annotations, generated factories, runtime bridge and Class/KClass opt-in |
| https://zacsweers.github.io/metro/latest/dependency-graphs/ | Graph factories, inputs, extensions and binding containers |
| https://zacsweers.github.io/metro/latest/injection-types/ | Constructor/member/assisted injection |
| https://github.com/ZacSweers/metro/releases | Published release selection and changes |

## Planning implications

Metro is a Kotlin compiler plugin. Match the chosen release to this project's compiler before changing builds. No Metro version is selected by this plan.

Dagger interop is enabled with includeDagger(); this also adds an interop runtime dependency. Final removal must audit both configuration and resolved artifacts.

Use official adoption guidance for staged compiler ownership. Native graph bootstrap and instance inputs require explicit conversion. Provider/map/assisted semantics require particular attention; these are not safe global import replacements.

## Phase 1 source record

Record chosen release/tag, retrieval date, compatible Kotlin/AGP evidence, exact supported APIs, release-specific caveats, source links and affected inventory IDs. If current tooling is unsupported, present the concrete prerequisite and ask before a toolchain change.

No claims about actual project compatibility, runtime correctness or successful compilation follow from reading the documentation.
