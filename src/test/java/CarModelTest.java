import org.example.car.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

class CarModelTest {
    @Test
    @DisplayName("Economy Sedan properties")
    void testEconomySedan() {
        CarModel model = CarModel.SEDAN_BASIC;
        
        assertEquals("Economy Sedan", model.getDisplayName());
        assertEquals(22000, model.getBasePrice());
        assertTrue(model.toString().contains("Economy Sedan"));
        assertTrue(model.toString().contains("22,000"));
    }
    
    @Test
    @DisplayName("Luxury Sedan properties")
    void testLuxurySedan() {
        CarModel model = CarModel.SEDAN_LUXURY;
        
        assertEquals("Luxury Sedan", model.getDisplayName());
        assertEquals(45000, model.getBasePrice());
    }
    
    @Test
    @DisplayName("Sports Car properties")
    void testSportsCar() {
        CarModel model = CarModel.SPORTS_CAR;
        
        assertEquals("Sports Car", model.getDisplayName());
        assertEquals(65000, model.getBasePrice());
    }
    
    @Test
    @DisplayName("Electric Vehicle properties")
    void testElectricVehicle() {
        CarModel model = CarModel.ELECTRIC_VEHICLE;
        
        assertEquals("Electric Vehicle", model.getDisplayName());
        assertEquals(48000, model.getBasePrice());
        assertTrue(model.isEngineAvailable(EngineType.ELECTRIC));
        assertFalse(model.isEngineAvailable(EngineType.V8));
    }
    
    @Test
    @DisplayName("Economy Sedan available engines")
    void testEconomySedanEngines() {
        CarModel model = CarModel.SEDAN_BASIC;
        
        assertTrue(model.isEngineAvailable(EngineType.I4));
        assertTrue(model.isEngineAvailable(EngineType.HYBRID));
        assertFalse(model.isEngineAvailable(EngineType.V8));
        assertFalse(model.isEngineAvailable(EngineType.ELECTRIC));
    }
    
    @Test
    @DisplayName("Luxury Sedan available engines")
    void testLuxurySedanEngines() {
        CarModel model = CarModel.SEDAN_LUXURY;
        
        assertTrue(model.isEngineAvailable(EngineType.I4));
        assertTrue(model.isEngineAvailable(EngineType.V6));
        assertTrue(model.isEngineAvailable(EngineType.V8));
        assertTrue(model.isEngineAvailable(EngineType.HYBRID));
    }
    
    @Test
    @DisplayName("Sports Car available transmissions")
    void testSportsCarTransmissions() {
        CarModel model = CarModel.SPORTS_CAR;
        
        assertTrue(model.isTransmissionAvailable(TransmissionType.MANUAL));
        assertTrue(model.isTransmissionAvailable(TransmissionType.DUAL_CLUTCH));
        assertFalse(model.isTransmissionAvailable(TransmissionType.CVT));
    }
    
    @Test
    @DisplayName("Electric Vehicle available transmissions")
    void testElectricVehicleTransmissions() {
        CarModel model = CarModel.ELECTRIC_VEHICLE;
        
        assertTrue(model.isTransmissionAvailable(TransmissionType.AUTOMATIC));
        assertFalse(model.isTransmissionAvailable(TransmissionType.MANUAL));
    }
    
    @Test
    @DisplayName("Get available engines list")
    void testGetAvailableEngines() {
        CarModel model = CarModel.SUV_PREMIUM;
        
        var engines = model.getAvailableEngines();
        
        assertNotNull(engines);
        assertEquals(4, engines.size());
        assertTrue(engines.contains(EngineType.V6));
        assertTrue(engines.contains(EngineType.V8));
    }
    
    @Test
    @DisplayName("Get available transmissions list")
    void testGetAvailableTransmissions() {
        CarModel model = CarModel.COMPACT;
        
        var transmissions = model.getAvailableTransmissions();
        
        assertNotNull(transmissions);
        assertEquals(2, transmissions.size());
    }
    
    @Test
    @DisplayName("All car models exist")
    void testAllCarModelsExist() {
        CarModel[] models = CarModel.values();
        
        assertEquals(7, models.length);
    }
}
