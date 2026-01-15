package org.example.car;

public enum TransmissionType {
    MANUAL("Manual", "6-speed manual transmission", 0),
    AUTOMATIC("Automatic", "8-speed automatic transmission", 1500),
    CVT("CVT", "Continuously variable transmission", 1200),
    DUAL_CLUTCH("Dual-Clutch", "7-speed dual-clutch automatic", 2500);

    private final String displayName;
    private final String description;
    private final double additionalCost;

    TransmissionType(String displayName, String description, double additionalCost) {
        this.displayName = displayName;
        this.description = description;
        this.additionalCost = additionalCost;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }

    public double getAdditionalCost() {
        return additionalCost;
    }

    @Override
    public String toString() {
        return displayName;
    }
}