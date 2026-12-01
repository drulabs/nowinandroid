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

package com.google.samples.apps.nowinandroid.core.common.network.di

import com.google.samples.apps.nowinandroid.core.common.network.Dispatcher
import com.google.samples.apps.nowinandroid.core.common.network.NiaDispatchers.Default
import com.google.samples.apps.nowinandroid.core.common.network.NiaDispatchers.IO
import dagger.Module
import dagger.Provides
import dev.zacsweers.metro.createGraph
import kotlinx.coroutines.CoroutineDispatcher

@Module
object DispatchersModule {
    // T06: forward existing Dagger consumers through the Metro pilot until root cutover.
    private val graph = createGraph<MetroDispatchersGraph>()

    @Provides
    @Dispatcher(IO)
    fun providesIODispatcher(): CoroutineDispatcher = graph.ioDispatcher()

    @Provides
    @Dispatcher(Default)
    fun providesDefaultDispatcher(): CoroutineDispatcher = graph.defaultDispatcher()
}
