package com.google.samples.apps.nowinandroid.feature.foryou.impl

import androidx.lifecycle.createSavedStateHandle
import com.google.samples.apps.nowinandroid.core.navigation.NiaViewModelArguments
import com.google.samples.apps.nowinandroid.core.navigation.NiaViewModelCreator
import com.google.samples.apps.nowinandroid.feature.foryou.api.navigation.ForYouNavKey
import dagger.Module
import dagger.Provides
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
object ForYouViewModelModule {
    @Provides
    @IntoMap
    @ClassKey(ForYouViewModel::class)
    fun creator(factory: ForYouViewModel.Factory): NiaViewModelCreator =
        NiaViewModelCreator { extras -> factory.create(extras.createSavedStateHandle(), extras[NiaViewModelArguments] as ForYouNavKey) }
}
