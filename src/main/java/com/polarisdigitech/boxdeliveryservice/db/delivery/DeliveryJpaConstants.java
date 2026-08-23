package com.polarisdigitech.boxdeliveryservice.db.delivery;

public class DeliveryJpaConstants {
    public static final String ENTITY_NAME = "Delivery";
    public static final String TABLE_NAME = "deliveries";

    public static final String FIND_BY_BOX_ID = "Delivery.findByBoxId";
    public static final String FIND_BY_BOX_ID_QUERY = "SELECT d FROM Delivery d WHERE d.boxId = :boxId AND d.isDeleted = false";

    public static final String FIND_ACTIVE = "Delivery.findActive";
    public static final String FIND_ACTIVE_QUERY = "SELECT d FROM Delivery d WHERE d.isDelivered = false AND d.isReturned = false AND d.isDeleted = false";

    public static final String FIND_DELIVERY_DISTANCE = "Delivery.findDeliveryDistance";
    public static final String FIND_DELIVERY_DISTANCE_QUERY = "SELECT d.destinationDistance FROM Delivery d WHERE d.id = :id";

    // Columns
    public static final String DESTINATION_COLUMN_NAME = "destination_name";
    public static final String DISPATCHED_LOCATION_LATITUDE_COLUMN_NAME = "dispatched_location_latitude";
    public static final String DISPATCHED_LOCATION_LONGITUDE_COLUMN_NAME = "dispatched_location_longitude";
    public static final String DESTINATION_LATITUDE_COLUMN_NAME = "destination_latitude";
    public static final String DESTINATION_LONGITUDE_COLUMN_NAME = "destination_longitude";
    public static final String DESTINATION_DISTANCE_COLUMN_NAME = "destination_distance";
    public static final String BOX_SET_SPEED_COLUMN_NAME = "box_set_speed";
    public static final String BOX_ID_COLUMN_NAME = "box_id";
    public static final String DELIVERY_ITEMS_COLUMN_NAME = "delivery_items";
    public static final String DELIVERY_JOIN_DELIVERY_ID = "delivery_id";
    public static final String ITEM_ID_COLUMN_NAME = "item_id";
    public static final String START_TIME_COLUMN_NAME = "start_time";
    public static final String ESTIMATED_ARRIVAL_TIME_COLUMN_NAME = "estimated_arrival_time";
    public static final String ARRIVAL_TIME_COLUMN_NAME = "arrival_time";
    public static final String IS_DELIVERED_COLUMN_NAME = "is_delivered";
    public static final String IS_RETURNED_COLUMN_NAME = "is_returned";
    public static final String IS_DELETED_COLUMN_NAME = "is_deleted";
    public static final String CREATED_AT_COLUMN_NAME = "created_at";
    public static final String CREATED_BY_COLUMN_NAME = "created_by";
    public static final String MODIFIED_AT_COLUMN_NAME = "modified_at";
    public static final String MODIFIED_BY_COLUMN_NAME = "modified_by";
}
