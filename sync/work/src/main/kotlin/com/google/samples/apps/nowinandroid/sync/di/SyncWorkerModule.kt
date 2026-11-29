package com.google.samples.apps.nowinandroid.sync.di

import androidx.work.WorkerFactory
import com.google.samples.apps.nowinandroid.sync.workers.NiaWorkerFactory
import dagger.Binds
import dagger.Module

@Module
interface SyncWorkerModule {
    @Binds
    fun workerFactory(factory: NiaWorkerFactory): WorkerFactory
}
