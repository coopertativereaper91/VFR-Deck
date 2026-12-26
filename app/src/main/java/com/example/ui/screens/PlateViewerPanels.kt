package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.seed.BriefStep
import com.example.data.seed.PlateExploreItem
import com.example.data.seed.PlateSection
import com.example.data.seed.ChartTrueFalseQuestion
import com.example.ui.components.StatusPill
import com.example.ui.theme.IfrTheme
import com.example.ui.theme.MonoCodeStyle

@Composable
internal fun ExplorePlatePanel(
    selectedSection: PlateSection,
    selectedItem: PlateExploreItem?,
    itemsInSection: List<PlateExploreItem>,
    onSelectSection: (PlateSection) -> Unit,
    onSelectItem: (PlateExploreItem) -> Unit,
    modifier: Modifier = Modifier,
) {
    val cs = MaterialTheme.colorScheme
    val ext = IfrTheme.colors

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            PlateSection.entries.forEach { sec ->
                FilterChip(
                    selected = selectedSection == sec,
                    onClick = { onSelectSection(sec) },
                    label = { Text(sec.label) },
                    modifier = Modifier.testTag("plate_sec_${sec.name.lowercase()}"),
                )
            }
        }

        if (itemsInSection.size > 1) {
            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                itemsInSection.forEach { item ->
                    val picked = selectedItem?.id == item.id
                    Surface(
                        shape = RoundedCornerShape(999.dp),
                        color = if (picked) cs.primaryContainer else cs.surfaceContainerHigh,
                        onClick = { onSelectItem(item) },
                        modifier = Modifier
                            .border(
                                1.dp,
                                if (picked) cs.primary else cs.outlineVariant,
                                RoundedCornerShape(999.dp),
                            ),
                    ) {
                        Text(
                            text = item.title.substringBefore(" (").substringBefore(" ·"),
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = if (picked) FontWeight.Bold else FontWeight.Normal),
                            color = if (picked) cs.onPrimaryContainer else cs.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        )
                    }
                }
            }
        }

        if (selectedItem != null) {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = cs.surfaceContainer,
                modifier = Modifier.fillMaxWidth().border(1.dp, cs.primary.copy(alpha = 0.35f), RoundedCornerShape(16.dp)),
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        StatusPill(
                            text = selectedItem.section.label.uppercase(),
                            backgroundColor = cs.primaryContainer,
                            contentColor = cs.onPrimaryContainer,
                        )
                        Text(
                            text = selectedItem.title,
                            style = MaterialTheme.typography.titleSmall,
                            color = cs.onSurface,
                        )
                    }
                    Text(
                        text = selectedItem.detail,
                        style = MaterialTheme.typography.bodySmall,
                        color = cs.onSurface,
                    )
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = ext.warningContainer.copy(alpha = 0.5f),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(
                            text = "TIP: ${selectedItem.faaTip}",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                            color = ext.onWarningContainer,
                            modifier = Modifier.padding(9.dp),
                        )
                    }
                }
            }
        } else {
            Text(
                text = "Tap any region directly on the chart above to inspect frequencies, altitudes, symbology, and rules.",
                style = MaterialTheme.typography.bodySmall,
                color = cs.onSurfaceVariant,
            )
        }
    }
}

