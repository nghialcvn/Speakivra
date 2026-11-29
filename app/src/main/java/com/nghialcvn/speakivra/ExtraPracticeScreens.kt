package com.nghialcvn.speakivra

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.*
import androidx.compose.ui.text.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*

@Composable
internal fun ExtraCatalogueScreen(passages: Boolean, level: String, completed: Set<String>,
    load: (Lesson) -> LessonProgress, onLevel: (String) -> Unit, onBack: () -> Unit,
    onPassage: (ReadingPassage) -> Unit, onExercise: (SpeakingExercise) -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)) {
        PageHeading(if (passages) "Luyện nói theo đoạn văn" else "Tiếng Anh nói thế nào?", "A1 • A2 • B1 • B2 • C1 • C2", onBack)
        Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CourseLevels.all.forEach {
                FilterChip(selected = it == level, onClick = { onLevel(it) }, label = { Text(it) })
            }
        }
        if (!levelIsOpen(level, Lessons.catalogue, load)) Text(CourseLevels.lockMessage(level), color = studio.coral, fontSize = 13.sp)
        val items = if (passages) ExtraPracticeData.passages.filter { it.level == level }.size else ExtraPracticeData.exercises.count { it.level == level }
        val sentences = if (passages) ExtraPracticeData.passages.filter { it.level == level }.sumOf { it.sentences.size } else ExtraPracticeData.exercises.filter { it.level == level }.sumOf { it.questions.size }
        Text("$items bài • $sentences câu", color = studio.muted, fontSize = 13.sp)
        if (passages) ExtraPracticeData.passages.filter { it.level == level }.forEach { item ->
            ExtraCatalogueCard(item.title, item.vietnamese,
                "${item.sentences.count { it.id in completed }}/${item.sentences.size} câu • ${item.english.split(' ').size} từ",
                extraTopicOpen(item.lessonId, load), item.sentences.all { it.id in completed }) { onPassage(item) }
        } else ExtraPracticeData.exercises.filter { it.level == level }.forEach { item ->
            ExtraCatalogueCard(item.topic, "Tiếng Anh nói thế nào?",
                "${item.questions.count { it.id in completed }}/${item.questions.size} câu",
                extraTopicOpen(item.lessonId, load), item.questions.all { it.id in completed }) { onExercise(item) }
        }
        Text("Học xong chủ đề 3 để mở chủ đề 4, rồi tiếp tục theo thứ tự bài học.", color = studio.muted, fontSize = 12.sp, lineHeight = 15.sp)
    }
}
@Composable
private fun ExtraCatalogueCard(title: String, subtitle: String, progress: String, open: Boolean,
    done: Boolean, onClick: () -> Unit) {
    StudioCard(Modifier.clickable(enabled = open, role = Role.Button, onClick = onClick)
        .semantics { if (!open) disabled() }) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.ExtraBold, fontSize = 18.sp, lineHeight = 23.sp)
                Text(subtitle, color = studio.muted, fontSize = 14.sp, lineHeight = 18.sp)
                Text(if (open) progress else "Đang khóa", color = studio.coral, fontSize = 12.sp, lineHeight = 15.sp)
            }
            StudioIcon(if (!open) "lock" else if (done) "check" else "chevron", Modifier.size(22.dp), studio.coral)
        }
    }
}
@Composable
private fun ExtraMicrophone(phase: String, prompt: String, onSpeak: () -> Unit) {
    Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly) {
            DecorativeWave()
            Microphone(onSpeak, Modifier.size(94.dp), large = true, active = phase == "listening")
            DecorativeWave()
        }
        Text(captureLabel(phase, prompt), color = studio.muted, fontSize = 14.sp, lineHeight = 18.sp, textAlign = TextAlign.Center)
    }
}
@Composable
internal fun ExtraSpeed(speed: Int, onSpeed: (Int) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        ExtraOutline("${speedLabel(speed)} ⌄", onClick = { expanded = true })
        DropdownMenu(expanded, onDismissRequest = { expanded = false }) {
            listOf(75, 100, 125).forEach { value ->
                DropdownMenuItem(text = { Text(speedLabel(value)) }, onClick = { expanded = false; onSpeed(value) })
            }
        }
    }
}
@Composable
internal fun PassagePracticeScreen(item: ReadingPassage, selected: Int, whole: Boolean, translation: Boolean,
    speed: Int, voice: VoiceChoice, learner: Learner, finalTranscript: String?, transcript: String,
    phase: String, status: String, onBack: () -> Unit, onSentence: (Int) -> Unit, onWhole: (Boolean) -> Unit,
    onSpeak: () -> Unit, onListen: (String) -> Unit, onSpeed: (Int) -> Unit, onTranslation: () -> Unit,
    onVoice: () -> Unit, onNext: () -> Unit) {
    var showIpa by androidx.compose.runtime.saveable.rememberSaveable { mutableStateOf(true) }
    val p = studio
    val sentence = item.sentences[selected]
    val result = matchWords(if (whole) item.english else sentence.english, finalTranscript)
    Column(Modifier.fillMaxSize().padding(horizontal = 18.dp, vertical = 12.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        PageHeading("Luyện nói theo đoạn văn", "${item.level} • ${item.topic}", onBack)
        StudioProgress((selected + 1f) / item.sentences.size)
        PracticePanes(compact = true, question = {
            StudioCard(contentPadding = 10.dp, spacing = 4.dp) {
                Text(item.title, fontSize = 21.sp, lineHeight = 26.sp, fontWeight = FontWeight.ExtraBold)
                if (whole) {
                    Text(buildAnnotatedString {
                        result.tokens.forEachIndexed { i, token ->
                            if (i > 0) append(" ")
                            val ink = if (!result.hasResult) p.ink else if (result.matched[i]) p.correctWord else p.incorrectWord
                            withStyle(SpanStyle(color = ink)) { append(token) }
                        }
                    }, fontSize = 17.sp)
                    if (showIpa) {
                        val context = androidx.compose.ui.platform.LocalContext.current
                        val ipa = remember(item, voice.accent) {
                            item.sentences.mapNotNull { IpaText.lookup(context, it.english, voice.accent) }
                                .joinToString(" ") { it.removeSurrounding("/") }
                        }
                        if (ipa.isNotBlank()) IpaLabel("/$ipa/", Modifier.fillMaxWidth())
                    }
                    if (translation) Text(item.sentences.joinToString(" ") { it.vietnamese }, color = p.muted, fontSize = 14.sp)
                } else item.sentences.forEachIndexed { index, part ->
                    val tokens = matchWords(part.english, null).tokens
                    val active = index == selected && !whole
                    val marked = buildAnnotatedString {
                        tokens.forEachIndexed { n, token ->
                            if (n > 0) append(" ")
                            val colour = if (result.hasResult && active) {
                                if (result.matched.getOrElse(n) { false }) p.correctWord else p.incorrectWord
                            } else p.ink
                            withStyle(SpanStyle(color = colour)) { append(token) }
                        }
                    }
                    Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp))
                        .background(if (active) p.coral.copy(alpha = .14f) else Color.Transparent)
                        .clickable(enabled = !whole) { onSentence(index) }.padding(6.dp)) {
                        Text(marked, fontSize = 17.sp, fontWeight = if (active) FontWeight.Bold else FontWeight.Normal)
                        if (active && showIpa) IpaLine(part.english, voice.accent, Modifier.fillMaxWidth())
                        if (translation && (whole || active)) Text(part.vietnamese, color = p.muted, fontSize = 14.sp)
                    }
                }
                PracticePlaybackControls(speed, translation, { onListen(passageSample(item.sentences, selected, whole, " ") { it.english }) },
                    onSpeed, onTranslation, if (whole) "Đoạn" else "Câu", { onWhole(!whole) }, phase == "idle")
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                TextButton(onClick = { showIpa = !showIpa }) { Text(if (showIpa) "Ẩn phiên âm" else "Hiện phiên âm") }
                TextButton(onClick = onVoice) { Text("Giọng đọc") }
            }
            PracticeDetails("Từ vựng & cụm từ") {
                item.vocabulary.forEach { word ->
                    Row(Modifier.fillMaxWidth().clickable { onListen(word.english) }.heightIn(min = 42.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Text(word.english, Modifier.weight(1f), fontWeight = FontWeight.Bold)
                        Text(word.vietnamese, Modifier.weight(1f), color = p.muted)
                        StudioIcon("speaker", Modifier.size(20.dp), p.coral)
                    }
                }
            }
        }, controls = {
            RecordStrip(phase, onSpeak)
            if (result.hasResult) SpokenResult(learner, finalTranscript.orEmpty(), result.canContinue,
                reference = if (whole) item.english else sentence.english)
            if (result.hasResult) Text("Khớp ${result.correct}/${result.tokens.size} từ · ${result.matchPercent}%", color = if (result.incorrect == 0) p.correctWord else p.incorrectWord, fontSize = 13.sp, lineHeight = 16.sp)
            if (status.isNotBlank() && (phase != "idle" || finalTranscript.isNullOrBlank())) Text(status, color = p.muted, fontSize = 12.sp, lineHeight = 15.sp)
        })
        if (result.hasResult) CoralButton(if (!result.canContinue) "Cần nói lại" else if (whole) "Hoàn thành đoạn văn" else "Câu tiếp theo",
            enabled = result.canContinue && phase == "idle", onClick = onNext)
    }
}
@Composable
internal fun SpeakingExerciseScreen(item: SpeakingExercise, selected: Int, completed: Set<String>, voice: VoiceChoice,
    learner: Learner, finalTranscript: String?, transcript: String, phase: String, status: String,
    onBack: () -> Unit, onSpeak: () -> Unit, onListen: (String) -> Unit, onNext: () -> Unit) {
    val p = studio; val question = item.questions[selected]
    val evaluation = evaluateExercise(question, finalTranscript)
    val accepted = evaluation.accepted && phase == "idle"
    var hint by remember(question.id) { mutableStateOf(false) }
    var reveal by remember(question.id) { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().padding(horizontal = 18.dp, vertical = 12.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        PageHeading("Tiếng Anh nói thế nào?", "${item.level} • ${item.topic} • Câu ${selected + 1}/${item.questions.size}", onBack)
        StudioProgress((selected + 1f) / item.questions.size)
        PracticePanes(question = {
            item.questions.forEachIndexed { index, row ->
                val active = index == selected
                val saved = row.id in completed && !active
                StudioCard(border = active, contentPadding = 6.dp, spacing = 4.dp) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Box(Modifier.size(23.dp).clip(RoundedCornerShape(5.dp)).background(p.coral.copy(alpha = .16f)), Alignment.Center) {
                            Text("${index + 1}", color = p.ink, fontSize = 12.sp, lineHeight = 15.sp, fontWeight = FontWeight.Bold)
                        }
                        Text(row.vietnamese, Modifier.weight(1f), fontWeight = if (active) FontWeight.Bold else FontWeight.Normal, fontSize = 14.sp, lineHeight = 18.sp)
                        val shown = saved || (active && (accepted || reveal))
                        Box(Modifier.weight(1f).clip(RoundedCornerShape(6.dp))
                            .background(if (shown) p.coral.copy(alpha = .12f) else Color.Transparent)
                            .then(if (shown) Modifier.border(1.dp, p.border, RoundedCornerShape(6.dp)) else Modifier.drawBehind {
                                drawRoundRect(p.border, cornerRadius = CornerRadius(6.dp.toPx()),
                                    style = Stroke(1.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(3.dp.toPx(), 3.dp.toPx()))))
                            }).padding(horizontal = 7.dp, vertical = 4.dp), Alignment.Center) {
                            val displayed = if (shown) { if (active && accepted) evaluation.reference else row.answer } else "?"
                            val feedback = if (shown && active && phase == "idle" && !finalTranscript.isNullOrBlank())
                                matchWords(displayed, finalTranscript) else null
                            Text(if (shown) wordFeedback(displayed, feedback) else androidx.compose.ui.text.AnnotatedString("?"),
                                color = if (shown) p.ink else p.muted,
                                fontSize = 13.sp, lineHeight = 17.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                        }
                        if (saved || (active && accepted)) StudioIcon("check", Modifier.size(18.dp), p.correctWord)
                    }
                }
                if (active) {
                        if (accepted || reveal) IpaLine(if (accepted) evaluation.reference else row.answer, voice.accent, Modifier.fillMaxWidth())
                        if (hint && !accepted && !reveal) Text("Gợi ý: ${row.answer.substringBefore(' ')} …", color = p.muted, fontSize = 12.sp, lineHeight = 15.sp)
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)) {
                            ExtraOutline("Gợi ý", onClick = { hint = true }, bulb = true)
                            ExtraOutline("Nghe đáp án", speaker = true, onClick = { reveal = true; onListen(row.answer) })
                        }
                }
            }
        }, controls = {
            ExtraMicrophone(phase, if (accepted) "Chạm để nói lại" else "Chạm để trả lời", onSpeak)
            SpokenResult(learner, if (phase == "idle") finalTranscript.orEmpty() else transcript,
                if (phase == "idle" && !finalTranscript.isNullOrBlank()) accepted else null,
                reference = if (phase == "idle") evaluation.reference else null)
            if (!finalTranscript.isNullOrBlank() && phase == "idle") Row(
                Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically) {
                if (accepted) StudioIcon("check", Modifier.size(19.dp).padding(end = 4.dp), p.correctWord)
                Text(if (accepted) "Cách diễn đạt phù hợp" else "Chưa khớp đáp án mẫu. Hãy nghe và thử lại nhé.",
                    color = if (accepted) p.correctWord else p.incorrectWord, fontSize = 13.sp, lineHeight = 16.sp)
            }
            if (status.isNotBlank() && (phase != "idle" || finalTranscript.isNullOrBlank())) Text(status, color = p.muted, fontSize = 12.sp, lineHeight = 15.sp)
        })
        CoralButton(if (accepted) "Câu tiếp theo" else "Cần nói lại", enabled = accepted, chevron = false,
            labelColor = if (p == NeonStudio) Color(0xFF071B3F) else null, onClick = onNext)
    }
}

@Composable
private fun ExtraOutline(label: String, onClick: () -> Unit, speaker: Boolean = false, bulb: Boolean = false) {
    Row(Modifier.clip(RoundedCornerShape(8.dp))
        .border(1.dp, studio.border, RoundedCornerShape(8.dp))
        .clickable(role = Role.Button, onClick = onClick).heightIn(min = 32.dp)
        .padding(horizontal = 10.dp, vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
        if (speaker || bulb) StudioIcon(if (speaker) "speaker" else "bulb", Modifier.size(17.dp), studio.coral)
        Text(label, color = if (speaker) studio.coral else studio.ink,
            fontWeight = FontWeight.Bold, fontSize = 12.sp, lineHeight = 16.sp)
    }
}
