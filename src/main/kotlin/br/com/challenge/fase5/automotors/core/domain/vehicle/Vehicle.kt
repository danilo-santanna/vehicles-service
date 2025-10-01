package br.com.challenge.fase5.automotors.core.domain.vehicle

import java.math.BigDecimal
import java.time.Instant

data class Vehicle(
    val id: Long? = null,
    val brand: String,
    val model: String,
    val year: Int,
    val color: String,
    val price: BigDecimal,
    val odometerKm: Int,
    val fuel: Fuel,
    val transmission: Transmission,
    val bodyType: BodyType,
    val plate: String,
    val status: VehicleStatus = VehicleStatus.AVAILABLE,
    val reservedUntil: Instant? = null,
    val reservedByOrderId: Long? = null,
    val createdAt: Instant? = null,
    val updatedAt: Instant? = null
)
