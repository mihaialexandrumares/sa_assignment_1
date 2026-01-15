package org.example.car;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Car {
    private final String model;
    private final EngineType engineType;
    private final TransmissionType transmission;
    private final boolean leatherSeats;
    private final boolean gps;
    private final boolean soundSystem;
    private final String color;
    private final String rims;
    private final boolean sunroof;
    private final boolean abs;
    private final boolean airbags;
    private final boolean rearCamera;
    private final double basePrice;
    private final double totalPrice;

    private Car(Builder builder) {
        this.model = builder.model;
        this.engineType = builder.engineType;
        this.transmission = builder.transmission;
        this.leatherSeats = builder.leatherSeats;
        this.gps = builder.gps;
        this.soundSystem = builder.soundSystem;
        this.color = builder.color;
        this.rims = builder.rims;
        this.sunroof = builder.sunroof;
        this.abs = builder.abs;
        this.airbags = builder.airbags;
        this.rearCamera = builder.rearCamera;
        this.basePrice = builder.basePrice;
        this.totalPrice = calculateTotalPrice();
    }

    private double calculateTotalPrice() {
        double total = basePrice;

        if (engineType == EngineType.V8)                total += 5000;
        else if (engineType == EngineType.V6)           total += 2500;
        if (transmission == TransmissionType.AUTOMATIC) total += 1500;
        if (leatherSeats)                               total += 2000;
        if (gps)                                        total += 800;
        if (soundSystem)                                total += 1200;
        if (sunroof)                                    total += 1500;
        if (rims != null && rims.contains("Alloy"))     total += 600;
        if (rims != null && rims.contains("Chrome"))    total += 1000;
        if (abs)                                        total += 500;
        if (airbags)                                    total += 400;
        if (rearCamera)                                 total += 700;

        return total;
    }

    public String getModel()                    { return model; }
    public EngineType getEngineType()           { return engineType; }
    public TransmissionType getTransmission()   { return transmission; }
    public boolean hasLeatherSeats()            { return leatherSeats; }
    public boolean hasGps()                     { return gps; }
    public boolean hasSoundSystem()             { return soundSystem; }
    public String getColor()                    { return color; }
    public String getRims()                     { return rims; }
    public boolean hasSunroof()                 { return sunroof; }
    public boolean hasAbs()                     { return abs; }
    public boolean hasAirbags()                 { return airbags; }
    public boolean hasRearCamera()              { return rearCamera; }
    public double getBasePrice()                { return basePrice; }
    public double getTotalPrice()               { return totalPrice; }

    public List<String> getSelectedFeatures() {
        List<String> features = new ArrayList<>();

        if (leatherSeats)   features.add("Leather Seats");
        if (gps)            features.add("GPS Navigation");
        if (soundSystem)    features.add("Premium Sound System");
        if (sunroof)        features.add("Sunroof");
        if (abs)            features.add("ABS Braking");
        if (airbags)        features.add("Airbags");
        if (rearCamera)     features.add("Rear Camera");

        return Collections.unmodifiableList(features);
    }

    public String getOrderSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append("═══════════════════════════════════════════\n");
        sb.append("           CAR ORDER SUMMARY\n");
        sb.append("═══════════════════════════════════════════\n\n");

        sb.append("MODEL: ").append(model).append("\n");
        sb.append("Base Price: $").append(String.format("%,.2f", basePrice)).append("\n\n");

        sb.append("─── ENGINE & TRANSMISSION ───\n");
        sb.append("Engine: ").append(engineType.getDisplayName()).append("\n");
        sb.append("Transmission: ").append(transmission.getDisplayName()).append("\n\n");

        sb.append("─── EXTERIOR ───\n");
        sb.append("Color: ").append(color != null ? color : "Standard").append("\n");
        sb.append("Rims: ").append(rims != null ? rims : "Standard").append("\n");
        sb.append("Sunroof: ").append(sunroof ? "Yes" : "No").append("\n\n");

        sb.append("─── INTERIOR ───\n");
        sb.append("Leather Seats: ").append(leatherSeats ? "Yes" : "No").append("\n");
        sb.append("GPS Navigation: ").append(gps ? "Yes" : "No").append("\n");
        sb.append("Premium Sound: ").append(soundSystem ? "Yes" : "No").append("\n\n");

        sb.append("─── SAFETY ───\n");
        sb.append("ABS: ").append(abs ? "Yes" : "No").append("\n");
        sb.append("Airbags: ").append(airbags ? "Yes" : "No").append("\n");
        sb.append("Rear Camera: ").append(rearCamera ? "Yes" : "No").append("\n\n");

        sb.append("═══════════════════════════════════════════\n");
        sb.append("TOTAL PRICE: $").append(String.format("%,.2f", totalPrice)).append("\n");
        sb.append("═══════════════════════════════════════════\n");

        return sb.toString();
    }

    @Override
    public String toString() {
        return String.format("%s - %s %s - $%,.2f",
                model, engineType.getDisplayName(), transmission.getDisplayName(), totalPrice);
    }

    public static class Builder {
        private final String model;
        private final double basePrice;

        private EngineType engineType = EngineType.I4;
        private TransmissionType transmission = TransmissionType.MANUAL;

        private boolean leatherSeats = false;
        private boolean gps = false;
        private boolean soundSystem = false;

        private String color = "White";
        private String rims = "Standard Steel";
        private boolean sunroof = false;

        private boolean abs = false;
        private boolean airbags = true; // Default safety feature
        private boolean rearCamera = false;

        public Builder(String model, double basePrice) {
            if (model == null || model.trim().isEmpty()) {
                throw new IllegalArgumentException("Model name is required");
            }
            if (basePrice < 0) {
                throw new IllegalArgumentException("Base price cannot be negative");
            }
            this.model = model;
            this.basePrice = basePrice;
        }

        public Builder engineType(EngineType engineType) {
            this.engineType = engineType;
            return this;
        }

        public Builder transmission(TransmissionType transmission) {
            this.transmission = transmission;
            return this;
        }

        public Builder leatherSeats(boolean leatherSeats) {
            this.leatherSeats = leatherSeats;
            return this;
        }

        public Builder gps(boolean gps) {
            this.gps = gps;
            return this;
        }

        public Builder soundSystem(boolean soundSystem) {
            this.soundSystem = soundSystem;
            return this;
        }

        public Builder color(String color) {
            this.color = color;
            return this;
        }

        public Builder rims(String rims) {
            this.rims = rims;
            return this;
        }

        public Builder sunroof(boolean sunroof) {
            this.sunroof = sunroof;
            return this;
        }

        public Builder abs(boolean abs) {
            this.abs = abs;
            return this;
        }

        public Builder airbags(boolean airbags) {
            this.airbags = airbags;
            return this;
        }

        public Builder rearCamera(boolean rearCamera) {
            this.rearCamera = rearCamera;
            return this;
        }

        public Car build() {
            return new Car(this);
        }
    }
}