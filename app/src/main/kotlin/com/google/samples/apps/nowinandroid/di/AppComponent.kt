package com.google.samples.apps.nowinandroid.di

import android.content.Context
import com.google.samples.apps.nowinandroid.NiaApplication
import com.google.samples.apps.nowinandroid.core.common.di.NiaApplicationContext
import com.google.samples.apps.nowinandroid.core.common.network.di.DispatchersModule
import com.google.samples.apps.nowinandroid.core.data.di.DataModule
import com.google.samples.apps.nowinandroid.core.datastore.di.DataStoreModule
import com.google.samples.apps.nowinandroid.sync.di.SyncModule
import com.google.samples.apps.nowinandroid.sync.di.SyncWorkerModule
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Provides
import javax.inject.Singleton

@Singleton
@DependencyGraph(
    Singleton::class,
    bindingContainers = [
        AppInfrastructureModule::class,
        DispatchersModule::class,
        DataModule::class,
        DataStoreModule::class,
        SyncModule::class,
        SyncWorkerModule::class,
    ],
)
interface AppComponent : ApplicationGraph {
    fun inject(application: NiaApplication)

    @DependencyGraph.Factory
    interface Factory {
        fun create(@Provides @NiaApplicationContext context: Context): AppComponent
    }
}
