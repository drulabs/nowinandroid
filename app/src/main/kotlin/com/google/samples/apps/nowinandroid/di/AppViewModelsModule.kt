package com.google.samples.apps.nowinandroid.di

import com.google.samples.apps.nowinandroid.MainActivityViewModel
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
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap
import javax.inject.Provider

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
object AppViewModelsModule {
    @Provides
    fun factory(
        creators: Map<Class<*>, @JvmSuppressWildcards NiaViewModelCreator>,
    ): NiaViewModelFactory = NiaViewModelFactory(creators)

    @Provides
    @IntoMap
    @ClassKey(MainActivityViewModel::class)
    fun mainActivityCreator(provider: Provider<MainActivityViewModel>): NiaViewModelCreator =
        NiaViewModelCreator { provider.get() }
}
