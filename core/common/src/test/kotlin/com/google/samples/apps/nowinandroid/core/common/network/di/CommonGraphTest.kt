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
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.createGraph
import dev.zacsweers.metro.createGraphFactory
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.test.StandardTestDispatcher
import org.junit.Test
import javax.inject.Singleton
import kotlin.coroutines.ContinuationInterceptor
import kotlin.test.assertNotSame
import kotlin.test.assertSame

class CommonGraphTest {
    @Test
    fun metroGraph_resolvesLegacyQualifiedDispatchers() {
        val graph = createGraph<MetroDispatchersGraph>()
        assertSame(Dispatchers.IO, graph.ioDispatcher())
        assertSame(Dispatchers.Default, graph.defaultDispatcher())
    }

    @Test
    fun productionGraphs_shareDispatcherValuesButIsolateApplicationScopes() {
        val first = createGraph<ProductionCommonComponent>()
        val second = createGraph<ProductionCommonComponent>()
        val firstScope = first.applicationScope()
        val secondScope = second.applicationScope()
        try {
            assertSame(first.ioDispatcher(), second.ioDispatcher())
            assertSame(first.defaultDispatcher(), second.defaultDispatcher())
            assertSame(first.defaultDispatcher(), firstScope.coroutineContext[ContinuationInterceptor])
            assertNotSame(firstScope, secondScope)
        } finally {
            firstScope.cancel()
            secondScope.cancel()
        }
    }

    @Test
    fun productionGraph_providesQualifiedDispatchersAndApplicationScope() {
        val graph = createGraph<ProductionCommonComponent>()
        val scope = graph.applicationScope()
        try {
            assertSame(Dispatchers.IO, graph.ioDispatcher())
            assertSame(Dispatchers.Default, graph.defaultDispatcher())
            assertSame(Dispatchers.Default, scope.coroutineContext[ContinuationInterceptor])
            assertSame(scope, graph.applicationScope())
        } finally {
            scope.cancel()
        }
    }

    @Test
    fun testGraph_replacesDispatcherAndIsolatesApplicationScopes() {
        val dispatcher = StandardTestDispatcher()
        val first = createGraphFactory<TestCommonComponent.Factory>().create(dispatcher)
        val second = createGraphFactory<TestCommonComponent.Factory>().create(dispatcher)
        val firstScope = first.applicationScope()
        val secondScope = second.applicationScope()
        try {
            assertSame(dispatcher, firstScope.coroutineContext[ContinuationInterceptor])
            assertSame(firstScope, first.applicationScope())
            assertNotSame(firstScope, secondScope)
        } finally {
            firstScope.cancel()
            secondScope.cancel()
        }
    }
}

@Singleton
@DependencyGraph(Singleton::class, bindingContainers = [DispatchersModule::class, CoroutineScopesModule::class])
internal interface ProductionCommonComponent {
    @Dispatcher(IO)
    fun ioDispatcher(): CoroutineDispatcher

    @Dispatcher(Default)
    fun defaultDispatcher(): CoroutineDispatcher

    @ApplicationScope
    fun applicationScope(): CoroutineScope
}

@Singleton
@DependencyGraph(Singleton::class, bindingContainers = [CoroutineScopesModule::class])
internal interface TestCommonComponent {
    @ApplicationScope
    fun applicationScope(): CoroutineScope

    @DependencyGraph.Factory
    interface Factory {
        fun create(
            @Provides @Dispatcher(Default) dispatcher: CoroutineDispatcher,
        ): TestCommonComponent
    }
}
