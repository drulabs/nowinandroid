package com.google.samples.apps.nowinandroid.di

import android.app.Application

/** Tests select this application instead of production startup and its scheduled work. */
class TestNiaApplication : Application(), ApplicationGraphOwner {
    override lateinit var appGraph: TestAppComponent
        private set

    fun createGraph(): TestAppComponent =
        DaggerTestAppComponent.factory().create(this).also { appGraph = it }
}
