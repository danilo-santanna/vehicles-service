package br.com.challenge.fase5.automotors.adapters.`in`.vehicle.dto

import br.com.challenge.fase5.automotors.core.domain.vehicle.*
import java.math.BigDecimal
import java.time.Instant

data class VehicleResponse(
    val id: Long?,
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
    val status: VehicleStatus,
    val createdAt: Instant?,
    val updatedAt: Instant?
) {
    companion object {
        fun fromDomain(v: Vehicle) = VehicleResponse(
            id = v.id,
            brand = v.brand,
            model = v.model,
            year = v.year,
            color = v.color,
            price = v.price,
            odometerKm = v.odometerKm,
            fuel = v.fuel,
            transmission = v.transmission,
            bodyType = v.bodyType,
            plate = v.plate,
            status = v.status,
            createdAt = v.createdAt,
            updatedAt = v.updatedAt
        )
    }
}
