package br.com.challenge.fase5.automotors.adapters.`in`.vehicle.dto

import br.com.challenge.fase5.automotors.core.domain.vehicle.*
import jakarta.validation.constraints.*
import java.math.BigDecimal
import java.time.Instant

data class UpdateVehicleRequest(
    @field:NotBlank @field:Size(max = 100)
    val brand: String,

    @field:NotBlank @field:Size(max = 100)
    val model: String,

    @field:Min(1900) @field:Max(2100)
    val year: Int,

    @field:NotBlank
    val color: String,

    @field:DecimalMin("0.0")
    val price: BigDecimal,

    @field:Min(0)
    val odometerKm: Int,

    val fuel: Fuel,
    val transmission: Transmission,
    val bodyType: BodyType,

    @field:NotBlank @field:Size(min = 7, max = 8)
    @field:Pattern(
        regexp = "^[A-Z]{3}-?[0-9]{4}$|^[A-Z]{3}[0-9][A-Z][0-9]{2}$",
        message = "Invalid plate format"
    )
    val plate: String,

    val status: VehicleStatus? = null,
    val reservedByOrderId: Long? = null,
    val reservedUntil: Instant? = null
)
