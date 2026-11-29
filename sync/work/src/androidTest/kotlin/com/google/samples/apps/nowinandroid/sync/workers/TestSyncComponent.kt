package com.google.samples.apps.nowinandroid.sync.workers

import android.content.Context
import com.google.samples.apps.nowinandroid.core.analytics.AnalyticsBindingsModule
import com.google.samples.apps.nowinandroid.core.common.di.NiaApplicationContext
import com.google.samples.apps.nowinandroid.core.common.network.di.CoroutineScopesModule
import com.google.samples.apps.nowinandroid.core.data.test.TestDataBindingsModule
import com.google.samples.apps.nowinandroid.core.datastore.test.TestDataStoreBindingsModule
import com.google.samples.apps.nowinandroid.core.network.di.NetworkBindingsModule
import com.google.samples.apps.nowinandroid.core.sync.test.TestSyncBindingsModule
import com.google.samples.apps.nowinandroid.core.testing.di.TestDispatcherBindingsModule
import com.google.samples.apps.nowinandroid.sync.di.SyncGraph
import com.google.samples.apps.nowinandroid.sync.di.SyncWorkerModule
import dagger.BindsInstance
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(
    modules = [
        AnalyticsBindingsModule::class,
        NetworkBindingsModule::class,
        CoroutineScopesModule::class,
        TestDataBindingsModule::class,
        TestDataStoreBindingsModule::class,
        TestDispatcherBindingsModule::class,
        TestSyncBindingsModule::class,
        SyncWorkerModule::class,
    ],
)
interface TestSyncComponent : SyncGraph {
    @Component.Factory
    interface Factory {
        fun create(@BindsInstance @NiaApplicationContext context: Context): TestSyncComponent
    }
}
