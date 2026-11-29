package com.google.samples.apps.nowinandroid.feature.interests.impl

import androidx.lifecycle.createSavedStateHandle
import com.google.samples.apps.nowinandroid.core.navigation.NiaViewModelArguments
import com.google.samples.apps.nowinandroid.core.navigation.NiaViewModelCreator
import com.google.samples.apps.nowinandroid.feature.interests.api.navigation.InterestsNavKey
import dagger.Module
import dagger.Provides
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
object InterestsViewModelModule {
    @Provides
    @IntoMap
    @ClassKey(InterestsViewModel::class)
    fun creator(factory: InterestsViewModel.Factory): NiaViewModelCreator =
        NiaViewModelCreator { extras -> factory.create(extras.createSavedStateHandle(), extras[NiaViewModelArguments] as InterestsNavKey) }
}
