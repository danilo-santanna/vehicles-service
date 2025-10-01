package br.com.challenge.fase5.automotors.adapters.`in`.vehicle.dto

import br.com.challenge.fase5.automotors.core.domain.vehicle.*
import java.time.Instant

fun CreateVehicleRequest.toDomain() = Vehicle(
    brand = brand,
    model = model,
    year = year,
    color = color,
    price = price,
    odometerKm = odometerKm,
    fuel = fuel,
    transmission = transmission,
    bodyType = bodyType,
    plate = plate,
    status = VehicleStatus.AVAILABLE,
    createdAt = Instant.now(),
    updatedAt = Instant.now()
)

fun UpdateVehicleRequest.toDomain(id: Long) = Vehicle(
    id = id,
    brand = brand,
    model = model,
    year = year,
    color = color,
    price = price,
    odometerKm = odometerKm,
    fuel = fuel,
    transmission = transmission,
    bodyType = bodyType,
    plate = plate,
    updatedAt = Instant.now()
)
