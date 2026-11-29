package com.google.samples.apps.nowinandroid.core.data.di

import android.content.Context
import com.google.samples.apps.nowinandroid.core.common.di.NiaApplicationContext
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent

/** Bridges the Hilt context binding until AppComponent binds the project qualifier directly. */
@Module
@InstallIn(SingletonComponent::class)
internal object ApplicationContextHiltModule {
    @Provides
    @NiaApplicationContext
    fun applicationContext(@ApplicationContext context: Context): Context = context
}
