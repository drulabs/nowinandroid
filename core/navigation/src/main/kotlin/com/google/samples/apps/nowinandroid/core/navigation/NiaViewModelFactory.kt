package com.google.samples.apps.nowinandroid.core.navigation

import android.content.Context
import android.content.ContextWrapper
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.HasDefaultViewModelProviderFactory
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.MutableCreationExtras
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlin.reflect.KClass

fun interface NiaViewModelCreator {
    fun create(extras: CreationExtras): ViewModel
}

/** Runtime arguments are used only when the owning store creates a new ViewModel. */
object NiaViewModelArguments : CreationExtras.Key<Any>

class NiaViewModelFactory(
    private val creators: Map<KClass<*>, NiaViewModelCreator>,
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
        val creator = requireNotNull(creators[modelClass.kotlin]) {
            "No ViewModel creator registered for ${modelClass.name}"
        }
        return modelClass.cast(creator.create(extras))!!
    }
}

interface NiaViewModelFactoryOwner {
    val niaViewModelFactory: NiaViewModelFactory
}

/** Allows a test or other host to provide an explicit graph without depending on the app. */
val LocalNiaViewModelFactory = staticCompositionLocalOf<NiaViewModelFactory?> { null }

fun Context.requireNiaViewModelFactory(): NiaViewModelFactory {
    var current: Context = this
    while (true) {
        if (current is NiaViewModelFactoryOwner) return current.niaViewModelFactory
        if (current !is ContextWrapper) break
        val base = current.baseContext
        if (base === current) break
        current = base
    }
    return (applicationContext as? NiaViewModelFactoryOwner)?.niaViewModelFactory
        ?: error("The host must provide a NiaViewModelFactory")
}

@Composable
inline fun <reified VM : ViewModel> niaViewModel(
    key: String? = null,
    arguments: Any? = null,
): VM {
    val owner = checkNotNull(LocalViewModelStoreOwner.current) {
        "No ViewModelStoreOwner was provided"
    }
    val factory = LocalNiaViewModelFactory.current
        ?: LocalContext.current.requireNiaViewModelFactory()
    val defaultExtras = (owner as? HasDefaultViewModelProviderFactory)
        ?.defaultViewModelCreationExtras ?: CreationExtras.Empty
    val extras = MutableCreationExtras(defaultExtras)
    if (arguments != null) extras[NiaViewModelArguments] = arguments
    return viewModel(
        viewModelStoreOwner = owner,
        key = key,
        factory = factory,
        extras = extras,
    )
}
