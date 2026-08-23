package com.polarisdigitech.boxdeliveryservice.db.box;

public class BoxJpaConstants {
    public static final String ENTITY_NAME = "Box";
    public static final String TABLE_NAME = "boxes";

    public static final String FIND_BY_TX_REF = "Box.findByTxRef";
    public static final String FIND_BY_TX_REF_QUERY = "SELECT b FROM Box b WHERE b.txRef = :txRef";

    public static final String EXISTS_BY_TX_REF = "Box.existsByTxRef";
    public static final String EXISTS_BY_TX_REF_QUERY = "SELECT COUNT(b) > 0 FROM Box b WHERE b.txRef = :txRef";

    public static final String FIND_AVAILABLE_FOR_LOADING = "Box.findAvailableForLoading";
    public static final String FIND_AVAILABLE_FOR_LOADING_QUERY = "SELECT b FROM Box b WHERE b.state = IDLE AND b.batteryLevel >= 25";

    // Columns
    public static final String TX_REF_COLUMN_NAME = "tx_ref";
    public static final String WEIGHT_LIMIT_COLUMN_NAME = "weight_limit";
    public static final String BATTERY_LEVEL_COLUMN_NAME = "battery_level";
    public static final String BOX_STATE_COLUMN_NAME = "state";
    public static final String BOX_TOTAL_WEIGHT_COLUMN_NAME = "total_box_weight";
    public static final String IS_DELETED_COLUMN_NAME = "is_deleted";
    public static final String CREATED_AT_COLUMN_NAME = "created_at";
    public static final String CREATED_BY_COLUMN_NAME = "created_by";
    public static final String MODIFIED_AT_COLUMN_NAME = "modified_at";
    public static final String MODIFIED_BY_COLUMN_NAME = "modified_by";


}
