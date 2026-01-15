import org.example.car.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

class CarTest {
    @Test
    @DisplayName("Build car with required parameters only")
    void testBuildMinimalCar() {
        Car car = new Car.Builder("Test Model", 25000).build();
        
        assertNotNull(car);
        assertEquals("Test Model", car.getModel());
        assertEquals(25000, car.getBasePrice());
    }
    
    @Test
    @DisplayName("Build car with all options")
    void testBuildFullyLoadedCar() {
        Car car = new Car.Builder("Luxury Model", 50000)
            .engineType(EngineType.V8)
            .transmission(TransmissionType.AUTOMATIC)
            .color("Red")
            .rims("Chrome 20\"")
            .sunroof(true)
            .leatherSeats(true)
            .gps(true)
            .soundSystem(true)
            .abs(true)
            .airbags(true)
            .rearCamera(true)
            .build();
        
        assertEquals("Luxury Model", car.getModel());
        assertEquals(EngineType.V8, car.getEngineType());
        assertEquals(TransmissionType.AUTOMATIC, car.getTransmission());
        assertEquals("Red", car.getColor());
        assertEquals("Chrome 20\"", car.getRims());
        assertTrue(car.hasSunroof());
        assertTrue(car.hasLeatherSeats());
        assertTrue(car.hasGps());
        assertTrue(car.hasSoundSystem());
        assertTrue(car.hasAbs());
        assertTrue(car.hasAirbags());
        assertTrue(car.hasRearCamera());
    }
    
    @Test
    @DisplayName("Default engine type is I4")
    void testDefaultEngineType() {
        Car car = new Car.Builder("Test", 20000).build();
        assertEquals(EngineType.I4, car.getEngineType());
    }
    
    @Test
    @DisplayName("Default transmission is Manual")
    void testDefaultTransmission() {
        Car car = new Car.Builder("Test", 20000).build();
        assertEquals(TransmissionType.MANUAL, car.getTransmission());
    }
    
    @Test
    @DisplayName("Default color is White")
    void testDefaultColor() {
        Car car = new Car.Builder("Test", 20000).build();
        assertEquals("White", car.getColor());
    }
    
    @Test
    @DisplayName("Default rims are Standard Steel")
    void testDefaultRims() {
        Car car = new Car.Builder("Test", 20000).build();
        assertEquals("Standard Steel", car.getRims());
    }
    
    @Test
    @DisplayName("Total price includes V8 engine upgrade")
    void testV8PriceIncrease() {
        Car baseCar = new Car.Builder("Test", 30000).build();
        Car v8Car = new Car.Builder("Test", 30000)
            .engineType(EngineType.V8)
            .build();
        
        assertEquals(5000, v8Car.getTotalPrice() - baseCar.getTotalPrice());
    }
    
    @Test
    @DisplayName("Total price includes V6 engine upgrade")
    void testV6PriceIncrease() {
        Car baseCar = new Car.Builder("Test", 30000).build();
        Car v6Car = new Car.Builder("Test", 30000)
            .engineType(EngineType.V6)
            .build();
        
        assertEquals(2500, v6Car.getTotalPrice() - baseCar.getTotalPrice());
    }
    
    @Test
    @DisplayName("Total price includes automatic transmission")
    void testAutomaticPriceIncrease() {
        Car baseCar = new Car.Builder("Test", 30000).build();
        Car autoCar = new Car.Builder("Test", 30000)
            .transmission(TransmissionType.AUTOMATIC)
            .build();
        
        assertEquals(1500, autoCar.getTotalPrice() - baseCar.getTotalPrice());
    }
    
    @Test
    @DisplayName("Total price includes leather seats")
    void testLeatherSeatsPriceIncrease() {
        Car baseCar = new Car.Builder("Test", 30000).build();
        Car leatherCar = new Car.Builder("Test", 30000)
            .leatherSeats(true)
            .build();
        
        assertEquals(2000, leatherCar.getTotalPrice() - baseCar.getTotalPrice());
    }
    
    @Test
    @DisplayName("Total price includes GPS")
    void testGpsPriceIncrease() {
        Car baseCar = new Car.Builder("Test", 30000).build();
        Car gpsCar = new Car.Builder("Test", 30000)
            .gps(true)
            .build();
        
        assertEquals(800, gpsCar.getTotalPrice() - baseCar.getTotalPrice());
    }
    
    @Test
    @DisplayName("Total price includes sound system")
    void testSoundSystemPriceIncrease() {
        Car baseCar = new Car.Builder("Test", 30000).build();
        Car soundCar = new Car.Builder("Test", 30000)
            .soundSystem(true)
            .build();
        
        assertEquals(1200, soundCar.getTotalPrice() - baseCar.getTotalPrice());
    }
    
