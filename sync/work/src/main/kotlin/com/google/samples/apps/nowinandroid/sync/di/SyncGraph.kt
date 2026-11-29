package com.google.samples.apps.nowinandroid.sync.di

import androidx.work.WorkerFactory
import com.google.samples.apps.nowinandroid.core.data.util.SyncManager

interface SyncGraph {
    val workerFactory: WorkerFactory
    val syncManager: SyncManager
}

interface SyncGraphOwner {
    val syncGraph: SyncGraph
}
