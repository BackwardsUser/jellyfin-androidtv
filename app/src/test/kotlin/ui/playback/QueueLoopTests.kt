package org.jellyfin.androidtv.ui.playback

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

class QueueLoopTests : FunSpec({
	test("getNextQueueIndex moves to the next item") {
		getNextQueueIndex(0, 3, false) shouldBe 1
		getNextQueueIndex(1, 3, true) shouldBe 2
	}

	test("getNextQueueIndex ends the queue when not looping") {
		getNextQueueIndex(2, 3, false) shouldBe -1
		getNextQueueIndex(0, 0, false) shouldBe -1
	}

	test("getNextQueueIndex starts over when looping") {
		getNextQueueIndex(2, 3, true) shouldBe 0
		getNextQueueIndex(0, 1, true) shouldBe 0
		getNextQueueIndex(0, 0, true) shouldBe -1
	}

	test("rotateToFirst keeps all items in order") {
		listOf(1, 2, 3, 4).rotateToFirst { it == 3 } shouldBe listOf(3, 4, 1, 2)
		listOf(1, 2, 3, 4).rotateToFirst { it == 1 } shouldBe listOf(1, 2, 3, 4)
		listOf(1, 2, 3, 4).rotateToFirst { it == 5 } shouldBe null
	}
})
