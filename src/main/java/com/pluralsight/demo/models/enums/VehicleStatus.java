package com.pluralsight.demo.models.enums;

public enum VehicleStatus {
    AVAILABLE("Available"),
    SOLD("Sold"),
    LEASED("Leased");

    private final String displayName;

    VehicleStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
