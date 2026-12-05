---
name: dagger-to-metro-migration
description: Plan and execute a staged migration from Dagger dependency injection to native Metro in Kotlin JVM or Android projects. Use for dependency graph discovery, temporary Metro Dagger interop, native binding and factory conversion, Dagger removal audits, and migration reports. Not for ordinary Dagger fixes or removing Hilt while retaining Dagger.
---

# Dagger to Metro migration

Migrate the existing dependency injection design while preserving behavior, ownership and deferred construction. Discover the target repository before choosing syntax, versions or phase boundaries.

## Establish intent and scope

- For discussion or planning requests, research and propose a plan; do not change implementation.
- For implementation requests, act within the user's authorization and existing checkpoints. Do not turn a request for one phase into authorization for subsequent phases.
- Define what removal means: project-owned Dagger DI, its compiler/build integration and temporary Metro interop, or also third-party artifacts. Trace SDK transitives separately. Ask about a material conflict rather than replacing unrelated SDKs or excluding required dependencies.
- Preserve existing architecture and unrelated processors/tooling. Do not combine DI migration with navigation, storage, SDK or toolchain redesign unless required and authorized.
- Use the repository's supported file, search, build and device tools. Follow its conventions and protect unsaved changes.

## Discover and create a living plan

Read [discovery and phasing](references/discovery-and-phasing.md). Record actual source sets, roots, owners, bindings, generated references, processors and resolved dependencies. Select a compatible Metro release using its tagged documentation; verify APIs and toolchain constraints before implementation.

Use the [plan template](assets/plan-template.md), adapting destinations, phase count and gates to the repository. Assign modules and integration sites to phases after discovery; revise assignments when evidence changes. Do not copy a fixed module order from another migration.

Capture baseline failures and accepted exclusions before changing DI. Define build, runtime, ownership and test evidence. Keep all affected applications runnable after every phase; repair a broken intermediate state before completing that phase.

## Implement coherent stages

Read [native migration](references/native-migration.md) for graph, binding, lifecycle and build hazards.

1. Integrate the selected Metro compiler plugin and verify a representative existing path through Dagger interop where staged compatibility is needed.
2. Cut over graph roots and factories coherently with their upstream binding metadata and test compositions. Maintain one authoritative graph for each intended owner.
3. Convert bindings, scopes, qualifiers, deferred dependencies, multibindings, assisted factories and framework integration to native Metro in dependency order.
4. Remove interop, project-owned Dagger processing and obsolete build declarations once their last consumers are gone.
5. Reconcile source searches with resolved production, test, processor and included-build classpaths; classify remaining artifacts and unresolved audit branches.

A stage may combine these steps when smaller slices cannot remain runnable. Temporary compatibility is a means to preserve behavior, not the final design.

Before or alongside each workaround, add an entry using the [temporary solution register](assets/temporary-solution-register-template.md). Include exact sites, rationale, lifetime effects, owner, removal condition and closure evidence. Never silently promote temporary compatibility to permanent architecture.

## Verify and report every phase

Use the [phase report](assets/phase-report-template.md). Update the plan, assignments, inventory, dependency audit and register after every phase and after discoveries that invalidate them.

- Use discovered task names and affected variants. Run focused graph and behavior checks plus the agreed build/runtime gates.
- Verify graph identity and isolation, deferred creation, lifecycle ownership, assisted inputs and any persisted routing contracts affected by the change.
- Build, install, launch and exercise affected applications and changed DI paths. Compilation alone is not runnability evidence.
- A documentation-only stage may carry recent applicable runtime evidence only with unchanged application/build inputs and an explicit provenance statement.
- Distinguish freshly executed, cached, up-to-date, failed, blocked, skipped, excluded and pending evidence. Record actual failures and corrections.
- Manual acceptance requires an explicit result for the current scope. Do not inherit it from a previous phase or convert silence into a pass.
- Do not clear installed data, overwrite screenshot baselines or relax tests merely to hide a migration regression.

Complete the [final report](assets/final-report-template.md) only after reconciling the agreed gates. State retained boundaries, unresolved failures and limitations. A source search with no matches does not establish dependency removal, and passing smoke tests do not establish checks outside their scope.

## Reference policy

Use official Metro documentation and source for the selected release. The links in the native reference are navigation aids; latest documentation may describe APIs unavailable in the chosen version. Resolve uncertainty through a focused compile/test experiment in the target project, record it, and remove experimental scaffolding when no longer needed.
