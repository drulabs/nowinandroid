package com.google.samples.apps.nowinandroid.feature.search.impl

import androidx.lifecycle.createSavedStateHandle
import com.google.samples.apps.nowinandroid.core.navigation.NiaViewModelCreator
import dagger.Module
import dagger.Provides
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
object SearchViewModelModule {
    @Provides
    @IntoMap
    @ClassKey(SearchViewModel::class)
    fun creator(factory: SearchViewModel.Factory): NiaViewModelCreator =
        NiaViewModelCreator { extras -> factory.create(extras.createSavedStateHandle()) }
}
