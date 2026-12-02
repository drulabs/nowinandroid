/*
 * Copyright 2026 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.google.samples.apps.nowinandroid.di

import androidx.lifecycle.ViewModelStore
import androidx.test.core.app.ActivityScenario
import com.google.samples.apps.nowinandroid.MainActivity
import org.junit.Rule
import org.junit.Test
import kotlin.test.assertNotSame
import kotlin.test.assertSame

/** Exercises real Activity recreation without depending on Compose test-input compatibility. */
class ActivityGraphTest {
    @get:Rule
    val graphRule = TestAppGraphRule()

    @Test
    fun recreation_retainsApplicationGraphAndViewModelStore() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            lateinit var first: MainActivity
            lateinit var firstStore: ViewModelStore
            scenario.onActivity { activity ->
                first = activity
                firstStore = activity.viewModelStore
                assertSame(graphRule.graph, (activity.application as ApplicationGraphOwner).appGraph)
            }
            scenario.recreate()
            scenario.onActivity { activity ->
                assertNotSame(first, activity)
                assertSame(firstStore, activity.viewModelStore)
                assertSame(graphRule.graph, (activity.application as ApplicationGraphOwner).appGraph)
            }
        }
    }
}
