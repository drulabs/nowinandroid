package com.google.samples.apps.nowinandroid.feature.topic.impl

import com.google.samples.apps.nowinandroid.core.navigation.NiaViewModelArguments
import com.google.samples.apps.nowinandroid.core.navigation.NiaViewModelCreator
import dagger.Module
import dagger.Provides
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
object TopicViewModelModule {
    @Provides
    @IntoMap
    @ClassKey(TopicViewModel::class)
    fun creator(factory: TopicViewModel.Factory): NiaViewModelCreator =
        NiaViewModelCreator { extras -> factory.create(extras[NiaViewModelArguments] as String) }
}
