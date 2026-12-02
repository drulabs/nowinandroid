package com.google.samples.apps.nowinandroid.sync.workers

import android.content.Context
import androidx.work.ListenableWorker
import androidx.work.WorkerFactory
import androidx.work.WorkerParameters
import dev.zacsweers.metro.Inject

class NiaWorkerFactory @Inject internal constructor(
    private val syncWorkerFactory: SyncWorker.Factory,
) : WorkerFactory() {
    override fun createWorker(
        appContext: Context,
        workerClassName: String,
        workerParameters: WorkerParameters,
    ): ListenableWorker? =
        if (workerClassName == SyncWorker::class.java.name) {
            syncWorkerFactory.create(appContext, workerParameters)
        } else {
            null
        }
}
