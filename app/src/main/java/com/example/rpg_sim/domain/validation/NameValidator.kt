package com.example.rpg_sim.domain.validation

data class NameValidation(
    val isValid: Boolean,
    val error: String? = null,
    val normalized: String? = null
)

fun validatePlayerName(
    input: String,
    minLen: Int = 8,
    maxLen: Int = 16,
    forbidden: List<String> = listOf("admin", "moderator", "root")
): NameValidation {
    if (input.startsWith(" ") || input.endsWith(" ")) {
        return NameValidation(false, "Name cannot start or end with space")
    }

    val trimmed = input.trim()
    val normalized = trimmed.replace(Regex("\\s+"), " ")

    if (normalized.isEmpty()) return NameValidation(false, "Name cannot be empty")
    if (normalized.length < minLen) return NameValidation(false, "At least $minLen characters")
    if (normalized.length > maxLen) return NameValidation(false, "Max $maxLen characters")
    if (!normalized.first().isLetter()) return NameValidation(false, "Must start with a letter")

    val allowed = Regex("^[\\p{L}\\p{N}]+$")
    if (!allowed.matches(normalized)) {
        return NameValidation(false, "Only letters and digits are allowed")
    }

    val lower = normalized.lowercase()
    if (forbidden.any { lower.contains(it) }) {
        return NameValidation(false, "This name is not allowed")
    }

    return NameValidation(true, null, normalized)
}
