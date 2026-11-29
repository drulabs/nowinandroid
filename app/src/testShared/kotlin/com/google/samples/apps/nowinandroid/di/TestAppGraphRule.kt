package com.google.samples.apps.nowinandroid.di

import androidx.test.core.app.ApplicationProvider
import kotlinx.coroutines.cancel
import org.junit.rules.ExternalResource

/** The outer rule installs an isolated graph before Activity launch and releases its scope last. */
class TestAppGraphRule : ExternalResource() {
    lateinit var graph: TestAppComponent
        private set

    override fun before() {
        graph = ApplicationProvider.getApplicationContext<TestNiaApplication>().createGraph()
    }

    override fun after() {
        graph.applicationScope().cancel()
    }
}
