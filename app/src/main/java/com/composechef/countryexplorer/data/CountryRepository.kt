package com.composechef.countryexplorer.data

import com.composechef.countryexplorer.model.Country

class CountryRepository(
    private val api: CountryApi
) {
    suspend fun getCountries(): Result<List<Country>> {
        return runCatching {
            api.getCountries().data
                .objects
                .map(CountryDto::toCountry)
                .sortedBy(Country::name)
        }
    }
}
