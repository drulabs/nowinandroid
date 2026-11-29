package com.google.samples.apps.nowinandroid.core.data.di

import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

/** Temporary adapter, replaced by fake bindings in Hilt tests. Remove at root graph cutover. */
@Module(includes = [DataModule::class])
@InstallIn(SingletonComponent::class)
interface DataHiltModule
