package com.example.ui

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.R
import com.example.ui.components.AboutMeSection
import com.example.ui.components.ArtworkDetailDialog
import com.example.ui.components.ContactSection
import com.example.ui.components.CozyCatSection
import com.example.ui.components.HeroHeaderSection
import com.example.ui.components.SkillsSection
import com.example.ui.components.WorksSection
import kotlinx.coroutines.launch

@Composable
fun PortfolioScreen(
    viewModel: PortfolioViewModel = viewModel(),
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current

    val emailAddress = stringResource(R.string.contact_email_value)
    val instagramHandle = stringResource(R.string.contact_instagram_value)
    val copiedTemplate = stringResource(R.string.snackbar_copied)
    val noAppMessage = stringResource(R.string.snackbar_no_app)

    fun copyAndNotify(text: String) {
        clipboardManager.setText(AnnotatedString(text))
        coroutineScope.launch {
            snackbarHostState.showSnackbar(String.format(copiedTemplate, text))
        }
    }

    fun launchExternalUri(uriString: String, fallbackCopyText: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(uriString))
        try {
            context.startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            clipboardManager.setText(AnnotatedString(fallbackCopyText))
            coroutineScope.launch {
                snackbarHostState.showSnackbar(noAppMessage)
            }
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter,
        ) {
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .widthIn(max = 660.dp)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp),
            ) {
                // Index 0: Hero / Pembuka
                item(key = "hero") {
                    HeroHeaderSection(
                        activeTraitIndex = uiState.activeTraitIndex,
                        onSelectTrait = viewModel::selectTrait,
                        onNavigateToSection = { targetIndex ->
                            coroutineScope.launch {
                                listState.animateScrollToItem(targetIndex)
                            }
                        },
                    )
                }

                // Index 1: Tentang Saya
                item(key = "about") {
                    AboutMeSection()
                }

                // Index 2: Sudut Kucing Lucu
                item(key = "cozy_cat") {
                    CozyCatSection(
                        catPatCount = uiState.catPatCount,
                        onPatCat = viewModel::patCat,
                    )
                }

                // Index 3: Keahlian
                item(key = "skills") {
                    SkillsSection(skills = uiState.portfolioData.skills)
                }

                // Index 4: Spacer visual divider
                item(key = "spacer_works") {
                    Spacer(modifier = Modifier.height(2.dp))
                }

                // Index 5: Karya (Suka Menggambar)
                item(key = "works") {
                    WorksSection(
                        artworks = uiState.portfolioData.artworks,
                        onArtworkClick = viewModel::selectArtwork,
                    )
                }

                // Index 6: Spacer visual divider
                item(key = "spacer_contact") {
                    Spacer(modifier = Modifier.height(2.dp))
                }

                // Index 7: Kontak
                item(key = "contact") {
                    ContactSection(
                        onOpenEmail = {
                            val mailIntent = Intent(
                                Intent.ACTION_SENDTO,
                                Uri.parse("mailto:$emailAddress"),
                            )
                            try {
                                context.startActivity(mailIntent)
                            } catch (_: ActivityNotFoundException) {
                                clipboardManager.setText(AnnotatedString(emailAddress))
                                coroutineScope.launch {
                                    snackbarHostState.showSnackbar(noAppMessage)
                                }
                            }
                        },
                        onCopyEmail = { copyAndNotify(emailAddress) },
                        onOpenInstagram = {
                            launchExternalUri(
                                uriString = "https://www.instagram.com/shlaauliaa/",
                                fallbackCopyText = instagramHandle,
                            )
                        },
                        onCopyInstagram = { copyAndNotify(instagramHandle) },
                        onScrollToTop = {
                            coroutineScope.launch {
                                listState.animateScrollToItem(0)
                            }
                        },
                    )
                }
            }
        }

        uiState.selectedArtwork?.let { selectedArtwork ->
            ArtworkDetailDialog(
                artwork = selectedArtwork,
                onDismiss = viewModel::dismissArtwork,
            )
        }
    }
}
