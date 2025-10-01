package br.com.challenge.fase5.automotors.adapters.out.persistence.vehicle

import br.com.challenge.fase5.automotors.core.domain.vehicle.Vehicle
import br.com.challenge.fase5.automotors.core.domain.vehicle.VehicleStatus
import br.com.challenge.fase5.automotors.core.port.out.vehicle.VehicleRepositoryPort
import org.springframework.stereotype.Component

@Component
class VehicleJpaAdapter(
    private val repo: VehicleJpaRepository
) : VehicleRepositoryPort {

    override fun save(vehicle: Vehicle): Vehicle =
        VehicleMapper.toDomain(repo.save(VehicleMapper.toEntity(vehicle)))

    override fun findById(id: Long): Vehicle =
        repo.findById(id).map(VehicleMapper::toDomain).orElse(null)

    override fun findAll(): List<Vehicle> =
        repo.findAll().map(VehicleMapper::toDomain)

    override fun deleteById(id: Long) = repo.deleteById(id)

    override fun findByStatus(status: VehicleStatus): List<Vehicle> =
        repo.findByStatus(status).map(VehicleMapper::toDomain)
}
