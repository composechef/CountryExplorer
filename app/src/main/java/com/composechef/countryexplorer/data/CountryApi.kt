package com.composechef.countryexplorer.data

import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.call.body
import com.composechef.countryexplorer.BuildConfig
import io.ktor.client.request.bearerAuth
import io.ktor.client.request.parameter

class CountryApi(
    private val client: HttpClient,
) {
    suspend fun getCountries(): CountriesResponseDto {
        return client.get("https://api.restcountries.com/countries/v5") {
            bearerAuth(BuildConfig.REST_COUNTRIES_API_KEY)
            parameter(
                key = "response_fields",
                value = "names.common,codes.fifa,flag.emoji"
            )
        }.body()
    }
}