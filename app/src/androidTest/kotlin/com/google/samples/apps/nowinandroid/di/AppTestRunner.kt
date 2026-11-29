package com.google.samples.apps.nowinandroid.di

import com.google.samples.apps.nowinandroid.core.testing.NiaTestRunner

class AppTestRunner : NiaTestRunner() {
    override val applicationClass = TestNiaApplication::class.java
}
