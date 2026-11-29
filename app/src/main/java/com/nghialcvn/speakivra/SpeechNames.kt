package com.nghialcvn.speakivra

import java.text.Normalizer

/** Provider hints improve recognition; they never replace words returned by the recognizer. */
internal fun speechNameHints(name: String?): ArrayList<String> {
    val display = name?.trim()?.takeIf { it.isNotBlank() } ?: return arrayListOf()
    val clean = Normalizer.normalize(display, Normalizer.Form.NFC)
    val folded = Normalizer.normalize(clean, Normalizer.Form.NFD).replace(Regex("\\p{M}"), "")
        .replace('đ', 'd').replace('Đ', 'D')
    return arrayListOf<String>().apply {
        listOf(clean, folded).distinct().forEach {
            add(it); add("My name is $it"); add("I'm $it"); add("I am $it")
        }
    }
}

/** Select an actual provider alternative only when it resolves the complete learner name
 * in an introduction. Ordinary sentences retain the provider's first-ranked transcript. */
internal fun selectNameHypothesis(candidates: List<String>, name: String?, prefix: String = ""): String? {
    val choices = candidates.filter { it.isNotBlank() }.take(5)
    val first = choices.firstOrNull() ?: return null
    if (name.isNullOrBlank()) return first
    fun full(value: String) = listOf(prefix, value).filter { it.isNotBlank() }.joinToString(" ")
    fun introduction(value: String) = Regex("(?i)^\\s*(?:my\\s+name\\s+is|i\\s+am|i['’]?m)\\b").containsMatchIn(full(value))
    if (!introduction(first)) return first
    return choices.firstOrNull { introduction(it) && matchWords("My name is $name", full(it)).nameMatchesExactly } ?: first
}

private fun foldName(value: String) = Normalizer.normalize(value, Normalizer.Form.NFD)
    .replace(Regex("\\p{M}+"), "").replace('Đ', 'D').replace('đ', 'd')

private val namedPlaces = listOf("Đà Nẵng", "Hà Nội", "Hải Phòng", "Hạ Long", "Hội An", "Hồ Chí Minh", "Sa Pa", "Lào Cai")
internal val spacedPlaceNames = namedPlaces.map { foldName(it).lowercase(java.util.Locale.ROOT) }.toSet()
internal val expandedPlaceNames = spacedPlaceNames.associateBy { it.replace(" ", "") }
private val latinName = Regex("""[\p{Lu}][\p{IsLatin}\p{M}]*(?:[ -]+[\p{Lu}][\p{IsLatin}\p{M}]*)*""")

internal fun lessonNameHints(reference: String): List<String> {
    val folded = foldName(reference)
    val names = namedPlaces.filter { Regex("(?i)(?<![a-z])" + Regex.escape(foldName(it)) + "(?![a-z])").containsMatchIn(folded) } +
        latinName.findAll(reference).filter { it.range.first > 0 || it.value.contains(' ') || it.value != foldName(it.value) }
            .map { it.value }.filter { it != "I" }.toList()
    return names.flatMap { listOf(it, foldName(it)) }.distinct().take(32)
}

internal fun selectLessonHypothesis(choices: List<String>, references: List<String>, chinese: Boolean, prefix: String): String? {
    if (references.isEmpty()) return null
    return choices.take(5).firstOrNull { value ->
        val full = listOf(prefix, value).filter { it.isNotBlank() }.joinToString(" ")
        value.isNotBlank() && references.any { ref ->
            if (chinese) matchChinese(ref, full).exact else {
                val match = matchWords(ref, full)
                match.hasResult && match.incorrect == 0 && matchWords(full, ref).incorrect == 0
            }
        }
    }
}
