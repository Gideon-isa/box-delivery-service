package com.polarisdigitech.boxdeliveryservice.db.item;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity(name = ItemJpaConstants.ENTITY_NAME)
@Table(name = ItemJpaConstants.TABLE_NAME)
@NamedQueries({
        @NamedQuery(
                name = ItemJpaConstants.FIND_BY_BOX_ID,
                query = ItemJpaConstants.FIND_BY_BOX_ID_QUERY),
        @NamedQuery(
                name = ItemJpaConstants.FIND_ALL_BY_IDS,
                query = ItemJpaConstants.FIND_ALL_BY_IDS_QUERY),
        @NamedQuery(
                name = ItemJpaConstants.FIND_BY_ID,
                query = ItemJpaConstants.FIND_BY_ID_QUERY),

        @NamedQuery(
                name = ItemJpaConstants.EXISTS_BY_CODE,
                query = ItemJpaConstants.EXISTS_BY_CODE_QUERY),

        @NamedQuery(
                name = ItemJpaConstants.DELETE_ITEM_BY_ID,
                query = ItemJpaConstants.DELETE_ITEM_BY_ID_QUERY),

        @NamedQuery(
                name = ItemJpaConstants.FIND_ALL_AVAILABLE,
                query = ItemJpaConstants.FIND_ALL_AVAILABLE_QUERY)
})
public class ItemJpaEntity {

    @Id
    private UUID id;

    @Column(name = ItemJpaConstants.ITEM_NAME_COLUMN_NAME, nullable = false, length = 100)
    private String name;

    @Column(name = ItemJpaConstants.WEIGHT_GRAMS_COLUMN_NAME, nullable = false)
    private double weightGrams;

    @Column(name = ItemJpaConstants.ITEM_CODE_COLUMN_NAME, nullable = false, length = 50)
    private String code;

    @Setter
    @Enumerated(EnumType.STRING)
    @Column(name = ItemJpaConstants.ITEM_STATUS_COLUMN_NAME, nullable = false, length = 20)
    private ItemStatusJpa status;

    @Setter
    @Column(name = ItemJpaConstants.BOX_ID_COLUMN_NAME, nullable = true)
    private UUID boxId;

    @Setter
    @Column(name = ItemJpaConstants.IS_DELETED_COLUMN_NAME, nullable = false)
    private boolean isDeleted;

    @Column(name = ItemJpaConstants.CREATED_AT_COLUMN_NAME, nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = ItemJpaConstants.CREATED_BY_COLUMN_NAME, nullable = false, updatable = false)
    private UUID createdBy;

    @Setter
    @Column(name = ItemJpaConstants.MODIFIED_AT_COLUMN_NAME)
    private Instant modifiedAt;

    @Setter
    @Column(name = ItemJpaConstants.MODIFIED_BY_COLUMN_NAME)
    private UUID modifiedBy;

    @Version
    private long version;

    public ItemJpaEntity(UUID id,
                         String name,
                         double weightGrams,
                         String code,
                         ItemStatusJpa status,
                         Instant createdAt,
                         UUID createdBy) {
        this.id = id;
        this.name = name;
        this.weightGrams = weightGrams;
        this.code = code;
        this.status = status;
        this.createdAt = createdAt;
        this.createdBy = createdBy;
    }


    public ItemJpaEntity(UUID id,
                         String name,
                         double weightGrams,
                         String code,
                         ItemStatusJpa status,
                         UUID boxId,
                         boolean isDeleted,
                         Instant createdAt,
                         UUID createdBy,
                         Instant modifiedAt,
                         UUID modifiedBy) {
        this.id = id;
        this.name = name;
        this.weightGrams = weightGrams;
        this.code = code;
        this.status = status;
        this.boxId = boxId;
        this.isDeleted = isDeleted;
        this.createdAt = createdAt;
        this.createdBy = createdBy;
        this.modifiedAt = modifiedAt;
        this.modifiedBy = modifiedBy;
    }

}
