package br.com.challenge.fase5.automotors.core.usecase.vehicle

import br.com.challenge.fase5.automotors.core.domain.vehicle.Vehicle
import br.com.challenge.fase5.automotors.core.domain.vehicle.VehicleStatus
import br.com.challenge.fase5.automotors.core.port.`in`.vehicle.ManageVehicleUseCase
import br.com.challenge.fase5.automotors.core.port.out.vehicle.VehicleRepositoryPort
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class ManageVehicleService(
    private val repo: VehicleRepositoryPort
) : ManageVehicleUseCase {

    @Transactional
    override fun create(vehicle: Vehicle): Vehicle = repo.save(vehicle)

    @Transactional
    override fun update(id: Long, vehicle: Vehicle): Vehicle {
        val current = repo.findById(id)
        val toSave = vehicle.copy(id = current.id, createdAt = current.createdAt)
        return repo.save(toSave)
    }

    @Transactional
    override fun delete(id: Long) = repo.deleteById(id)

    override fun get(id: Long): Vehicle =
        repo.findById(id)

    override fun listAll(): List<Vehicle> = repo.findAll()

    override fun listAvailable(): List<Vehicle> = repo.findByStatus(VehicleStatus.AVAILABLE)

    override fun listSold(): List<Vehicle> = repo.findByStatus(VehicleStatus.SOLD)
}
