package br.com.challenge.fase5.automotors.core.port.`in`.vehicle

import br.com.challenge.fase5.automotors.core.domain.vehicle.Vehicle

interface ManageVehicleUseCase {
    fun create(vehicle: Vehicle): Vehicle
    fun update(id: Long, vehicle: Vehicle): Vehicle
    fun delete(id: Long)
    fun get(id: Long): Vehicle
    fun listAll(): List<Vehicle>
    fun listAvailable(): List<Vehicle>
    fun listSold(): List<Vehicle>
}