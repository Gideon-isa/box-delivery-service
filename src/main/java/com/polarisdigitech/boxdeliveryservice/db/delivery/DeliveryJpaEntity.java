package com.polarisdigitech.boxdeliveryservice.db.delivery;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Entity(name = DeliveryJpaConstants.ENTITY_NAME)
@Table(name = DeliveryJpaConstants.TABLE_NAME)
@NamedQueries({
        @NamedQuery(
                name = DeliveryJpaConstants.FIND_BY_BOX_ID,
                query = DeliveryJpaConstants.FIND_BY_BOX_ID_QUERY
        ),

        @NamedQuery(
                name = DeliveryJpaConstants.FIND_ACTIVE,
                query = DeliveryJpaConstants.FIND_ACTIVE_QUERY
        ),

        @NamedQuery(
                name = DeliveryJpaConstants.FIND_DELIVERY_DISTANCE,
                query = DeliveryJpaConstants.FIND_DELIVERY_DISTANCE_QUERY
        )
})
public class DeliveryJpaEntity {

    @Id
    private UUID id;

    @Column(name = DeliveryJpaConstants.DESTINATION_COLUMN_NAME, nullable = false)
    private String destinationName;

    @Column(name = DeliveryJpaConstants.DISPATCHED_LOCATION_LATITUDE_COLUMN_NAME, nullable = false)
    private double dispatchedLocationLatitude;

    @Column(name = DeliveryJpaConstants.DISPATCHED_LOCATION_LONGITUDE_COLUMN_NAME, nullable = false)
    private double dispatchedLocationLongitude;

    @Column(name = DeliveryJpaConstants.DESTINATION_LATITUDE_COLUMN_NAME, nullable = false)
    private double destinationLatitude;

    @Column(name = DeliveryJpaConstants.DESTINATION_LONGITUDE_COLUMN_NAME, nullable = false)
    private double destinationLongitude;

    @Column(name = DeliveryJpaConstants.DESTINATION_DISTANCE_COLUMN_NAME, nullable = false)
    private double destinationDistance;

    @Column(name = DeliveryJpaConstants.BOX_SET_SPEED_COLUMN_NAME, nullable = false)
    private double boxSetSpeed;

    @Column(name = DeliveryJpaConstants.BOX_ID_COLUMN_NAME, nullable = false)
    private UUID boxId;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = DeliveryJpaConstants.DELIVERY_ITEMS_COLUMN_NAME, joinColumns = @JoinColumn(name = DeliveryJpaConstants.DELIVERY_JOIN_DELIVERY_ID))
    @Column(name = DeliveryJpaConstants.ITEM_ID_COLUMN_NAME, nullable = false)
    private List<UUID> itemIds;

    @Column(name = DeliveryJpaConstants.START_TIME_COLUMN_NAME, nullable = false)
    private Instant startTime;

    @Column(name = DeliveryJpaConstants.ESTIMATED_ARRIVAL_TIME_COLUMN_NAME, nullable = false)
    private Instant estimatedArrivalTime;

    @Setter
    @Column(name = DeliveryJpaConstants.ARRIVAL_TIME_COLUMN_NAME)
    private Instant arrivalTime;


    @Setter
    @Column(name = DeliveryJpaConstants.IS_DELIVERED_COLUMN_NAME, nullable = false)
    private boolean isDelivered;

    @Setter
    @Column(name = DeliveryJpaConstants.IS_RETURNED_COLUMN_NAME, nullable = false)
    private boolean isReturned;

    @Setter
    @Column(name = DeliveryJpaConstants.IS_DELETED_COLUMN_NAME, nullable = false)
    private boolean isDeleted;

    @Column(name = DeliveryJpaConstants.CREATED_AT_COLUMN_NAME, nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = DeliveryJpaConstants.CREATED_BY_COLUMN_NAME, nullable = false, updatable = false)
    private UUID createdBy;

    @Setter
    @Column(name = DeliveryJpaConstants.MODIFIED_AT_COLUMN_NAME)
    private Instant modifiedAt;

    @Setter
    @Column(name = DeliveryJpaConstants.MODIFIED_BY_COLUMN_NAME)
    private UUID modifiedBy;

    @Version
    private long version;
}
