package eu.hxreborn.remembermysort.model

/** Where a sort chosen from the sort menu should be saved. */
sealed interface SortTarget {
    /** Normal tap inside a folder: save for that folder only. */
    data class Folder(
        val key: String,
    ) : SortTarget

    /** Long-press: save as the global sort. */
    data object Global : SortTarget

    /** Normal tap in a view without folders (e.g. Recent): apply without saving. */
    data object Temporary : SortTarget
}
