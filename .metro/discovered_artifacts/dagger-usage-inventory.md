# Dagger usage inventory — initial discovery

Status: categorized search evidence only; exhaustive per-file inspection and stable site IDs are Phase 1 deliverables.

| Category | Observed locations / scope | Main migration phase |
|---|---|---|
| App root | app/.../di/AppComponent.kt; NiaApplication bootstrap consumers to inspect | 3 |
| Activity child | app/.../di/ActivityComponent.kt, JankStatsModule and MainActivity | 3, 5 |
| Test roots | app/src/testShared/.../TestAppComponent.kt; core/common/.../CommonGraphTest.kt; sync/work/src/androidTest/.../TestSyncComponent.kt | 3 |
| Creator map | AppViewModelsModule and six feature ViewModel modules | 5 |
| Assisted factories | ForYou, Interests, Search, Topic ViewModels; SyncWorker | 5 |
| Shared modules | common, analytics, data, database, datastore, network, notifications, domain | 4 |
| Fake modules | data-test, datastore-test, testing, sync-test | 4 |
| Build ownership | DaggerConventionPlugin, convention registration, feature conventions, module compiler configurations | 2–6 |
| Non-app injection | Gradle convention implementation javax.inject usage | Classify; retain if required |

Expand each row into exact files/sites including source set, annotation/type/call, enclosing declaration, binding visibility, scope owner, graph consumer, provider/assisted semantics, replacement, phase, temporary register ID and verification.

Search imports and fully qualified uses, annotation aliases, Dagger-generated names, KSP/KAPT processor inputs, custom scope/qualifier meta-annotations and guard/lock files. Read full relevant files and tests. Include constructor/member injection even when the file does not contain the word Dagger.

Separate files, matching lines, declarations and executed test counts. Do not report initial search counts as a complete inventory. Exclude generated/cache/binary output from editable source totals and disclose inaccessible or truncated scopes.
