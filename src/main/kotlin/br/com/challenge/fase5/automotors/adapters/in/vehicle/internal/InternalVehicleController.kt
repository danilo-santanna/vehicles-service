package br.com.challenge.fase5.automotors.adapters.`in`.vehicle.internal

import br.com.challenge.fase5.automotors.core.domain.vehicle.Vehicle
import br.com.challenge.fase5.automotors.core.domain.vehicle.VehicleStatus
import br.com.challenge.fase5.automotors.core.port.`in`.vehicle.ManageVehicleUseCase
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/internal/vehicles")
class InternalVehicleController(
    private val useCase: ManageVehicleUseCase
) {
    @GetMapping fun list(): List<Vehicle> = useCase.listAll()
    @GetMapping("/{id}") fun get(@PathVariable id: Long): Vehicle = useCase.get(id)
    @GetMapping("/status/{status}") fun byStatus(@PathVariable status: VehicleStatus): List<Vehicle> = useCase.listAll().filter { it.status == status }
    @PostMapping("/{id}") fun save(@PathVariable id: Long, @RequestBody v: Vehicle): Vehicle = useCase.update(id, v)
}
