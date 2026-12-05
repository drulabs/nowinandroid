package com.google.samples.apps.nowinandroid.di

import android.app.Application
import dev.zacsweers.metro.createGraphFactory

/** Tests select this application instead of production startup and its scheduled work. */
class TestNiaApplication : Application(), ApplicationGraphOwner {
    override lateinit var appGraph: TestAppComponent
        private set

    fun createGraph(): TestAppComponent =
        createGraphFactory<TestAppComponent.Factory>().create(this).also { appGraph = it }
}
