package com.shilapi.xcertplay.orchestration

/** Connected phones first, then the one that last answered, then a stable address order. */
internal fun orderWirelessCandidates(
    bonded: Collection<String>,
    connected: Set<String>,
    lastUsed: String?,
): List<String> = bonded.sortedWith(
    compareByDescending<String> { it in connected }
        .thenByDescending { it == lastUsed }
        .thenBy { it },
)
