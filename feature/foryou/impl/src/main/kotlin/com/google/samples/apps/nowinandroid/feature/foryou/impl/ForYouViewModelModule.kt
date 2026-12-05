package com.google.samples.apps.nowinandroid.feature.foryou.impl

import androidx.lifecycle.createSavedStateHandle
import com.google.samples.apps.nowinandroid.core.navigation.NiaViewModelArguments
import com.google.samples.apps.nowinandroid.core.navigation.NiaViewModelCreator
import com.google.samples.apps.nowinandroid.feature.foryou.api.navigation.ForYouNavKey
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap
import dev.zacsweers.metro.Provides

@BindingContainer
object ForYouViewModelModule {
    @Provides
    @IntoMap
    @ClassKey(ForYouViewModel::class)
    fun creator(factory: ForYouViewModel.Factory): NiaViewModelCreator =
        NiaViewModelCreator { extras -> factory.create(extras.createSavedStateHandle(), extras[NiaViewModelArguments] as ForYouNavKey) }
}
