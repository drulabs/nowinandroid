package com.google.samples.apps.nowinandroid.feature.settings.impl

import com.google.samples.apps.nowinandroid.core.navigation.NiaViewModelCreator
import dagger.Module
import dagger.Provides
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap
import javax.inject.Provider

@Module
object SettingsViewModelModule {
    @Provides
    @IntoMap
    @ClassKey(SettingsViewModel::class)
    fun creator(provider: Provider<SettingsViewModel>): NiaViewModelCreator =
        NiaViewModelCreator { provider.get() }
}
