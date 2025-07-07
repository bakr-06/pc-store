package org.example.pc_store.db.tables

import org.jetbrains.exposed.dao.id.IntIdTable


object Address : IntIdTable("address") {
    val unitNumber = short("unit_number")
    val streetNumber = short("street_number")
    val addressLine1 = varchar("address_line1", 255)
    val addressLine2 = varchar("address_line2", 255)
    val city = varchar("city", 255)
    val region = varchar("region", 255)
    val postalCode = varchar("postal_code", 255)
    val countryId = reference("country_id", Country.id)
}

object Country : IntIdTable("country") {
    val name = varchar("name", 255)
}