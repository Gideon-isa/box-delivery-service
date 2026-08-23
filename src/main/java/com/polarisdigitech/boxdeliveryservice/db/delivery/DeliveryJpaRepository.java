package com.polarisdigitech.boxdeliveryservice.db.delivery;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DeliveryJpaRepository extends JpaRepository<DeliveryJpaEntity, UUID> {
    @Query(name = "Delivery.findByBoxId")
    List<DeliveryJpaEntity> findByBoxId(@Param("boxId") UUID boxId);

    @Query(name = "Delivery.findActive")
    List<DeliveryJpaEntity> findActive();

    @Query(name = "Delivery.findDeliveryDistance")
    Optional<Double> findDeliveryRemoteDistance(@Param("id") UUID id);
}
