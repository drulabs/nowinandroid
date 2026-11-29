package com.google.samples.apps.nowinandroid.di

import com.google.samples.apps.nowinandroid.core.navigation.NiaViewModelFactoryOwner
import com.google.samples.apps.nowinandroid.sync.di.SyncGraph
import com.google.samples.apps.nowinandroid.sync.di.SyncGraphOwner

interface ApplicationGraph : NiaViewModelFactoryOwner, SyncGraph {
    fun activityComponentFactory(): ActivityComponent.Factory
}

interface ApplicationGraphOwner : SyncGraphOwner {
    val appGraph: ApplicationGraph
    override val syncGraph: SyncGraph get() = appGraph
}
