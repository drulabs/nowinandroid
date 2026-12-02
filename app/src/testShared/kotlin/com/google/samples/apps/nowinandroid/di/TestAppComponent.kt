package com.google.samples.apps.nowinandroid.di

import android.content.Context
import com.google.samples.apps.nowinandroid.core.common.di.NiaApplicationContext
import com.google.samples.apps.nowinandroid.core.common.network.di.ApplicationScope
import com.google.samples.apps.nowinandroid.core.data.repository.NewsRepository
import com.google.samples.apps.nowinandroid.core.data.repository.TopicsRepository
import com.google.samples.apps.nowinandroid.core.data.repository.UserNewsResourceRepository
import com.google.samples.apps.nowinandroid.core.data.test.TestDataBindingsModule
import com.google.samples.apps.nowinandroid.core.data.test.repository.FakeUserDataRepository
import com.google.samples.apps.nowinandroid.core.data.util.NetworkMonitor
import com.google.samples.apps.nowinandroid.core.data.util.TimeZoneMonitor
import com.google.samples.apps.nowinandroid.core.datastore.test.TestDataStoreBindingsModule
import com.google.samples.apps.nowinandroid.core.sync.test.TestSyncBindingsModule
import com.google.samples.apps.nowinandroid.core.testing.di.TestDispatcherBindingsModule
import com.google.samples.apps.nowinandroid.sync.di.SyncWorkerModule
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Provides
import kotlinx.coroutines.CoroutineScope
import javax.inject.Singleton

@Singleton
@DependencyGraph(
    Singleton::class,
    bindingContainers = [
        AppInfrastructureModule::class,
        TestDataBindingsModule::class,
        TestDataStoreBindingsModule::class,
        TestDispatcherBindingsModule::class,
        TestSyncBindingsModule::class,
        SyncWorkerModule::class,
    ],
)
interface TestAppComponent : ApplicationGraph {
    fun networkMonitor(): NetworkMonitor
    fun timeZoneMonitor(): TimeZoneMonitor
    fun topicsRepository(): TopicsRepository
    fun newsRepository(): NewsRepository
    fun userDataRepository(): FakeUserDataRepository
    fun userNewsResourceRepository(): UserNewsResourceRepository

    @ApplicationScope fun applicationScope(): CoroutineScope

    @DependencyGraph.Factory
    interface Factory {
        fun create(@Provides @NiaApplicationContext context: Context): TestAppComponent
    }
}
