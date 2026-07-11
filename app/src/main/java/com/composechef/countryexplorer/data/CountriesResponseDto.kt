package com.composechef.countryexplorer.data

import com.composechef.countryexplorer.model.Country
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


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

    @SerialName("_meta")
    val meta: CountryMetaDto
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

@Serializable
data class CountryMetaDto(
    val lastUpdatedTimestamp: Long
)
