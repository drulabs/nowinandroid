package com.google.samples.apps.nowinandroid.feature.settings.impl

import com.google.samples.apps.nowinandroid.core.navigation.NiaViewModelCreator
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ClassKey
import dev.zacsweers.metro.IntoMap
import dev.zacsweers.metro.Provides

@BindingContainer
object SettingsViewModelModule {
    @Provides
    @IntoMap
    @ClassKey(SettingsViewModel::class)
    fun creator(provider: () -> SettingsViewModel): NiaViewModelCreator =
        NiaViewModelCreator { provider() }
}
