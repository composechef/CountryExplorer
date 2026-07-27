package com.composechef.countryexplorer.data

import com.composechef.countryexplorer.model.Country
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class CountriesResponseDto(
    val data: CountriesDataDto
)

@Serializable
data class CountriesDataDto(
    val objects: List<CountryDto>
)

@Serializable
data class CountryDto(
    val names: CountryNamesDto,
    val codes: CountryCodesDto,
    val flag: CountryFlagDto,
) {
    fun toCountry(): Country {
        return Country(
            name = names.common,
            fifaCode = codes.fifa,
            flag = flag.flag,
        )
    }
}

@Serializable
data class CountryNamesDto(
    val common: String
)

@Serializable
data class CountryCodesDto(
    val fifa: String
)

@Serializable
data class CountryFlagDto(
    @SerialName("emoji")
    val flag: String
)
