package br.com.challenge.fase5.automotors.adapters.out.persistence.vehicle

import br.com.challenge.fase5.automotors.core.domain.vehicle.BodyType
import br.com.challenge.fase5.automotors.core.domain.vehicle.Fuel
import br.com.challenge.fase5.automotors.core.domain.vehicle.Transmission
import br.com.challenge.fase5.automotors.core.domain.vehicle.VehicleStatus
import jakarta.persistence.*
import java.math.BigDecimal
import java.time.Instant

@Entity
@Table(name = "vehicles")
data class VehicleEntity(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    val brand: String,
    val model: String,
    val year: Int,
    val color: String,
    val price: BigDecimal,
    val odometerKm: Int,

    @Enumerated(EnumType.STRING)
    @Column(length = 16)
    val fuel: Fuel,

    @Enumerated(EnumType.STRING)
    @Column(length = 16)
    val transmission: Transmission,

    @Enumerated(EnumType.STRING)
    @Column(length = 16, name = "body_type")
    val bodyType: BodyType,

    val plate: String,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 12)
    var status: VehicleStatus = VehicleStatus.AVAILABLE,

    @Column(name = "reserved_until")
    var reservedUntil: Instant? = null,

    @Column(name = "reserved_by_order_id")
    var reservedByOrderId: Long? = null,

    val createdAt: Instant? = Instant.now(),
    val updatedAt: Instant? = Instant.now()
)
