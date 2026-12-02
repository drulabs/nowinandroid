# Dagger to Metro migration records

## Phase 5 — complete within the agreed scope

Authorized from clean committed HEAD bc878f55d61fdedccd2f0b9bf496d972ea3b5660. Native feature/framework/worker conversion and coordinated KClass creator-map changes are implemented. App demo/prod and Catalog builds, selected tests, both guards and formatting passed; real-device recreation/delegated sync and both-app runnable smoke passed. Three historical ForYou screenshot failures remain failures. The user explicitly reported all six Phase 5 manual journeys PASS: 0 failed, 0 pending, 0 skipped. Phase 5 is complete within the agreed scope; excluded checks and historical screenshot failures remain unverified/failed respectively. Phase 6 deletion/audit and reusable skill creation are not started. See [Phase 5 report](reports/Phase5_migration.report.md). Earlier phase descriptions below are historical.


Status: Phase 4 complete: implementation, automated checks, selected device tests, both-app runnable smoke and all six user manual journeys passed. [Phase 4 report](reports/Phase4_migration.report.md). Phases 1–3 complete; Phase 5 implementation/runnable checks and explicit 6/6 user manual acceptance are complete within the agreed scope. Live messaging, backend retry, full process-death and performance checks remain excluded.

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
