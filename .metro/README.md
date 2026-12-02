# Dagger to Metro migration records

Status: Phase 4 complete: implementation, automated checks, selected device tests, both-app runnable smoke and all six user manual journeys passed. [Phase 4 report](reports/Phase4_migration.report.md). Phases 1–3 complete; Phase 5 has not started. Live messaging, backend retry, full process-death and performance checks remain excluded.

The target is native Metro for all project-owned dependency injection, removing project Dagger use and compiler/build integration. Firebase Performance 21.0.3 and required SDK dependencies, including transitive Dagger runtime, remain unchanged. Metro Dagger interop is a temporary migration mechanism. The reusable AI skill will be created only after the migration and final verification are complete.

- [Plan](PLAN.md): authorization boundaries, phases, acceptance and reporting.
- [Discovery index](discovered_artifacts/README.md): completed technical discovery and acceptance status.
- [Findings](discovered_artifacts/findings.md): baseline, risks and decisions.
- [Dagger usage inventory](discovered_artifacts/dagger-usage-inventory.md).
- [Metro alternatives](discovered_artifacts/metro-alternatives.md).
- [Metro guide](discovered_artifacts/metro-guide.md): official sources and compatibility.
- [Dependency audit](discovered_artifacts/dependency-audit.md).
- [Module phase assignments](discovered_artifacts/module-phase-assignments.md).
- [Temporary solution register](discovered_artifacts/temporary-solution-register.md).
- [Verification strategy](discovered_artifacts/verification-strategy.md).
- [Report instructions](reports/README.md), [phase template](reports/phase-report-template.md) and [final template](reports/final-report-template.md).

Earlier Hilt migration records remain in ../.daggering/dagger-only/. Their test outcomes are historical evidence, not Metro verification.
