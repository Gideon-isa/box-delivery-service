package com.polarisdigitech.boxdeliveryservice.db.box;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;


/**
 * JPA persistence model mirroring the pure Box aggregate root.
 * Box holds no relationship to items
 */
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity(name = BoxJpaConstants.ENTITY_NAME)
@Table(name = BoxJpaConstants.TABLE_NAME)
@NamedQueries({
        @NamedQuery(
                name = BoxJpaConstants.FIND_BY_TX_REF,
                query = BoxJpaConstants.FIND_BY_TX_REF_QUERY),
        @NamedQuery(
                name = BoxJpaConstants.EXISTS_BY_TX_REF,
                query = BoxJpaConstants.EXISTS_BY_TX_REF_QUERY
        ),
        @NamedQuery(
                name = BoxJpaConstants.FIND_AVAILABLE_FOR_LOADING,
                query = BoxJpaConstants.FIND_AVAILABLE_FOR_LOADING_QUERY
        )
})
public class BoxJpaEntity {
    @Id
    private UUID id;

    @Column(name = BoxJpaConstants.TX_REF_COLUMN_NAME, nullable = false, unique = true, length = 20)
    private String txRef;

    @Column(name = BoxJpaConstants.WEIGHT_LIMIT_COLUMN_NAME, nullable = false)
    private double weightLimit;

    @Setter
    @Column(name = BoxJpaConstants.BATTERY_LEVEL_COLUMN_NAME, nullable = false)
    private double batteryLevel;

    @Setter
    @Enumerated(EnumType.STRING)
    @Column(name = BoxJpaConstants.BOX_STATE_COLUMN_NAME, nullable = false, length = 20)
    private BoxStateJpa state;

    @Setter
    @Column(name = BoxJpaConstants.BOX_TOTAL_WEIGHT_COLUMN_NAME, nullable = false)
    private double totalBoxWeight;

    @Setter
    @Column(name = BoxJpaConstants.IS_DELETED_COLUMN_NAME, nullable = false)
    private boolean isDeleted;

    @Column(name =  BoxJpaConstants.CREATED_AT_COLUMN_NAME, nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = BoxJpaConstants.CREATED_BY_COLUMN_NAME, nullable = false, updatable = false)
    private UUID createdBy;

    @Setter
    @Column(name = BoxJpaConstants.MODIFIED_AT_COLUMN_NAME)
    private Instant modifiedAt;

    @Setter
    @Column(name = BoxJpaConstants.MODIFIED_BY_COLUMN_NAME)
    private UUID modifiedBy;

    @Version
    private long version;

    public BoxJpaEntity(UUID id, String txRef, double weightLimitGrams, double weight, double batteryLevel,
                        BoxStateJpa state, Instant createdAt, UUID createdBy) {
        this.id = id;
        this.txRef = txRef;
        this.weightLimit = weightLimitGrams;
        this.totalBoxWeight = weight;
        this.batteryLevel = batteryLevel;
        this.state = state;
        this.createdAt = createdAt;
        this.createdBy = createdBy;
    }

    public BoxJpaEntity(UUID id, String txRef, double weightLimitGrams, double batteryLevel,
                        BoxStateJpa state, double totalItemsWeight, boolean isDeleted,
                        Instant createdAt, UUID createdBy, Instant modifiedAt, UUID modifiedBy) {
        this.id = id;
        this.txRef = txRef;
        this.weightLimit = weightLimitGrams;
        this.batteryLevel = batteryLevel;
        this.state = state;
        this.totalBoxWeight = totalItemsWeight;
        this.isDeleted = isDeleted;
        this.createdAt = createdAt;
        this.createdBy = createdBy;
        this.modifiedAt = modifiedAt;
        this.modifiedBy = modifiedBy;
    }
}
