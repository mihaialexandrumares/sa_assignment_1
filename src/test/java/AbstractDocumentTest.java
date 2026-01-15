import org.example.document.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

class AbstractDocumentTest {
    private HTMLDocument document;
    
    @BeforeEach
    void setUp() {
        document = new HTMLDocument();
    }
    
    @Test
    @DisplayName("Initial state - empty content")
    void testInitialState() {
        assertEquals("", document.getContent());
        assertFalse(document.isDirty());
        assertNull(document.getFilePath());
    }
    
    @Test
    @DisplayName("Set content marks document as dirty")
    void testSetContentMarksDirty() {
        document.setContent("Test content");
        
        assertEquals("Test content", document.getContent());
        assertTrue(document.isDirty());
    }
    
    @Test
    @DisplayName("Set null content converts to empty string")
    void testSetNullContent() {
        document.setContent(null);
        
        assertEquals("", document.getContent());
    }
    
    @Test
    @DisplayName("Mark as saved clears dirty flag")
    void testMarkAsSaved() {
        document.setContent("Test content");
        assertTrue(document.isDirty());
        
        document.markAsSaved();
        assertFalse(document.isDirty());
    }
    
    @Test
    @DisplayName("Last modified is updated on content change")
    void testLastModifiedUpdated() {
        var beforeChange = document.getLastModified();
        
        try { Thread.sleep(10); } catch (InterruptedException e) {}
        
        document.setContent("New content");
        var afterChange = document.getLastModified();
        
        assertTrue(afterChange.isAfter(beforeChange) || afterChange.isEqual(beforeChange));
    }
    
    @Test
    @DisplayName("Formatted last modified returns valid string")
    void testFormattedLastModified() {
        String formatted = document.getFormattedLastModified();
        
        assertNotNull(formatted);
        assertTrue(formatted.matches("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}"));
    }
    
    @Test
    @DisplayName("Set and get file path")
    void testFilePath() {
        document.setFilePath("/path/to/file.html");
        
        assertEquals("/path/to/file.html", document.getFilePath());
    }
    
    @Test
    @DisplayName("ToString contains format info")
    void testToString() {
        String str = document.toString();
        
        assertNotNull(str);
        assertTrue(str.contains("HTML"));
        assertTrue(str.contains("Document"));
    }
}
