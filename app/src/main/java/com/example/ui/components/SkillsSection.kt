package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Brush
import androidx.compose.material.icons.rounded.PhotoCamera
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AccentTone
import com.example.data.SkillItem

@Composable
fun SkillsSection(
    skills: List<SkillItem>,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
    ) {
        SectionHeader(
            eyebrow = stringResource(R.string.section_skills_label),
            title = stringResource(R.string.section_skills_title),
            subtitle = stringResource(R.string.section_skills_subtitle),
            useGreenAccent = false,
        )
        Spacer(modifier = Modifier.height(14.dp))
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            skills.forEach { skill ->
                SkillCard(skill = skill)
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SkillCard(skill: SkillItem) {
    val colorScheme = MaterialTheme.colorScheme
    val isPink = skill.accentTone == AccentTone.PINK

    val cardBg = if (isPink) {
        colorScheme.primaryContainer.copy(alpha = 0.34f)
    } else {
        colorScheme.secondaryContainer.copy(alpha = 0.42f)
    }
    val borderCol = if (isPink) {
        colorScheme.primary.copy(alpha = 0.25f)
    } else {
        colorScheme.secondary.copy(alpha = 0.28f)
    }
    val iconBg = if (isPink) colorScheme.primary else colorScheme.secondary
    val iconTint = if (isPink) colorScheme.onPrimary else colorScheme.onSecondary
    val tagBg = if (isPink) colorScheme.surface else colorScheme.surface
    val tagText = if (isPink) colorScheme.primary else colorScheme.secondary

    val skillIcon = when (skill.id) {
        "fotografi" -> Icons.Rounded.PhotoCamera
        "editing" -> Icons.Rounded.Tune
        else -> Icons.Rounded.Brush
    }

    Card(
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = cardBg),
        border = BorderStroke(1.dp, borderCol),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("skill_card_${skill.id}"),
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(iconBg),
                ) {
                    Icon(
                        imageVector = skillIcon,
                        contentDescription = null,
                        tint = iconTint,
                        modifier = Modifier.size(24.dp),
                    )
                }
                Column {
                    Text(
                        text = skill.title,
                        style = MaterialTheme.typography.titleLarge,
                        color = colorScheme.onSurface,
                    )
                    Text(
                        text = skill.subtitle,
                        style = MaterialTheme.typography.labelLarge,
                        color = tagText,
                    )
                }
            }

            Text(
                text = skill.description,
                style = MaterialTheme.typography.bodyMedium,
                color = colorScheme.onSurfaceVariant,
            )

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                skill.highlights.forEach { highlight ->
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = tagBg,
                        border = BorderStroke(1.dp, borderCol),
                    ) {
                        Text(
                            text = highlight,
                            style = MaterialTheme.typography.labelLarge,
                            color = tagText,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        )
                    }
                }
            }
        }
    }
}
