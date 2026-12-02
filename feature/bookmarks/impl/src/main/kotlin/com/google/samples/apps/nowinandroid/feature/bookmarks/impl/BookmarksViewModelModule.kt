package com.google.samples.apps.nowinandroid.feature.bookmarks.impl

import com.google.samples.apps.nowinandroid.core.navigation.NiaViewModelCreator
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap
import dev.zacsweers.metro.Provides

@BindingContainer
object BookmarksViewModelModule {
    @Provides
    @IntoMap
    @ClassKey(BookmarksViewModel::class)
    fun creator(provider: () -> BookmarksViewModel): NiaViewModelCreator =
        NiaViewModelCreator { provider() }
}
