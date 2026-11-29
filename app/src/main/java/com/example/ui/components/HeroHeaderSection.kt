package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Pets
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Spa
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R

data class QuickNavItem(
    val label: String,
    val targetIndex: Int,
    val testTag: String,
)

private data class TraitDetail(
    val title: String,
    val note: String,
    val icon: ImageVector,
    val isPink: Boolean,
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HeroHeaderSection(
    activeTraitIndex: Int,
    onSelectTrait: (Int) -> Unit,
    onNavigateToSection: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colorScheme = MaterialTheme.colorScheme
    val navItems = listOf(
        QuickNavItem(stringResource(R.string.nav_about), 1, "nav_about_button"),
        QuickNavItem(stringResource(R.string.nav_skills), 3, "nav_skills_button"),
        QuickNavItem(stringResource(R.string.nav_works), 5, "nav_works_button"),
        QuickNavItem(stringResource(R.string.nav_contact), 7, "nav_contact_button"),
    )
    val traits = listOf(
        TraitDetail(
            title = stringResource(R.string.trait_cheerful),
            note = "Membawa energi positif dan senyum hangat di setiap kolaborasi.",
            icon = Icons.Rounded.AutoAwesome,
            isPink = true,
        ),
        TraitDetail(
            title = stringResource(R.string.trait_reliable),
            note = "Konsisten, terstruktur, dan tepat waktu dalam mengelola tugas tim.",
            icon = Icons.Rounded.Verified,
            isPink = false,
        ),
        TraitDetail(
            title = stringResource(R.string.trait_calm),
            note = "Tetap tenang saat menyusun strategi komunikasi maupun di balik layar.",
            icon = Icons.Rounded.Spa,
            isPink = true,
        ),
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        colorScheme.primaryContainer.copy(alpha = 0.55f),
                        colorScheme.secondaryContainer.copy(alpha = 0.35f),
                        colorScheme.background,
                    ),
                ),
            )
            .statusBarsPadding()
            .padding(bottom = 16.dp),
    ) {
        Canvas(modifier = Modifier.matchParentSize()) {
            drawCircle(
                color = colorScheme.primary.copy(alpha = 0.08f),
                radius = size.width * 0.42f,
                center = Offset(size.width * 0.88f, size.height * 0.16f),
            )
            drawCircle(
                color = colorScheme.secondary.copy(alpha = 0.09f),
                radius = size.width * 0.36f,
                center = Offset(size.width * 0.10f, size.height * 0.52f),
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // Single-page quick jump pills
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                navItems.forEach { item ->
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = colorScheme.surface.copy(alpha = 0.92f),
                        border = BorderStroke(1.dp, colorScheme.outline.copy(alpha = 0.6f)),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(50))
                            .clickable { onNavigateToSection(item.targetIndex) }
                            .testTag(item.testTag),
                    ) {
                        Text(
                            text = item.label,
                            style = MaterialTheme.typography.labelLarge,
                            color = colorScheme.onSurface,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Circular Profile Photo with Pink & Green double ring + Cat badge
            Box(contentAlignment = Alignment.Center) {
                Box(
                    modifier = Modifier
                        .size(138.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                listOf(colorScheme.primary, colorScheme.secondary)
                            )
                        )
                        .padding(4.dp)
                        .clip(CircleShape)
                        .background(colorScheme.surface)
                        .padding(4.dp),
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_sahla_profile),
                        contentDescription = stringResource(R.string.cd_profile_photo),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .matchParentSize()
                            .clip(CircleShape)
                            .testTag("hero_profile_image"),
                    )
                }

                Surface(
                    shape = CircleShape,
                    color = colorScheme.secondary,
                    contentColor = colorScheme.onSecondary,
                    shadowElevation = 4.dp,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .offset(x = (-2).dp, y = (-2).dp)
                        .border(2.dp, colorScheme.surface, CircleShape)
                        .size(36.dp),
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.Pets,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Enlarged prominent name at the top
            Text(
                text = stringResource(R.string.hero_name),
                style = MaterialTheme.typography.displayLarge.copy(
                    fontSize = 46.sp,
                    lineHeight = 52.sp,
                ),
                color = colorScheme.onBackground,
                textAlign = TextAlign.Center,
                modifier = Modifier.testTag("hero_name_text"),
            )

            Spacer(modifier = Modifier.height(10.dp))

            // UNJ Humas & Komunikasi Digital badge
            Surface(
                shape = RoundedCornerShape(50),
                color = colorScheme.secondaryContainer,
                contentColor = colorScheme.onSecondaryContainer,
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.School,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                    )
                    Text(
                        text = stringResource(R.string.hero_role),
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold,
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Short cheerful & calm intro
            Text(
                text = stringResource(R.string.hero_intro),
                style = MaterialTheme.typography.bodyLarge,
                color = colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 6.dp),
            )

            Spacer(modifier = Modifier.height(18.dp))

            // Interactive Gaya Chips: Ceria, Dapat Diandalkan, Kalem
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                traits.forEachIndexed { index, trait ->
                    val isSelected = index == activeTraitIndex
                    val containerColor = when {
                        isSelected && trait.isPink -> colorScheme.primary
                        isSelected && !trait.isPink -> colorScheme.secondary
                        trait.isPink -> colorScheme.primaryContainer.copy(alpha = 0.72f)
                        else -> colorScheme.secondaryContainer.copy(alpha = 0.72f)
                    }
                    val contentColor = when {
                        isSelected && trait.isPink -> colorScheme.onPrimary
                        isSelected && !trait.isPink -> colorScheme.onSecondary
                        trait.isPink -> colorScheme.onPrimaryContainer
                        else -> colorScheme.onSecondaryContainer
                    }
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = containerColor,
                        contentColor = contentColor,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(50))
                            .clickable { onSelectTrait(index) }
                            .testTag("trait_chip_${index}"),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Icon(
                                imageVector = trait.icon,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp),
                            )
                            Text(
                                text = trait.title,
                                style = MaterialTheme.typography.labelLarge,
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            AnimatedContent(
                targetState = traits.getOrElse(activeTraitIndex) { traits.first() },
                transitionSpec = { fadeIn() togetherWith fadeOut() },
                label = "trait_note_transition",
            ) { selectedTrait ->
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = colorScheme.surface.copy(alpha = 0.9f),
                    border = BorderStroke(1.dp, colorScheme.outline.copy(alpha = 0.5f)),
                ) {
                    Text(
                        text = selectedTrait.note,
                        style = MaterialTheme.typography.bodyMedium,
                        color = colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                    )
                }
            }
        }
    }
}
