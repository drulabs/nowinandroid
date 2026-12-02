/*
 * Copyright 2022 The Android Open Source Project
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
import dev.zacsweers.metro.gradle.MetroPluginExtension

plugins {
    alias(libs.plugins.nowinandroid.android.library)
    alias(libs.plugins.nowinandroid.dagger)
    alias(libs.plugins.nowinandroid.metro)
}

// T01: retain explicit foreign provider scope/qualifier metadata during root cutover.
extensions.configure<MetroPluginExtension> {
    interop { includeDagger() }
}

android {
    namespace = "com.google.samples.apps.nowinandroid.core.testing"
}

dependencies {
    api(libs.kotlinx.coroutines.test)
    api(projects.core.analytics)
    api(projects.core.common)
    api(projects.core.data)
    api(projects.core.model)
    api(projects.core.notifications)


    implementation(libs.androidx.test.rules)
    api(libs.androidx.test.runner)
    implementation(libs.kotlinx.datetime)
}
