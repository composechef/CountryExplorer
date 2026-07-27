package com.composechef.countryexplorer.ui.screen

import androidx.lifecycle.ViewModel
import com.composechef.countryexplorer.data.CountryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import com.composechef.countryexplorer.data.toUserMessage
import kotlinx.coroutines.flow.update
import androidx.lifecycle.ViewModelProvider



class CountryViewModel(
    private val repository: CountryRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow<CountryUiState>(CountryUiState.Loading)
    val uiState: StateFlow<CountryUiState> = _uiState.asStateFlow()

    init {
        getCountries()
    }

    private fun getCountries() {
        viewModelScope.launch {
            repository.getCountries()  .onSuccess { countries ->
                _uiState.value = CountryUiState.Success(countries)
            }.onFailure { error ->
                _uiState.value = CountryUiState.Error(error.toUserMessage())
            }
        }
    }

    fun reloadCountries() {
        _uiState.update { CountryUiState.Loading }
        getCountries()
    }

    class Factory(
        private val repository: CountryRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(CountryViewModel::class.java)) {
                return CountryViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}