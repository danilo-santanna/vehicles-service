package br.com.challenge.fase5.automotors.adapters.out.persistence.vehicle

import br.com.challenge.fase5.automotors.core.domain.vehicle.Vehicle
import org.springframework.data.jpa.repository.JpaRepository

import br.com.challenge.fase5.automotors.core.domain.vehicle.VehicleStatus
import jakarta.persistence.LockModeType
import org.springframework.data.jpa.repository.Lock
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import java.util.Optional

interface VehicleJpaRepository : JpaRepository<VehicleEntity, Long> {
    fun findByStatus(status: VehicleStatus): List<VehicleEntity>
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select v from VehicleEntity v where v.id = :id")
    fun findByIdForUpdate(@Param("id") id: Long): Optional<VehicleEntity>
}


