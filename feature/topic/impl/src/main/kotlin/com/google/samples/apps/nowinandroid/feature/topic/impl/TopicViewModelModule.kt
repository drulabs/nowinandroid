package com.google.samples.apps.nowinandroid.feature.topic.impl

import com.google.samples.apps.nowinandroid.core.navigation.NiaViewModelArguments
import com.google.samples.apps.nowinandroid.core.navigation.NiaViewModelCreator
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap
import dev.zacsweers.metro.Provides

@BindingContainer
object TopicViewModelModule {
    @Provides
    @IntoMap
    @ClassKey(TopicViewModel::class)
    fun creator(factory: TopicViewModel.Factory): NiaViewModelCreator =
        NiaViewModelCreator { extras -> factory.create(extras[NiaViewModelArguments] as String) }
}
