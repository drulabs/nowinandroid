package com.google.samples.apps.nowinandroid.sync.di

import androidx.work.WorkerFactory
import com.google.samples.apps.nowinandroid.sync.workers.NiaWorkerFactory
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Binds

@BindingContainer
interface SyncWorkerModule {
    @Binds
    fun NiaWorkerFactory.workerFactory(): WorkerFactory
}