@Composable
internal fun TrueFalsePlatePanel(
    questions: List<ChartTrueFalseQuestion>,
    poolSize: Int,
    currentIndex: Int,
    selectedAnswer: Boolean?,
    correctCount: Int,
    isComplete: Boolean,
    bestScorePercent: Int?,
    missedCount: Int,
    onSelectAnswer: (Boolean) -> Unit,
    onNext: () -> Unit,
    onRetryMissed: () -> Unit,
    onRestart: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val cs = MaterialTheme.colorScheme
    val ext = IfrTheme.colors

    if (questions.isEmpty()) {
        Text("No True/False questions for this chart.", style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant)
        return
    }

    if (isComplete) {
        val pct = (correctCount * 100) / questions.size
        val passed = pct >= 80
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = cs.surfaceContainer,
            modifier = modifier.fillMaxWidth().border(1.dp, if (passed) ext.success else ext.warning, RoundedCornerShape(18.dp)),
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                StatusPill(
                    text = if (passed) "CHART QUIZ PASSED · $pct%" else "REVIEW & RETRY · $pct%",
                    backgroundColor = if (passed) ext.successContainer else ext.warningContainer,
                    contentColor = if (passed) ext.onSuccessContainer else ext.onWarningContainer,
                )
                Text(
                    text = "You answered $correctCount of ${questions.size} True/False questions correctly." +
                        (bestScorePercent?.takeIf { it > 0 }?.let { " Best: $it%." } ?: "") +
                        (if (poolSize > questions.size) " Pool: $poolSize questions." else ""),
                    style = MaterialTheme.typography.bodySmall,
                    color = cs.onSurfaceVariant,
                )
                if (missedCount > 0) {
                    Button(
                        onClick = onRetryMissed,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ext.warning,
                            contentColor = ext.onWarningContainer,
                        ),
                        modifier = Modifier.fillMaxWidth().height(48.dp).testTag("tf_retry_missed_button"),
                    ) {
                        Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Retry Missed ($missedCount)")
                    }
                    OutlinedButton(
                        onClick = onRestart,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth().height(48.dp).testTag("tf_restart_button"),
                    ) {
                        Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Run Again (New Mix)")
                    }
                } else {
                    Button(
                        onClick = onRestart,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth().height(48.dp).testTag("tf_restart_button"),
                    ) {
                        Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Run Again (New Mix)")
                    }
                }
            }
        }
        return
    }

    val question = questions[currentIndex]
    val answered = selectedAnswer != null
    val isCorrect = selectedAnswer == question.isTrue

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            StatusPill(
                text = "T/F ${currentIndex + 1}/${questions.size}",
                backgroundColor = cs.primaryContainer,
                contentColor = cs.onPrimaryContainer,
            )
            Text(
                text = "$correctCount right",
                style = MonoCodeStyle,
                color = ext.success,
            )
        }
        LinearProgressIndicator(
            progress = { (currentIndex + 1).toFloat() / questions.size },
            color = cs.primary,
            trackColor = cs.surfaceContainerHighest,
            strokeCap = StrokeCap.Round,
            modifier = Modifier.fillMaxWidth().height(4.dp),
        )

        Text(
            text = question.statement,
            style = MaterialTheme.typography.titleMedium,
            color = cs.onBackground,
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            listOf(true, false).forEach { choice ->
                val isSelectedChoice = selectedAnswer == choice
                val isCorrectChoice = question.isTrue == choice

                val containerColor = when {
                    !answered -> cs.surfaceContainerHigh
                    isSelectedChoice && isCorrectChoice -> ext.successContainer
                    isSelectedChoice && !isCorrectChoice -> ext.dangerContainer
                    isCorrectChoice -> ext.successContainer.copy(alpha = 0.45f)
                    else -> cs.surfaceContainerLow
                }
                val borderColor = when {
                    !answered -> cs.outlineVariant
                    isCorrectChoice -> ext.success
                    isSelectedChoice -> ext.danger
                    else -> cs.outlineVariant.copy(alpha = 0.5f)
                }
                val contentColor = when {
                    !answered -> cs.onSurface
                    isCorrectChoice -> ext.onSuccessContainer
                    isSelectedChoice -> ext.onDangerContainer
                    else -> cs.onSurfaceVariant.copy(alpha = 0.6f)
                }
                val iconVector = when {
                    answered && isCorrectChoice -> Icons.Rounded.CheckCircle
                    answered && isSelectedChoice && !isCorrectChoice -> Icons.Rounded.Cancel
                    choice -> Icons.Rounded.Check
                    else -> Icons.Rounded.Close
                }

                Surface(
                    onClick = { if (!answered) onSelectAnswer(choice) },
                    shape = RoundedCornerShape(14.dp),
                    color = containerColor,
                    contentColor = contentColor,
                    border = BorderStroke(if (answered && (isSelectedChoice || isCorrectChoice)) 1.5.dp else 1.dp, borderColor),
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp)
                        .testTag(if (choice) "tf_answer_true" else "tf_answer_false"),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier.padding(horizontal = 12.dp),
                    ) {
                        Icon(
                            imageVector = iconVector,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (choice) "TRUE" else "FALSE",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        )
                    }
                }
            }
        }

        if (!answered) {
            Text(
                text = if (poolSize > questions.size) {
                    "Fresh mix from $poolSize True/False questions — tap True or False."
                } else {
                    "Study the chart above, then tap True or False."
                },
                style = MaterialTheme.typography.bodySmall,
                color = cs.onSurfaceVariant,
            )
        }

        AnimatedVisibility(visible = answered) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = if (isCorrect) ext.successContainer.copy(alpha = 0.5f) else ext.dangerContainer.copy(alpha = 0.45f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, if (isCorrect) ext.success else ext.danger, RoundedCornerShape(14.dp)),
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Icon(
                            imageVector = if (isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.Cancel,
                            contentDescription = if (isCorrect) "Correct answer" else "Incorrect answer",
                            tint = if (isCorrect) ext.success else ext.danger,
                            modifier = Modifier.size(18.dp),
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = (if (isCorrect) "CORRECT" else "ANSWER: ${if (question.isTrue) "TRUE" else "FALSE"}") +
                                    " · ${question.referenceTag}",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = if (isCorrect) ext.success else ext.danger,
                            )
                            Text(
                                text = question.explanation,
                                style = MaterialTheme.typography.bodySmall,
                                color = cs.onSurface,
                            )
                        }
                    }
                }
                val isLast = currentIndex == questions.lastIndex
                Button(
                    onClick = onNext,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isLast) ext.success else cs.primary,
                        contentColor = cs.onPrimary,
                    ),
                    modifier = Modifier.fillMaxWidth().height(48.dp).testTag("tf_next_button"),
                ) {
                    Text(if (isLast) "Finish Quiz" else "Next Question")
                    if (!isLast) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                    }
                }
            }
        }
    }
}

