package com.google.samples.apps.nowinandroid.core.data.di

import com.google.samples.apps.nowinandroid.core.datastore.di.DataStoreModule
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

/** Kept separate so test graphs can replace disk persistence with an in-memory store. */
@Module(includes = [DataStoreModule::class])
@InstallIn(SingletonComponent::class)
interface DataStoreHiltModule
