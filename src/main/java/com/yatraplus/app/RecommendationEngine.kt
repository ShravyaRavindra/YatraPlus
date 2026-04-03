package com.yatraplus.app

fun recommendDestinations(
    userInterests: List<String>,
    savedPlaces: List<String>
): List<Destination> {

    val scores = mutableMapOf<Destination, Int>()

    for (dest in destinations) {

        var score = 0

        // Match by category
        if (userInterests.any { it.equals(dest.category, true) }) {
            score += 2
        }

        // Match by name similarity
        if (savedPlaces.any { it.contains(dest.name, true) }) {
            score += 3
        }

        // Description keyword matching
        if (userInterests.any { keyword -> dest.description.contains(keyword, true) }) {
            score += 1
        }

        scores[dest] = score
    }

    return scores
        .filter { it.value > 0 }
        .toList()
        .sortedByDescending { it.second }
        .take(5)   // Top 5 recommendations
        .map { it.first }
}
