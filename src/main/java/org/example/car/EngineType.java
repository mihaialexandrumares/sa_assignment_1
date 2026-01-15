package org.example.car;

public enum EngineType {
    I4("4-Cylinder (I4)", "Economical and efficient", 0),
    V6("V6 Engine", "Balanced power and efficiency", 2500),
    V8("V8 Engine", "Maximum power and performance", 5000),
    HYBRID("Hybrid", "Eco-friendly with electric assist", 3500),
    ELECTRIC("Full Electric", "Zero emissions", 8000);

    private final String displayName;
    private final String description;
    private final double additionalCost;

    EngineType(String displayName, String description, double additionalCost) {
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