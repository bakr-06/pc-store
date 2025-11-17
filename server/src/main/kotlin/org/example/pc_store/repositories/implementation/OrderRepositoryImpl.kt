package org.example.pc_store.repositories.implementation

import kotlinx.datetime.LocalDate
import org.example.pc_store.models.dto.AddressResponse
import org.example.pc_store.models.dto.CountryDto
import org.example.pc_store.models.dto.OrderRequest
import org.example.pc_store.models.dto.OrderResponse
import org.example.pc_store.models.dto.OrderStatusDto
import org.example.pc_store.models.dto.PaymentTypeDto
import org.example.pc_store.models.dto.ShippingMethodResponse
import org.example.pc_store.models.dto.UserPaymentMethodResponse
import org.example.pc_store.models.dto.UserResponse
import org.example.pc_store.models.db.*
import org.example.pc_store.repositories.OrderRepository
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq

class OrderRepositoryImpl : OrderRepository {
    private val join: Join = OrderTable
        .join(
            UserTable,
            onColumn = OrderTable.userId,
            otherColumn = UserTable.id,
            joinType = JoinType.LEFT
        )
        .join(
            otherTable = UserPaymentMethodTable,
            onColumn = OrderTable.paymentMethodId,
            otherColumn = UserPaymentMethodTable.id,
            joinType = JoinType.INNER
        )
        .join(
            otherTable = AddressTable,
            joinType = JoinType.LEFT,
            onColumn = OrderTable.shippingAddressId,
            otherColumn = AddressTable.id,
        )
        .join(
            otherTable = CountryTable,
            joinType = JoinType.LEFT,
            onColumn = AddressTable.countryId,
            otherColumn = CountryTable.id
        )
        .join(
            otherTable = PaymentTypeTable,
            joinType = JoinType.LEFT,
            onColumn = UserPaymentMethodTable.paymentTypeId,
            otherColumn = PaymentTypeTable.id
        )
        .join(
            otherTable = ShippingMethod,
            joinType = JoinType.LEFT,
            onColumn = OrderTable.shippingMethodId,
            otherColumn = ShippingMethod.id
        )
        .join(
            otherTable = OrderStatusTable,
            joinType = JoinType.LEFT,
            onColumn = OrderTable.id,
            otherColumn = OrderTable.id
        )

    fun Query.toOrderResponse(): List<OrderResponse>{
        return this.map { resultRow ->
            val user = UserResponse(
                id = resultRow[UserTable.id].value,
                username = resultRow[UserTable.username],
                email = resultRow[UserTable.email],
                phoneNumber = resultRow[UserTable.phoneNumber],
                password = resultRow[UserTable.password],
                salt = resultRow[UserTable.salt],
                isAdmin = resultRow[UserTable.isAdmin],
            )
            OrderResponse(
                id = resultRow[OrderTable.id].value,
                user = user,
                orderDate = LocalDate.parse(resultRow[OrderTable.orderDate].toString()),
                paymentMethod = UserPaymentMethodResponse(
                    id = resultRow[UserPaymentMethodTable.id].value,
                    userId = user.id,
                    paymentType = PaymentTypeDto(
                        id = resultRow[PaymentTypeTable.id].value,
                        value = resultRow[PaymentTypeTable.value]
                    ),
                    provider = resultRow[UserPaymentMethodTable.provider],
                    accountNumber = resultRow[UserPaymentMethodTable.accountNumber],
                    expiryDate = LocalDate.parse(resultRow[UserPaymentMethodTable.expiryDate].toString()),
                    isDefault = resultRow[UserPaymentMethodTable.isDefault],
                ),
                shippingAddress = AddressResponse(
                    id = resultRow[AddressTable.id].value,
                    unitNumber = resultRow[AddressTable.unitNumber],
                    streetNumber = resultRow[AddressTable.streetNumber],
                    addressLine1 = resultRow[AddressTable.addressLine1],
                    addressLine2 = resultRow[AddressTable.addressLine2],
                    city = resultRow[AddressTable.city],
                    region = resultRow[AddressTable.region],
                    postalCode = resultRow[AddressTable.postalCode],
                    country = CountryDto(
                        id = resultRow[CountryTable.id].value,
                        name = resultRow[CountryTable.name]
                    )
                ),
                shippingMethod = ShippingMethodResponse(
                    id = resultRow[ShippingMethod.id].value,
                    name = resultRow[ShippingMethod.name],
                    shippingPrice = resultRow[ShippingMethod.shippingPrice],
                ),
                orderTotal = resultRow[OrderTable.orderTotal],
                orderStatus = OrderStatusDto(
                    id = resultRow[OrderStatusTable.id].value,
                    status = resultRow[OrderStatusTable.status]
                ),
            )
        }
    }

    override fun getAllOrders(): List<OrderResponse> {
        return join
            .selectAll()
            .toOrderResponse()
    }

    override fun getOrdersByUserId(id: Int): List<OrderResponse> {
        return join
            .selectAll()
            .where { UserTable.id eq id }
            .toOrderResponse()
    }

    override fun getOrderById(orderId: Int): OrderResponse {
        return join
            .selectAll()
            .where { OrderTable.id eq orderId }
            .toOrderResponse()
            .first()
    }

    override fun createOrder(orderRequest: OrderRequest) {
        OrderTable.insert {
            it[userId] = orderRequest.userId
            it[orderDate] = orderRequest.orderDate
            it[paymentMethodId] = orderRequest.paymentMethodId
            it[shippingAddressId] = orderRequest.shippingAddressId
            it[shippingMethodId] = orderRequest.shippingMethodId
            it[orderTotal] = orderRequest.orderTotal
            it[orderStatus] = orderRequest.orderStatusId
        }
    }

    override fun updateOrder(orderRequest: OrderRequest) {

    }

    override fun updateStatus(id: Int, statusId: Int) {
        OrderTable.update({ OrderTable.id eq id }) {
            it[OrderTable.orderStatus] = statusId
        }
    }

    override fun deleteOrder(orderId: Int) {
        OrderTable.deleteWhere { OrderTable.id eq orderId }
    }
}