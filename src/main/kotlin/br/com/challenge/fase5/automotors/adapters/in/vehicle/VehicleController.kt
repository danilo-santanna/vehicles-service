package br.com.challenge.fase5.automotors.adapters.`in`.vehicle

import br.com.challenge.fase5.automotors.adapters.`in`.vehicle.dto.*
import br.com.challenge.fase5.automotors.core.domain.vehicle.Vehicle
import br.com.challenge.fase5.automotors.core.port.`in`.vehicle.ManageVehicleUseCase
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/vehicles")
class VehicleController(
    private val useCase: ManageVehicleUseCase
) {
    @PostMapping
    fun create(@Valid @RequestBody req: CreateVehicleRequest) =
        VehicleResponse.fromDomain(
            useCase.create(req.toDomain())
        )

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @Valid @RequestBody req: UpdateVehicleRequest) =
        VehicleResponse.fromDomain(
            useCase.update(id, req.toDomain(id))
        )

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long) = useCase.delete(id)

    @GetMapping("/{id}")
    fun get(@PathVariable id: Long) =
        VehicleResponse.fromDomain(useCase.get(id))

    @GetMapping
    fun listAll() = useCase.listAll().map(VehicleResponse::fromDomain)

    @GetMapping("/available")
    fun listAvailable() = useCase.listAvailable().map(VehicleResponse::fromDomain)

    @GetMapping("/sold")
    fun listSold() = useCase.listSold().map(VehicleResponse::fromDomain)
}
