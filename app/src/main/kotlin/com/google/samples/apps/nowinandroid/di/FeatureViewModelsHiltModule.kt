package com.google.samples.apps.nowinandroid.di

import com.google.samples.apps.nowinandroid.core.navigation.NiaViewModelCreator
import com.google.samples.apps.nowinandroid.core.navigation.NiaViewModelFactory
import com.google.samples.apps.nowinandroid.feature.bookmarks.impl.BookmarksViewModelModule
import com.google.samples.apps.nowinandroid.feature.foryou.impl.ForYouViewModelModule
import com.google.samples.apps.nowinandroid.feature.interests.impl.InterestsViewModelModule
import com.google.samples.apps.nowinandroid.feature.search.impl.SearchViewModelModule
import com.google.samples.apps.nowinandroid.feature.settings.impl.SettingsViewModelModule
import com.google.samples.apps.nowinandroid.feature.topic.impl.TopicViewModelModule
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

/** Temporary root adapter; feature modules themselves use only plain Dagger. */
@Module(
    includes = [
        BookmarksViewModelModule::class,
        ForYouViewModelModule::class,
        InterestsViewModelModule::class,
        SearchViewModelModule::class,
        SettingsViewModelModule::class,
        TopicViewModelModule::class,
    ],
)
@InstallIn(SingletonComponent::class)
object FeatureViewModelsHiltModule {
    @Provides
    fun factory(
        creators: Map<Class<*>, @JvmSuppressWildcards NiaViewModelCreator>,
    ): NiaViewModelFactory = NiaViewModelFactory(creators)
}