    @Test
    @DisplayName("Total price includes sunroof")
    void testSunroofPriceIncrease() {
        Car baseCar = new Car.Builder("Test", 30000).build();
        Car sunroofCar = new Car.Builder("Test", 30000)
            .sunroof(true)
            .build();
        
        assertEquals(1500, sunroofCar.getTotalPrice() - baseCar.getTotalPrice());
    }
    
    @Test
    @DisplayName("Total price includes alloy rims")
    void testAlloyRimsPriceIncrease() {
        Car baseCar = new Car.Builder("Test", 30000).build();
        Car alloyCar = new Car.Builder("Test", 30000)
            .rims("Alloy 18\"")
            .build();
        
        assertEquals(600, alloyCar.getTotalPrice() - baseCar.getTotalPrice());
    }
    
    @Test
    @DisplayName("Total price includes chrome rims")
    void testChromeRimsPriceIncrease() {
        Car baseCar = new Car.Builder("Test", 30000).build();
        Car chromeCar = new Car.Builder("Test", 30000)
            .rims("Chrome 20\"")
            .build();
        
        assertEquals(1000, chromeCar.getTotalPrice() - baseCar.getTotalPrice());
    }
    
    @Test
    @DisplayName("Total price includes ABS")
    void testAbsPriceIncrease() {
        Car baseCar = new Car.Builder("Test", 30000).build();
        Car absCar = new Car.Builder("Test", 30000)
            .abs(true)
            .build();
        
        assertEquals(500, absCar.getTotalPrice() - baseCar.getTotalPrice());
    }
    
    @Test
    @DisplayName("Total price includes airbags")
    void testAirbagsPriceIncrease() {
        Car baseCar = new Car.Builder("Test", 30000)
            .airbags(false)
            .build();
        Car airbagsCar = new Car.Builder("Test", 30000)
            .airbags(true)
            .build();
        
        assertEquals(400, airbagsCar.getTotalPrice() - baseCar.getTotalPrice());
    }
    
    @Test
    @DisplayName("Total price includes rear camera")
    void testRearCameraPriceIncrease() {
        Car baseCar = new Car.Builder("Test", 30000).build();
        Car cameraCar = new Car.Builder("Test", 30000)
            .rearCamera(true)
            .build();
        
        assertEquals(700, cameraCar.getTotalPrice() - baseCar.getTotalPrice());
    }
    
    @Test
    @DisplayName("Get selected features list")
    void testGetSelectedFeatures() {
        Car car = new Car.Builder("Test", 30000)
            .leatherSeats(true)
            .gps(true)
            .abs(true)
            .build();
        
        List<String> features = car.getSelectedFeatures();
        
        assertEquals(3, features.size());
        assertTrue(features.contains("Leather Seats"));
        assertTrue(features.contains("GPS Navigation"));
        assertTrue(features.contains("ABS Braking"));
    }
    
    @Test
    @DisplayName("Get order summary")
    void testGetOrderSummary() {
        Car car = new Car.Builder("Test Model", 30000)
            .engineType(EngineType.V6)
            .transmission(TransmissionType.AUTOMATIC)
            .color("Blue")
            .build();
        
        String summary = car.getOrderSummary();
        
        assertNotNull(summary);
        assertTrue(summary.contains("Test Model"));
        assertTrue(summary.contains("V6"));
        assertTrue(summary.contains("Automatic"));
        assertTrue(summary.contains("Blue"));
    }
    
    @Test
    @DisplayName("ToString contains model and price")
    void testToString() {
        Car car = new Car.Builder("Test Model", 30000).build();
        
        String str = car.toString();
        
        assertTrue(str.contains("Test Model"));
        assertTrue(str.contains("4-Cylinder"));
    }
    
    @Test
    @DisplayName("Builder throws exception for null model")
    void testBuilderNullModel() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Car.Builder(null, 20000);
        });
    }
    
    @Test
    @DisplayName("Builder throws exception for empty model")
    void testBuilderEmptyModel() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Car.Builder("", 20000);
        });
    }
    
    @Test
    @DisplayName("Builder throws exception for negative price")
    void testBuilderNegativePrice() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Car.Builder("Test", -1000);
        });
    }
    
    @Test
    @DisplayName("Builder fluent API returns builder")
    void testBuilderFluentApi() {
        Car.Builder builder = new Car.Builder("Test", 20000);
        
        assertSame(builder, builder.engineType(EngineType.V6));
        assertSame(builder, builder.transmission(TransmissionType.AUTOMATIC));
        assertSame(builder, builder.color("Red"));
        assertSame(builder, builder.rims("Alloy"));
        assertSame(builder, builder.sunroof(true));
        assertSame(builder, builder.leatherSeats(true));
        assertSame(builder, builder.gps(true));
        assertSame(builder, builder.soundSystem(true));
        assertSame(builder, builder.abs(true));
        assertSame(builder, builder.airbags(true));
        assertSame(builder, builder.rearCamera(true));
    }
}
