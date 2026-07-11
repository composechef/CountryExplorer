package com.composechef.countryexplorer.ui.screen

import com.composechef.countryexplorer.model.Country

sealed interface CountryUiState {
    data object Loading : CountryUiState
    data class Success(val countries: List<Country>) : CountryUiState
    data class Error(val message: String) : CountryUiState
}
