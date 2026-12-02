# Native Metro replacements and staged route

Phase 1 route for Metro 1.6.0. See [official evidence](metro-guide.md) and [site IDs](dagger-usage-inventory.md). Implementation syntax is verified by compilation in the owning phase.

| Existing project construct                        | Native result                                                                    | Intermediate compatibility / cleanup                                |
|---------------------------------------------------|----------------------------------------------------------------------------------|---------------------------------------------------------------------|
| Five Component roots                              | DependencyGraph, factory and createGraph/createGraphFactory calls                | Keep old roots until Phase 3 coherent bootstrap cutover             |
| ActivityComponent/Subcomponent                    | GraphExtension with factory exposed by parent; Activity supplied by factory      | Never recreate app singleton dependencies in child                  |
| BindsInstance context/Activity                    | Qualified factory Provides input                                                 | Keep qualifiers via interop until Phase 4                           |
| Module/includes public facades                    | BindingContainer/includes; graph bindingContainers                               | Import legacy module bindings through interop temporarily           |
| Binds(impl) function                              | Native receiver-based Binds declaration                                          | Foreign Binds supported only while interop active                   |
| Provides                                          | Native provider; preserve return types, visibility and flavor source set         | Do not change provider behavior                                     |
| javax Inject                                      | Metro Inject; correct constructor/class/member target                            | Native member injection after root cutover                          |
| javax Singleton/ActivityScope                     | Native lifetime annotation matching graph; preserve one graph instance per owner | Translate lifetime annotations coherently across graph and bindings |
| NiaApplicationContext/Dispatcher/ApplicationScope | Native Qualifier meta-annotation                                                 | ApplicationScope remains a qualifier of CoroutineScope              |
| dagger.Lazy at four type sites                    | Kotlin Lazy with equivalent deferred initialization                              | Check ImageLoader, OkHttp/Retrofit and JankStats timing             |
| javax Provider in three ordinary VM creators      | Native provider function or Metro Provider                                       | Request creator map without constructing VMs                        |
| Seven IntoMap/ClassKey entries                    | Native contributions and coherent KClass keys                                    | Optional Class/KClass flag T05 until Phase 5                        |
| Five assisted factories                           | Native annotations; keep handwritten factories and matching names                | No custom string identifiers present                                |
| App/service/framework graph access                | Same typed owner interfaces and earliest-use injection order                     | No new global registry                                              |
| NiaViewModelFactory                               | Same owners, keys, arguments, CreationExtras and saved-state contract            | Change map representation coherently in Phase 5                     |
| SyncWorker and DelegatingWorker                   | Same WorkerFactory/owner contract and persisted class/input identities           | No rescheduling or storage reset                                    |
| Test compositions                                 | Explicit native test graph/container selection                                   | Never combine production and fake binding sets                      |
| Dagger runtime/compiler/convention                | Metro compiler plugin/native runtime                                             | Remove project use; preserve Firebase-required transitives          |

## Concrete Phase 2 pilot: common dispatcher path

Use the existing core:common dispatcher boundary. Extract the current Dagger-annotated IO/Default providers into an internal legacy binding module. A small Metro graph consumes those declarations with includeDagger. Keep the public DispatchersModule as a temporary Dagger-facing adapter forwarding qualified accessors from that Metro graph. The app's existing Dagger roots continue to consume DispatchersModule.

This exercises real dispatcher use by app repositories/background work. The pilot graph contains only existing Dispatchers.IO/Default values, not repositories, storage or an application CoroutineScope; no second app singleton owner is introduced. The adapter must forward graph outputs rather than re-provide independent dispatcher values.

Required files: new Metro convention + registration/catalog/root alias; core/common build plugin; DispatchersModule and new internal graph/legacy-binding file; focused CommonGraphTest additions verifying expected dispatchers and existing scope identity. Preserve the current tests' intent.

T06 records the adapter and exact removal owner. Phase 3 may inline the dispatcher graph into Metro roots; Phase 4 removes the adapter/legacy module and includes native dispatcher bindings directly. Do not accidentally make the graph include its own forwarding adapter (cycle).

## Root cutover and native conversion

Phase 3 converts all six roots, generated bootstrap consumers, app/test application owners and the Activity factory contract together. Translate legacy composition explicitly and keep javax lifetime annotations supported until native conversion. Dagger-generated upstream factories may remain temporarily where consumed; compiler ownership is per compilation.

Phase 4 converts shared/fake bindings with explicit facade composition. Phase 5 converts feature/worker factories, map representation and app member Lazy types. Keep the app's lifecycle factory rather than switching to another navigation/VM integration.

Phase 6 removes all project-owned foreign DI use and Metro interop; audits explain any Dagger runtime retained solely through Firebase or another required SDK. No SDK replacement/exclusion is part of this migration.
