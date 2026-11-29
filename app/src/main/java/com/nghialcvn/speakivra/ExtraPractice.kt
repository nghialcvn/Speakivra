package com.nghialcvn.speakivra

internal data class ReadingSentence(val id: String, val english: String, val vietnamese: String)
internal data class PracticeVocabulary(val english: String, val vietnamese: String)
internal data class ReadingPassage(val id: String, val level: String, val lessonId: String,
    val title: String, val vietnamese: String, val topic: String,
    val sentences: List<ReadingSentence>, val vocabulary: List<PracticeVocabulary>) {
    val english get() = sentences.joinToString(" ") { it.english }
}
internal data class ExerciseQuestion(val id: String, val vietnamese: String, val answers: List<String>) {
    val answer get() = answers.first()
}
internal data class SpeakingExercise(val id: String, val level: String, val lessonId: String,
    val topic: String, val questions: List<ExerciseQuestion>)
internal data class ExerciseEvaluation(val accepted: Boolean, val reference: String, val words: WordMatch)

/** Spoken exercises use the same mismatch threshold as listening and speaking practice.
 * Keep each unmatched word visible even when the learner may continue. */
internal fun evaluateExercise(question: ExerciseQuestion, transcript: String?): ExerciseEvaluation {
    val results = question.answers.map { answer ->
        val words = matchWords(answer, transcript)
        ExerciseEvaluation(words.canContinue, answer, words)
    }
    return results.maxBy { it.words.correct.toDouble() / it.words.tokens.size.coerceAtLeast(1) }
}
internal fun nextUnfinishedQuestion(exercise: SpeakingExercise, completed: Set<String>): Int =
    exercise.questions.indexOfFirst { it.id !in completed }.coerceAtLeast(0)
internal fun extraTopicOpen(lessonId: String, load: (Lesson) -> LessonProgress): Boolean =
    Lessons.catalogue.firstOrNull { it.id == lessonId }?.let { topicIsOpen(it, Lessons.catalogue, load) } ?: false

internal fun <T> passageSample(lines: List<T>, selected: Int, whole: Boolean, separator: String, text: (T) -> String): String =
    if (whole) lines.joinToString(separator, transform = text) else text(lines[selected])
