package org.example.pc_store.models.dto

import kotlinx.serialization.Serializable

@Serializable
data class AddressResponse(
    val id: Int,
    val streetNumber: Short,
    val addressLine1: String,
    val addressLine2: String,
    val city: String,
    val region: String,
    val postalCode: String,
    val country: CountryDto,
    val unitNumber: Short,
)

@Serializable
data class AddressRequest(
    val streetNumber: Short,
    val addressLine1: String,
    val addressLine2: String,
    val city: String,
    val region: String,
    val postalCode: String,
    val countryId: Int,
    val unitNumber: Short,
)

@Serializable
data class CountryDto(
    val id: Int,
    val name: String,
)