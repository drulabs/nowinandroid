# Metro alternatives to current Dagger constructs

Proposed mapping; confirm exact syntax and availability against the selected release during Phase 1. This is the counterpart to the earlier pure-dagger-alternatives record.

| Current responsibility | Native Metro route | Temporary route / removal |
|---|---|---|
| Component and Factory | DependencyGraph and DependencyGraph.Factory; createGraph/createGraphFactory | Dagger root only until root cutover |
| BindsInstance Context/Activity inputs | Factory @Provides instance inputs with qualifiers | Interop annotations only while needed |
| Activity Subcomponent | GraphExtension/its supported factory pattern with parent ownership | Public graph dependency bridge if validated; never independent app singletons |
| Module/includes/facades | BindingContainer composition or explicit graph bindings supported by pinned release | Dagger module interop with composition translated explicitly |
| Binds/Provides | Native Metro binding/provider declarations | includeDagger annotation recognition |
| javax Inject constructor/member sites | Native Metro Inject at supported declaration targets | Interop annotation/generated factory consumption |
| Singleton/custom Scope/Qualifier | Native Metro scope/qualifier annotations preserving ownership | javax annotations via interop |
| IntoMap/ClassKey | Native Metro map contribution/key declarations; coherent KClass representation where required | Class/KClass compatibility only if necessary and logged |
| javax Provider / dagger Lazy | Native provider function or Metro Provider / Kotlin Lazy as appropriate | Runtime interop while consumers remain |
| AssistedInject/AssistedFactory/Assisted | Native Metro assisted declarations with matching parameter names | Existing explicit identifiers through interop |
| App/service members | Explicit graph injection/access preserving earliest initialization | No new global registry |
| Worker factory | Existing WorkerFactory contract with Metro-created assisted dependency | Preserve class/input/scheduling identities |
| ViewModel factory | Keep NiaViewModelFactory/AndroidX ownership and creator contracts; native dependency creation | Deferred creator wrappers until map converted coherently |
| Test component replacements | Explicit Metro test graphs/fake selection | Temporary imported containers; no shared production singleton graph |
| Dagger KSP convention | Metro compiler-plugin convention | Keep Dagger processing only for exact remaining consumers |

Do not treat graph-level interop and annotation/runtime interop as interchangeable. The former consumes accessors from an existing graph; the latter lets Metro interpret foreign bindings/types. Document which mechanism each site uses.

Avoid adding MetroX ViewModel/navigation integrations merely because available. The current factory already handles ownership; any replacement needs a demonstrated need and user discussion.
