package br.com.challenge.fase5.automotors.core.port.out.vehicle

import br.com.challenge.fase5.automotors.core.domain.vehicle.Vehicle
import br.com.challenge.fase5.automotors.core.domain.vehicle.VehicleStatus

interface VehicleRepositoryPort {
    fun save(vehicle: Vehicle): Vehicle
    fun findById(id: Long): Vehicle
    fun findAll(): List<Vehicle>
    fun deleteById(id: Long)
    fun findByStatus(status: VehicleStatus): List<Vehicle>
}
