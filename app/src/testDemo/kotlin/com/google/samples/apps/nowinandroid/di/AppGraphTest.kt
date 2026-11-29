package com.google.samples.apps.nowinandroid.di

import androidx.test.core.app.ApplicationProvider
import com.google.samples.apps.nowinandroid.core.model.data.ThemeBrand
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import kotlin.test.assertEquals
import kotlin.test.assertNotSame

@RunWith(RobolectricTestRunner::class)
@Config(application = TestNiaApplication::class, sdk = [35])
class AppGraphTest {
    @Test
    fun fakeStorage_isSharedWithinGraphAndIsolatedBetweenGraphs() = runTest {
        val context = ApplicationProvider.getApplicationContext<TestNiaApplication>()
        val first = DaggerTestAppComponent.factory().create(context)
        val second = DaggerTestAppComponent.factory().create(context)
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
