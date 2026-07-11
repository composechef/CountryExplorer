package com.composechef.countryexplorer.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.bearerAuth
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class CountryApi(
    private val client: HttpClient
) {
    suspend fun getCountries(): CountriesResponseDto {
        return client.get("https://api.restcountries.com/countries/v5") {
            bearerAuth("")
            parameter("response_fields", "names.common,codes.fifa,flag.emoji")
        }.body()
    }
}