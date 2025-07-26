package org.example.pc_store.repositories.implementation

import kotlinx.datetime.LocalDate
import org.example.pc_store.models.db.*
import org.example.pc_store.models.dto.*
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
            onColumn = OrderTable.orderStatus,
            otherColumn = OrderTable.id
        )

    fun Query.toOrderResponse(): List<OrderResponse> {
        return this.map {
            val user = UserResponse(it[UserTable.id].value, it[UserTable.name], it[UserTable.email])
            OrderResponse(
                user = user,
                orderDate = LocalDate.parse(it[OrderTable.orderDate].toString()),
                paymentMethod = UserPaymentMethodDto(
                    id = it[UserPaymentMethodTable.id].value,
                    user = user,
                    paymentType = PaymentTypeDto(
                        id = it[PaymentTypeTable.id].value,
                        value = it[PaymentTypeTable.value]
                    ),
                    provider = it[UserPaymentMethodTable.provider],
                    accountNumber = it[UserPaymentMethodTable.accountNumber],
                    expiryDate = LocalDate.parse(it[UserPaymentMethodTable.expiryDate].toString()),
                    isDefault = it[UserPaymentMethodTable.isDefault],
                ),
                shippingAddress = AddressResponse(
                    id = it[AddressTable.id].value,
                    streetNumber = it[AddressTable.streetNumber],
                    addressLine1 = it[AddressTable.addressLine1],
                    addressLine2 = it[AddressTable.addressLine2],
                    city = it[AddressTable.city],
                    region = it[AddressTable.region],
                    postalCode = it[AddressTable.postalCode],
                    country = CountryDto(
                        id = it[CountryTable.id].value,
                        name = it[CountryTable.name]
                    )
                ),
                shippingMethod = ShippingMethodResponse(
                    id = it[ShippingMethod.id].value,
                    name = it[ShippingMethod.name],
                    shippingPrice = it[ShippingMethod.shippingPrice],
                ),
                orderTotal = it[OrderTable.orderTotal],
                orderStatus = OrderStatusDto(
                    id = it[OrderTable.id].value,
                    status = it[OrderStatusTable.status]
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

    override fun getOrderById(orderId: Int): OrderResponse? {
        return join
            .selectAll()
            .where { OrderTable.id eq orderId }
            .toOrderResponse()
            .firstOrNull()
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
        OrderTable.update {
            it[userId] = orderRequest.userId
            it[orderDate] = orderRequest.orderDate
            it[paymentMethodId] = orderRequest.paymentMethodId
            it[shippingAddressId] = orderRequest.shippingAddressId
            it[shippingMethodId] = orderRequest.shippingMethodId
            it[orderTotal] = orderRequest.orderTotal
            it[orderStatus] = orderRequest.orderStatusId
        }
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