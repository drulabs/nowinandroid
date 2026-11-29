package com.google.samples.apps.nowinandroid.di

import com.google.samples.apps.nowinandroid.core.analytics.AnalyticsBindingsModule
import com.google.samples.apps.nowinandroid.core.common.network.di.CoroutineScopesModule
import com.google.samples.apps.nowinandroid.core.data.di.UserNewsResourceBindingsModule
import com.google.samples.apps.nowinandroid.core.database.di.DatabaseBindingsModule
import com.google.samples.apps.nowinandroid.core.network.di.NetworkBindingsModule
import com.google.samples.apps.nowinandroid.core.notifications.NotificationsBindingsModule
import dagger.Module

@Module(
    includes = [
        AnalyticsBindingsModule::class,
        CoroutineScopesModule::class,
        UserNewsResourceBindingsModule::class,
        DatabaseBindingsModule::class,
        NetworkBindingsModule::class,
        NotificationsBindingsModule::class,
        AppViewModelsModule::class,
    ],
    subcomponents = [ActivityComponent::class],
)
interface AppInfrastructureModule
