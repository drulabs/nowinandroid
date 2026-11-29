package com.google.samples.apps.nowinandroid.feature.bookmarks.impl

import com.google.samples.apps.nowinandroid.core.navigation.NiaViewModelCreator
import dagger.Module
import dagger.Provides
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap
import javax.inject.Provider

@Module
object BookmarksViewModelModule {
    @Provides
    @IntoMap
    @ClassKey(BookmarksViewModel::class)
    fun creator(provider: Provider<BookmarksViewModel>): NiaViewModelCreator =
        NiaViewModelCreator { provider.get() }
}
