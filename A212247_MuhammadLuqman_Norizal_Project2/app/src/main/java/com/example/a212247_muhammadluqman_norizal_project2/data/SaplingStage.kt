package com.example.a212247_muhammadluqman_norizal_project2.data

// The sapling grows as the student completes more tasks (gamified study habit).
data class SaplingStage(
    val emoji: String,
    val name: String,
    val nextAt: Int?       // completed tasks needed for the next stage (null = fully grown)
)

fun saplingStageFor(completedTasks: Int): SaplingStage = when {
    completedTasks >= 10 -> SaplingStage("🌲", "Mighty Tree", null)
    completedTasks >= 6 -> SaplingStage("🌳", "Young Tree", 10)
    completedTasks >= 3 -> SaplingStage("🌿", "Sapling", 6)
    completedTasks >= 1 -> SaplingStage("🌱", "Sprout", 3)
    else -> SaplingStage("🌰", "Seed", 1)
}
