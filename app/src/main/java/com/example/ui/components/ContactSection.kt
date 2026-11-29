package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.OpenInNew
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R

@Composable
fun ContactSection(
    onOpenEmail: () -> Unit,
    onCopyEmail: () -> Unit,
    onOpenInstagram: () -> Unit,
    onCopyInstagram: () -> Unit,
    onScrollToTop: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colorScheme = MaterialTheme.colorScheme
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .navigationBarsPadding(),
    ) {
        SectionHeader(
            eyebrow = stringResource(R.string.section_contact_label),
            title = stringResource(R.string.section_contact_title),
            subtitle = stringResource(R.string.section_contact_subtitle),
            useGreenAccent = false,
        )
        Spacer(modifier = Modifier.height(14.dp))

        Card(
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = colorScheme.surface),
            border = BorderStroke(
                width = 1.dp,
                brush = Brush.linearGradient(
                    listOf(
                        colorScheme.primary.copy(alpha = 0.4f),
                        colorScheme.secondary.copy(alpha = 0.4f),
                    )
                ),
            ),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                ContactChannelRow(
                    label = stringResource(R.string.contact_email_label),
                    value = stringResource(R.string.contact_email_value),
                    actionText = stringResource(R.string.contact_email_action),
                    icon = Icons.Rounded.Email,
                    isPink = true,
                    onCardClick = onOpenEmail,
                    onCopyClick = onCopyEmail,
                    cardTestTag = "contact_email_card",
                    copyTestTag = "copy_email_button",
                    copyContentDescription = stringResource(R.string.cd_copy_email),
                )

                ContactChannelRow(
                    label = stringResource(R.string.contact_instagram_label),
                    value = stringResource(R.string.contact_instagram_value),
                    actionText = stringResource(R.string.contact_instagram_action),
                    icon = Icons.Rounded.CameraAlt,
                    isPink = false,
                    onCardClick = onOpenInstagram,
                    onCopyClick = onCopyInstagram,
                    cardTestTag = "contact_instagram_card",
                    copyTestTag = "copy_instagram_button",
                    copyContentDescription = stringResource(R.string.cd_copy_instagram),
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Footer with back-to-top button
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            OutlinedButton(
                onClick = onScrollToTop,
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, colorScheme.outline),
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("scroll_to_top_button"),
            ) {
                Icon(
                    imageVector = Icons.Rounded.ArrowUpward,
                    contentDescription = null,
                    tint = colorScheme.secondary,
                    modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Kembali ke Atas",
                    style = MaterialTheme.typography.labelLarge,
                    color = colorScheme.onSurface,
                )
            }

            Text(
                text = stringResource(R.string.footer_signature),
                style = MaterialTheme.typography.titleMedium,
                color = colorScheme.onBackground,
                textAlign = TextAlign.Center,
            )
            Text(
                text = stringResource(R.string.footer_note),
                style = MaterialTheme.typography.bodyMedium,
                color = colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Composable
private fun ContactChannelRow(
    label: String,
    value: String,
    actionText: String,
    icon: ImageVector,
    isPink: Boolean,
    onCardClick: () -> Unit,
    onCopyClick: () -> Unit,
    cardTestTag: String,
    copyTestTag: String,
    copyContentDescription: String,
) {
    val colorScheme = MaterialTheme.colorScheme
    val containerColor = if (isPink) {
        colorScheme.primaryContainer.copy(alpha = 0.45f)
    } else {
        colorScheme.secondaryContainer.copy(alpha = 0.5f)
    }
    val accentColor = if (isPink) colorScheme.primary else colorScheme.secondary
    val onAccentColor = if (isPink) colorScheme.onPrimary else colorScheme.onSecondary

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = containerColor,
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onCardClick)
            .testTag(cardTestTag),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(46.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(accentColor),
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = onAccentColor,
                    modifier = Modifier.size(22.dp),
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = accentColor,
                )
                Text(
                    text = value,
                    style = MaterialTheme.typography.titleMedium,
                    color = colorScheme.onSurface,
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Text(
                        text = actionText,
                        style = MaterialTheme.typography.bodyMedium,
                        color = colorScheme.onSurfaceVariant,
                    )
                    Icon(
                        imageVector = Icons.Rounded.OpenInNew,
                        contentDescription = null,
                        tint = colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(14.dp),
                    )
                }
            }

            IconButton(
                onClick = onCopyClick,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag(copyTestTag),
            ) {
                Icon(
                    imageVector = Icons.Rounded.ContentCopy,
                    contentDescription = copyContentDescription,
                    tint = accentColor,
                )
            }
        }
    }
}
