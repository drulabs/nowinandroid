# Discovery index

Initial planning inspection only, 2026-12-01. Phase 1 is not complete.

Observed sources: root settings, version catalog, Dagger convention, AppComponent, ActivityComponent, TestAppComponent, NiaViewModelFactory and NiaWorkerFactory. IDE searches identified additional annotation sites, graph roots and Gradle consumers; most still need full-file inspection. Official Metro documentation was consulted; see metro-guide.md.

| Record | Purpose |
|---|---|
| [findings.md](findings.md) | Evidence, risks, unresolved decisions |
| [dagger-usage-inventory.md](dagger-usage-inventory.md) | Initial categories and exhaustive inventory procedure |
| [metro-alternatives.md](metro-alternatives.md) | Proposed native replacements and intermediate compatibility |
| [metro-guide.md](metro-guide.md) | Official documentation and release verification |
| [dependency-audit.md](dependency-audit.md) | Runtime/compiler/build and resolved dependency work |
| [module-phase-assignments.md](module-phase-assignments.md) | Initial complete settings-based module assignment |
| [temporary-solution-register.md](temporary-solution-register.md) | Interop/adapters and required retirement |
| [verification-strategy.md](verification-strategy.md) | Baseline, acceptance and limitations |

No source counts, coverage percentage, exhaustive no-Dagger claim or successful Metro build is established here.
