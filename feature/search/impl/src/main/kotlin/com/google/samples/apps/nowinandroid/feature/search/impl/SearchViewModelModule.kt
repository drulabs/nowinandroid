package com.google.samples.apps.nowinandroid.feature.search.impl

import androidx.lifecycle.createSavedStateHandle
import com.google.samples.apps.nowinandroid.core.navigation.NiaViewModelCreator
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap
import dev.zacsweers.metro.Provides

@BindingContainer
object SearchViewModelModule {
    @Provides
    @IntoMap
    @ClassKey(SearchViewModel::class)
    fun creator(factory: SearchViewModel.Factory): NiaViewModelCreator =
        NiaViewModelCreator { extras -> factory.create(extras.createSavedStateHandle()) }
}
