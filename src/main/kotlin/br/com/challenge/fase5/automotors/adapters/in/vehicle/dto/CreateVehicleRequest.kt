package br.com.challenge.fase5.automotors.adapters.`in`.vehicle.dto

import br.com.challenge.fase5.automotors.core.domain.vehicle.*
import jakarta.validation.constraints.*
import java.math.BigDecimal

data class CreateVehicleRequest(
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
    val plate: String
)
