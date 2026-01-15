package org.example.car;

import java.util.Arrays;
import java.util.List;

public enum CarModel {
    SEDAN_BASIC("Economy Sedan", 22000,
            Arrays.asList(EngineType.I4, EngineType.HYBRID),
            Arrays.asList(TransmissionType.MANUAL, TransmissionType.AUTOMATIC, TransmissionType.CVT)),

    SEDAN_LUXURY("Luxury Sedan", 45000,
            Arrays.asList(EngineType.I4, EngineType.V6, EngineType.V8, EngineType.HYBRID),
            Arrays.asList(TransmissionType.AUTOMATIC, TransmissionType.DUAL_CLUTCH)),

    SUV_STANDARD("Standard SUV", 35000,
            Arrays.asList(EngineType.I4, EngineType.V6, EngineType.HYBRID),
            Arrays.asList(TransmissionType.MANUAL, TransmissionType.AUTOMATIC)),

    SUV_PREMIUM("Premium SUV", 55000,
            Arrays.asList(EngineType.V6, EngineType.V8, EngineType.HYBRID, EngineType.ELECTRIC),
            Arrays.asList(TransmissionType.AUTOMATIC, TransmissionType.DUAL_CLUTCH)),

    SPORTS_CAR("Sports Car", 65000,
            Arrays.asList(EngineType.V6, EngineType.V8),
            Arrays.asList(TransmissionType.MANUAL, TransmissionType.DUAL_CLUTCH)),

    ELECTRIC_VEHICLE("Electric Vehicle", 48000,
            Arrays.asList(EngineType.ELECTRIC),
            Arrays.asList(TransmissionType.AUTOMATIC)),

    COMPACT("Compact Car", 18000,
            Arrays.asList(EngineType.I4, EngineType.HYBRID),
            Arrays.asList(TransmissionType.MANUAL, TransmissionType.CVT));

    private final String displayName;
    private final double basePrice;
    private final List<EngineType> availableEngines;
    private final List<TransmissionType> availableTransmissions;

    CarModel(String displayName, double basePrice,
             List<EngineType> availableEngines,
             List<TransmissionType> availableTransmissions) {
        this.displayName = displayName;
        this.basePrice = basePrice;
        this.availableEngines = availableEngines;
        this.availableTransmissions = availableTransmissions;
    }

    public String getDisplayName() {
        return displayName;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public List<EngineType> getAvailableEngines() {
        return availableEngines;
    }

    public List<TransmissionType> getAvailableTransmissions() {
        return availableTransmissions;
    }

    public boolean isEngineAvailable(EngineType engine) {
        return availableEngines.contains(engine);
    }

    public boolean isTransmissionAvailable(TransmissionType transmission) {
        return availableTransmissions.contains(transmission);
    }

    @Override
    public String toString() {
        return String.format("%s - $%,.0f", displayName, basePrice);
    }
}