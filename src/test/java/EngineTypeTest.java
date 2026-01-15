import org.example.car.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

class EngineTypeTest {
    @Test
    @DisplayName("I4 engine properties")
    void testI4Engine() {
        EngineType engine = EngineType.I4;
        
        assertEquals("4-Cylinder (I4)", engine.getDisplayName());
        assertEquals("Economical and efficient", engine.getDescription());
        assertEquals(0, engine.getAdditionalCost());
        assertEquals("4-Cylinder (I4)", engine.toString());
    }
    
    @Test
    @DisplayName("V6 engine properties")
    void testV6Engine() {
        EngineType engine = EngineType.V6;
        
        assertEquals("V6 Engine", engine.getDisplayName());
        assertEquals("Balanced power and efficiency", engine.getDescription());
        assertEquals(2500, engine.getAdditionalCost());
    }
    
    @Test
    @DisplayName("V8 engine properties")
    void testV8Engine() {
        EngineType engine = EngineType.V8;
        
        assertEquals("V8 Engine", engine.getDisplayName());
        assertEquals("Maximum power and performance", engine.getDescription());
        assertEquals(5000, engine.getAdditionalCost());
    }
    
    @Test
    @DisplayName("Hybrid engine properties")
    void testHybridEngine() {
        EngineType engine = EngineType.HYBRID;
        
        assertEquals("Hybrid", engine.getDisplayName());
        assertEquals("Eco-friendly with electric assist", engine.getDescription());
        assertEquals(3500, engine.getAdditionalCost());
    }
    
    @Test
    @DisplayName("Electric engine properties")
    void testElectricEngine() {
        EngineType engine = EngineType.ELECTRIC;
        
        assertEquals("Full Electric", engine.getDisplayName());
        assertEquals("Zero emissions", engine.getDescription());
        assertEquals(8000, engine.getAdditionalCost());
    }
    
    @Test
    @DisplayName("All engine types exist")
    void testAllEngineTypesExist() {
        EngineType[] types = EngineType.values();
        
        assertEquals(5, types.length);
    }
}
