package com.google.samples.apps.nowinandroid.core.data.di

import com.google.samples.apps.nowinandroid.core.analytics.AnalyticsBindingsModule
import com.google.samples.apps.nowinandroid.core.database.di.DatabaseBindingsModule
import com.google.samples.apps.nowinandroid.core.network.di.NetworkBindingsModule
import com.google.samples.apps.nowinandroid.core.notifications.NotificationsBindingsModule
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

/** Installs converted modules in the existing graph without creating a second singleton graph. */
@Module(
    includes = [
        AnalyticsBindingsModule::class,
        DatabaseBindingsModule::class,
        NetworkBindingsModule::class,
        NotificationsBindingsModule::class,
        UserNewsResourceBindingsModule::class,
    ],
)
@InstallIn(SingletonComponent::class)
internal interface SharedBindingsHiltModule
