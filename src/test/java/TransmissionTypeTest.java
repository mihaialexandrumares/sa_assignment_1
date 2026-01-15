import org.example.car.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for TransmissionType enum
 */
class TransmissionTypeTest {
    
    @Test
    @DisplayName("Manual transmission properties")
    void testManualTransmission() {
        TransmissionType trans = TransmissionType.MANUAL;
        
        assertEquals("Manual", trans.getDisplayName());
        assertEquals("6-speed manual transmission", trans.getDescription());
        assertEquals(0, trans.getAdditionalCost());
        assertEquals("Manual", trans.toString());
    }
    
    @Test
    @DisplayName("Automatic transmission properties")
    void testAutomaticTransmission() {
        TransmissionType trans = TransmissionType.AUTOMATIC;
        
        assertEquals("Automatic", trans.getDisplayName());
        assertEquals("8-speed automatic transmission", trans.getDescription());
        assertEquals(1500, trans.getAdditionalCost());
    }
    
    @Test
    @DisplayName("CVT transmission properties")
    void testCVTTransmission() {
        TransmissionType trans = TransmissionType.CVT;
        
        assertEquals("CVT", trans.getDisplayName());
        assertEquals("Continuously variable transmission", trans.getDescription());
        assertEquals(1200, trans.getAdditionalCost());
    }
    
    @Test
    @DisplayName("Dual-clutch transmission properties")
    void testDualClutchTransmission() {
        TransmissionType trans = TransmissionType.DUAL_CLUTCH;
        
        assertEquals("Dual-Clutch", trans.getDisplayName());
        assertEquals("7-speed dual-clutch automatic", trans.getDescription());
        assertEquals(2500, trans.getAdditionalCost());
    }
    
    @Test
    @DisplayName("All transmission types exist")
    void testAllTransmissionTypesExist() {
        TransmissionType[] types = TransmissionType.values();
        
        assertEquals(4, types.length);
    }
}
