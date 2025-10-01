package br.com.challenge.fase5.automotors.adapters.out.persistence.vehicle

import br.com.challenge.fase5.automotors.core.domain.vehicle.Vehicle

object VehicleMapper {
    fun toDomain(entity: VehicleEntity) = Vehicle(
        id = entity.id,
        brand = entity.brand,
        model = entity.model,
        year = entity.year,
        color = entity.color,
        price = entity.price,
        odometerKm = entity.odometerKm,
        fuel = entity.fuel,
        transmission = entity.transmission,
        bodyType = entity.bodyType,
        plate = entity.plate,
        status = entity.status,
        createdAt = entity.createdAt,
        updatedAt = entity.updatedAt
    )

    fun toEntity(domain: Vehicle) = VehicleEntity(
        id = domain.id,
        brand = domain.brand,
        model = domain.model,
        year = domain.year,
        color = domain.color,
        price = domain.price,
        odometerKm = domain.odometerKm,
        fuel = domain.fuel,
        transmission = domain.transmission,
        bodyType = domain.bodyType,
        plate = domain.plate,
        status = domain.status,
        createdAt = domain.createdAt,
        updatedAt = domain.updatedAt
    )
}
