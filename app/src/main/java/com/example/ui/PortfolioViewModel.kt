package com.example.ui

import androidx.lifecycle.ViewModel
import com.example.data.ArtworkItem
import com.example.data.PortfolioData
import com.example.data.PortfolioRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class PortfolioUiState(
    val portfolioData: PortfolioData,
    val selectedArtwork: ArtworkItem? = null,
    val catPatCount: Int = 0,
    val activeTraitIndex: Int = 0,
)

class PortfolioViewModel(
    repository: PortfolioRepository = PortfolioRepository(),
) : ViewModel() {
    private val _uiState = MutableStateFlow(
        PortfolioUiState(portfolioData = repository.getPortfolioData())
    )
    val uiState: StateFlow<PortfolioUiState> = _uiState.asStateFlow()

    fun selectArtwork(artwork: ArtworkItem) {
        _uiState.update { it.copy(selectedArtwork = artwork) }
    }

    fun dismissArtwork() {
        _uiState.update { it.copy(selectedArtwork = null) }
    }

    fun patCat() {
        _uiState.update { it.copy(catPatCount = it.catPatCount + 1) }
    }

    fun selectTrait(index: Int) {
        _uiState.update { it.copy(activeTraitIndex = index) }
    }
}
