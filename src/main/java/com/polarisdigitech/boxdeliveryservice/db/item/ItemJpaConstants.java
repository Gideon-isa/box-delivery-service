package com.polarisdigitech.boxdeliveryservice.db.item;

public class ItemJpaConstants {
    public static final String ENTITY_NAME = "ItemEntity";
    public static final String TABLE_NAME = "items";

    public static final String FIND_BY_BOX_ID = "ItemEntity.findByBoxId";
    public static final String FIND_BY_BOX_ID_QUERY = "SELECT i FROM ItemEntity i WHERE i.boxId = :boxId AND i.status = :status ORDER BY i.name";

    public static final String FIND_ALL_BY_IDS = "ItemEntity.findAllByIds";
    public static final String FIND_ALL_BY_IDS_QUERY = "SELECT i FROM ItemEntity i WHERE i.id IN :ids";

    public static final String FIND_BY_ID = "ItemEntity.findById";
    public static final String FIND_BY_ID_QUERY = "SELECT i FROM ItemEntity i WHERE i.id = :id AND i.isDeleted = false";

    public static final String EXISTS_BY_CODE = "ItemEntity.existByCode";
    public static final String EXISTS_BY_CODE_QUERY = "SELECT COUNT(i) > 0 FROM ItemEntity i WHERE i.code = :code AND i.isDeleted = false";

    public static final String DELETE_ITEM_BY_ID = "ItemEntity.deleteItemById";
    public static final String DELETE_ITEM_BY_ID_QUERY = "UPDATE ItemEntity i SET i.isDeleted = true, i.modifiedBy = :modifiedBy WHERE i.id = :id";

    public static final String FIND_ALL_AVAILABLE = "ItemEntity.findAllAvailable";
    public static final String FIND_ALL_AVAILABLE_QUERY = "SELECT i FROM ItemEntity i WHERE i.isDeleted = false AND i.status = :status";

    // Columns
    public static final String ITEM_NAME_COLUMN_NAME = "name";
    public static final String WEIGHT_GRAMS_COLUMN_NAME = "weight_grams";
    public static final String ITEM_CODE_COLUMN_NAME = "code";
    public static final String ITEM_STATUS_COLUMN_NAME = "status";
    public static final String BOX_ID_COLUMN_NAME = "box_id";
    public static final String IS_DELETED_COLUMN_NAME = "is_deleted";
    public static final String CREATED_AT_COLUMN_NAME = "created_at";
    public static final String CREATED_BY_COLUMN_NAME = "created_by";
    public static final String MODIFIED_AT_COLUMN_NAME = "modified_at";
    public static final String MODIFIED_BY_COLUMN_NAME = "modified_by";
}
