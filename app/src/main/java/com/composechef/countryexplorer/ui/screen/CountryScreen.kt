package com.composechef.countryexplorer.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.composechef.countryexplorer.data.CountryApi
import com.composechef.countryexplorer.data.CountryRepository
import com.composechef.countryexplorer.data.httpClient
import com.composechef.countryexplorer.model.Country

@Composable
fun CountryScreen(
    modifier: Modifier = Modifier,
    viewModel: CountryViewModel = viewModel<CountryViewModel>(
        factory = CountryViewModel.Factory(
            repository = CountryRepository(
                api = CountryApi(httpClient)
            )
        )
    )
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    CountryContent(
        uiState = uiState,
        onRetry = viewModel::reloadCountries,
        modifier = modifier
    )
}

@Composable
private fun CountryContent(
    uiState: CountryUiState,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold { innerPadding ->
        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding)
        ) {
            when (uiState) {
                CountryUiState.Loading -> CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )

                is CountryUiState.Error -> ErrorContent(
                    message = uiState.message,
                    onRetry = onRetry
                )

                is CountryUiState.Success -> CountryList(
                    countries = uiState.countries
                )
            }
        }
    }
}

@Composable
private fun CountryList(
    countries: List<Country>,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp)
    ) {
        item("title") {
            Text(
                text = "Country Explorer",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 4.dp)
            )
        }

        items(
            items = countries,
            key = { it.name }
        ) { country ->
            CountryRow(country = country)
            HorizontalDivider()
        }
    }
}

@Composable
private fun CountryRow(
    country: Country,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            text = "${country.flag} ${country.name} ${country.fifaCode}",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun ErrorContent(
    message: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = message,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.error
        )

        Button(onClick = onRetry) {
            Text(text = "Réessayer")
        }
    }
}