@Composable
internal fun GuidedBriefPlatePanel(
    steps: List<BriefStep>,
    currentIndex: Int,
    revealed: Boolean,
    completed: Boolean,
    onReveal: () -> Unit,
    onPrev: () -> Unit,
    onNext: () -> Unit,
    onMarkBriefed: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val cs = MaterialTheme.colorScheme
    val ext = IfrTheme.colors

    if (steps.isEmpty()) return
    val step = steps[currentIndex]

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            StatusPill(
                text = step.label,
                backgroundColor = if (completed) ext.successContainer else cs.secondaryContainer,
                contentColor = if (completed) ext.onSuccessContainer else cs.onSecondaryContainer,
            )
            Text(
                text = "${currentIndex + 1}/${steps.size}",
                style = MonoCodeStyle,
                color = cs.onSurfaceVariant,
            )
        }
        LinearProgressIndicator(
            progress = { (currentIndex + 1).toFloat() / steps.size },
            color = cs.secondary,
            trackColor = cs.surfaceContainerHighest,
            strokeCap = StrokeCap.Round,
            modifier = Modifier.fillMaxWidth().height(4.dp),
        )

        Text(
            text = step.questionPrompt,
            style = MaterialTheme.typography.titleSmall,
            color = cs.onBackground,
        )

        if (revealed) {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = cs.surfaceContainer,
                modifier = Modifier.fillMaxWidth().border(1.dp, ext.success.copy(alpha = 0.5f), RoundedCornerShape(14.dp)),
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = step.readbackValue,
                        style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                        color = ext.success,
                    )
                    Text(
                        text = step.note,
                        style = MaterialTheme.typography.bodySmall,
                        color = cs.onSurfaceVariant,
                    )
                }
            }
        } else {
            OutlinedButton(
                onClick = onReveal,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth().height(48.dp).testTag("brief_reveal_button"),
            ) {
                Icon(Icons.Rounded.Visibility, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Verify Readback")
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            OutlinedButton(
                onClick = onPrev,
                enabled = currentIndex > 0,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.height(48.dp),
            ) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Prev")
            }
            val isLast = currentIndex == steps.lastIndex
            Button(
                onClick = if (isLast) onMarkBriefed else onNext,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isLast) ext.success else cs.primary,
                    contentColor = cs.onPrimary,
                ),
                modifier = Modifier.weight(1f).height(48.dp).testTag("brief_next_button"),
            ) {
                Text(if (isLast) "Complete Brief" else "Next Item")
                if (!isLast) {
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}
