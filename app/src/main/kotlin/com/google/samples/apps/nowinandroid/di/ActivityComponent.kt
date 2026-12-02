package com.google.samples.apps.nowinandroid.di

import android.app.Activity
import com.google.samples.apps.nowinandroid.MainActivity
import dev.zacsweers.metro.GraphExtension
import dev.zacsweers.metro.Provides
import javax.inject.Scope

@Scope
@Retention(AnnotationRetention.RUNTIME)
annotation class ActivityScope

@ActivityScope
@GraphExtension(ActivityScope::class, bindingContainers = [JankStatsModule::class])
interface ActivityComponent {
    fun inject(activity: MainActivity)

    @GraphExtension.Factory
    interface Factory {
        fun create(@Provides activity: Activity): ActivityComponent
    }
}
