package com.jakewharton.mosaic

import assertk.assertThat
import assertk.assertions.isEqualTo
import assertk.assertions.isFalse
import assertk.assertions.isTrue
import com.jakewharton.mosaic.NonInteractivePolicy.AssumeAndIgnore
import com.jakewharton.mosaic.terminal.AnsiLevel
import kotlin.test.Test
import kotlinx.coroutines.test.runTest

class NonInteractiveTerminalTest {
	@Test fun defaultsToNoAnsi() = runTest {
		var called = false
		val result = withTerminal(AssumeAndIgnore) { terminal ->
			called = true
			assertThat(terminal.interactive).isFalse()
			assertThat(terminal.capabilities.ansiLevel).isEqualTo(AnsiLevel.NONE)
		}
		assertThat(result).isTrue()
		assertThat(called).isTrue()
	}

	@Test fun usesSuppliedAnsiLevel() = runTest {
		for (level in AnsiLevel.entries) {
			withTerminal(AssumeAndIgnore, nonInteractiveAnsiLevel = level) { terminal ->
				assertThat(terminal.capabilities.ansiLevel).isEqualTo(level)
			}
		}
	}
}
