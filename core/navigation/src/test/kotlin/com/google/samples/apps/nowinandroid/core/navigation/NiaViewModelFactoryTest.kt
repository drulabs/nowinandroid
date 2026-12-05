package com.google.samples.apps.nowinandroid.core.navigation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import com.google.common.truth.Truth.assertThat
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class NiaViewModelFactoryTest {
    private var creations = 0
    private val factory = NiaViewModelFactory(
        mapOf(
            StateViewModel::class to NiaViewModelCreator {
                creations++
                StateViewModel(it.createSavedStateHandle())
            },
        ),
    )

    @Test
    fun store_reusesSameKeyAndIsolatesDifferentKeysAndOwners() {
        val first = Robolectric.buildActivity(ComponentActivity::class.java).setup()
        val second = Robolectric.buildActivity(ComponentActivity::class.java).setup()
        try {
            assertThat(creations).isEqualTo(0)
            val firstProvider = ViewModelProvider(first.get(), factory)
            val a = firstProvider.get("a", StateViewModel::class.java)
            val b = firstProvider.get("b", StateViewModel::class.java)
            assertThat(firstProvider.get("a", StateViewModel::class.java)).isSameInstanceAs(a)
            assertThat(b).isNotSameInstanceAs(a)
            assertThat(creations).isEqualTo(2)
            assertThat(
                ViewModelProvider(second.get(), factory).get("a", StateViewModel::class.java),
            ).isNotSameInstanceAs(a)
            assertThat(creations).isEqualTo(3)
            first.get().viewModelStore.clear()
            assertThat(a.cleared).isTrue()
            assertThat(b.cleared).isTrue()
        } finally {
            first.pause().stop().destroy()
            second.pause().stop().destroy()
        }
    }

    @Test
    fun savedState_restoresAfterOwnerIsDestroyed() {
        val first = Robolectric.buildActivity(ComponentActivity::class.java).setup()
        val original = ViewModelProvider(first.get(), factory).get("search", StateViewModel::class.java)
        original.handle["query"] = "compose"
        val state = Bundle()
        first.pause().saveInstanceState(state).stop().destroy()
        val restoredOwner = Robolectric.buildActivity(ComponentActivity::class.java)
            .create(state).start().resume().visible()
        try {
            val restored = ViewModelProvider(restoredOwner.get(), factory)
                .get("search", StateViewModel::class.java)
            assertThat(restored).isNotSameInstanceAs(original)
            assertThat(restored.handle.get<String>("query")).isEqualTo("compose")
        } finally {
            restoredOwner.pause().stop().destroy()
        }
    }

    @Test
    fun missingCreator_reportsTheRequestedClass() {
        val owner = Robolectric.buildActivity(ComponentActivity::class.java).setup()
        try {
            val failure = runCatching {
                ViewModelProvider(owner.get(), NiaViewModelFactory(emptyMap()))
                    .get(StateViewModel::class.java)
            }.exceptionOrNull()
            assertThat(failure).isInstanceOf(IllegalArgumentException::class.java)
            assertThat(failure).hasMessageThat().contains(StateViewModel::class.java.name)
        } finally {
            owner.pause().stop().destroy()
        }
    }
}

class StateViewModel(val handle: SavedStateHandle) : ViewModel() {
    var cleared = false
        private set

    override fun onCleared() {
        cleared = true
    }
}
