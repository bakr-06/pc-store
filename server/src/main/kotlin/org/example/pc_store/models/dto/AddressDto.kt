package org.example.pc_store.models.dto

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

data class CountryDto(
    val id: Int,
    val name: String,
)