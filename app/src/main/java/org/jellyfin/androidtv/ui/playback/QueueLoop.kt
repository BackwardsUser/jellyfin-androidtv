package org.jellyfin.androidtv.ui.playback

/**
 * Get the index of the item to play after [currentIndex], or -1 when the queue has ended.
 * With [loop] enabled the first item follows the last one.
 */
fun getNextQueueIndex(currentIndex: Int, size: Int, loop: Boolean): Int = when {
	currentIndex + 1 < size -> currentIndex + 1
	loop && size > 0 -> 0
	else -> -1
}

/**
 * Rotate the list so it starts at the first item matching [predicate], moving all items before it to the end.
 * Returns null when there is no matching item.
 */
fun <T> List<T>.rotateToFirst(predicate: (T) -> Boolean): List<T>? {
	val index = indexOfFirst(predicate)
	return if (index == -1) null else drop(index) + take(index)
}
