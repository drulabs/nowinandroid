package com.google.samples.apps.nowinandroid.sync.workers

import android.app.Application
import com.google.samples.apps.nowinandroid.sync.di.SyncGraphOwner

class SyncTestApplication : Application(), SyncGraphOwner {
    override lateinit var syncGraph: TestSyncComponent
}
