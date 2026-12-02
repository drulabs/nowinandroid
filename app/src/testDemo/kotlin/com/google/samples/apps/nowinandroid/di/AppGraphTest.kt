package com.google.samples.apps.nowinandroid.di

import androidx.activity.ComponentActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.MutableCreationExtras
import androidx.test.core.app.ApplicationProvider
import com.google.samples.apps.nowinandroid.MainActivity
import com.google.samples.apps.nowinandroid.core.model.data.ThemeBrand
import com.google.samples.apps.nowinandroid.core.navigation.NiaViewModelArguments
import com.google.samples.apps.nowinandroid.feature.topic.impl.TopicViewModel
import dev.zacsweers.metro.createGraphFactory
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotSame
import kotlin.test.assertSame

@RunWith(RobolectricTestRunner::class)
@Config(application = TestNiaApplication::class, sdk = [35])
class AppGraphTest {
    @Test
    fun activityExtensions_keepSeparateActivityDependencies() {
        val application = ApplicationProvider.getApplicationContext<TestNiaApplication>()
        val graph = application.createGraph()
        val first = Robolectric.buildActivity(MainActivity::class.java).get()
        val second = Robolectric.buildActivity(MainActivity::class.java).get()
        // JankStats requires a DecorView; preserve deferred construction until it exists.
        first.window.decorView
        second.window.decorView
        try {
            val firstChild = graph.activityComponentFactory().create(first)
            val secondChild = graph.activityComponentFactory().create(second)
            firstChild.inject(first)
            secondChild.inject(second)

            assertNotSame(firstChild, secondChild)
            assertFalse(first.lazyStats.isInitialized())
            assertFalse(second.lazyStats.isInitialized())
            val firstStats = first.lazyStats.value
            val secondStats = second.lazyStats.value
            assertSame(firstStats, first.lazyStats.value)
            assertNotSame(firstStats, secondStats)
            firstStats.isTrackingEnabled = false
            secondStats.isTrackingEnabled = false
            assertSame(graph, application.appGraph)
        } finally {
            graph.applicationScope().cancel()
        }
    }

    @Test
    fun nativeCreatorMap_preservesTopicArgumentsAndStoreKeys() {
        val application = ApplicationProvider.getApplicationContext<TestNiaApplication>()
        val graph = application.createGraph()
        val owner = Robolectric.buildActivity(ComponentActivity::class.java).setup()
        try {
            // Resolving the complete native map must not create assisted ViewModels.
            val factory = graph.niaViewModelFactory
            fun provider(topicId: String) = ViewModelProvider(
                owner.get().viewModelStore,
                factory,
                MutableCreationExtras(owner.get().defaultViewModelCreationExtras).apply {
                    this[NiaViewModelArguments] = topicId
                },
            )

            val first = provider("1").get("topic:1", TopicViewModel::class.java)
            val repeated = provider("2").get("topic:1", TopicViewModel::class.java)
            val second = provider("2").get("topic:2", TopicViewModel::class.java)
            assertSame(first, repeated)
            assertEquals("1", repeated.topicId)
            assertEquals("2", second.topicId)
            assertNotSame(first, second)
        } finally {
            owner.pause().stop().destroy()
            graph.applicationScope().cancel()
        }
    }

    @Test
    fun fakeStorage_isSharedWithinGraphAndIsolatedBetweenGraphs() = runTest {
        val context = ApplicationProvider.getApplicationContext<TestNiaApplication>()
        val first = createGraphFactory<TestAppComponent.Factory>().create(context)
        val second = createGraphFactory<TestAppComponent.Factory>().create(context)
        try {
            first.userDataRepository().setThemeBrand(ThemeBrand.ANDROID)
            assertEquals(
                ThemeBrand.ANDROID,
                first.userDataRepository().userData.first().themeBrand,
            )
            assertEquals(
                ThemeBrand.DEFAULT,
                second.userDataRepository().userData.first().themeBrand,
            )
            assertNotSame(first.applicationScope(), second.applicationScope())
        } finally {
            first.applicationScope().cancel()
            second.applicationScope().cancel()
        }
    }
}
