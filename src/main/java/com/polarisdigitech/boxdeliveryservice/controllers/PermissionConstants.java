package com.polarisdigitech.boxdeliveryservice.controllers;

public class PermissionConstants {
    // BOX Controller
    public static final String BOX_LOAD = "hasAuthority('PERMISSION_BOX_LOAD')";
    public static final String BOX_CREATE = "hasAuthority('PERMISSION_BOX_CREATE')";
    public static final String BOX_READ = "hasAuthority('PERMISSION_BOX_READ')";
    public static final String BOX_RETURN = "hasAuthority('PERMISSION_BOX_RETURN')";
    public static final String BOX_RETURNED = "hasAuthority('PERMISSION_BOX_RETURNED')";

    // Item Controller
    public static final String ITEM_CREATE = "hasAuthority('PERMISSION_ITEM_CREATE')";
    public static final String ITEM_READ = "hasAuthority('PERMISSION_ITEM_READ')";
    public static final String ITEM_DELETE = "hasAuthority('PERMISSION_ITEM_DELETE')";

    // Delivery
    public static final String DELIVERY_BOX_DISPATCH = "hasAuthority('PERMISSION_BOX_DISPATCH')";
    public static final String DELIVERY_READ = "hasAuthority('PERMISSION_DELIVERY_READ')";
    public static final String DELIVERY_DELIVERED = "hasAuthority('PERMISSION_DELIVERY_DELIVERED')";
    public static final String DELIVERY_ESTIMATE = "hasAuthority('PERMISSION_DELIVERY_ESTIMATE')";

}
