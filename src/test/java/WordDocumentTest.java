import org.example.document.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Unit tests for WordDocument
 */
class WordDocumentTest {
    
    private WordDocument document;
    
    @TempDir
    Path tempDir;
    
    @BeforeEach
    void setUp() {
        document = new WordDocument();
    }
    
    @Test
    @DisplayName("Format name is Word")
    void testFormatName() {
        assertEquals("Word", document.getFormatName());
    }
    
    @Test
    @DisplayName("File extension is .docx")
    void testFileExtension() {
        assertEquals(".docx", document.getFileExtension());
    }
    
    @Test
    @DisplayName("MIME type is correct")
    void testMimeType() {
        assertEquals("application/vnd.openxmlformats-officedocument.wordprocessingml.document", 
                     document.getMimeType());
    }
    
    @Test
    @DisplayName("Default author")
    void testDefaultAuthor() {
        assertEquals("Document Editor User", document.getAuthor());
    }
    
    @Test
    @DisplayName("Set and get author")
    void testSetAuthor() {
        document.setAuthor("John Doe");
        assertEquals("John Doe", document.getAuthor());
    }
    
    @Test
    @DisplayName("Default title")
    void testDefaultTitle() {
        assertEquals("Untitled Document", document.getTitle());
    }
    
    @Test
    @DisplayName("Set and get title")
    void testSetTitle() {
        document.setTitle("My Document");
        assertEquals("My Document", document.getTitle());
    }
    
    @Test
    @DisplayName("Save creates valid DOCX file")
    void testSave() throws IOException {
        document.setContent("Hello World\nSecond paragraph");
        document.setTitle("Test Document");
        document.setAuthor("Test Author");
        
        Path filePath = tempDir.resolve("test.docx");
        boolean result = document.save(filePath.toString());
        
        assertTrue(result);
        assertTrue(Files.exists(filePath));
        assertTrue(Files.size(filePath) > 0);
    }
    
    @Test
    @DisplayName("Save adds extension if missing")
    void testSaveAddsExtension() throws IOException {
        document.setContent("Test");
        
        Path filePath = tempDir.resolve("test");
        document.save(filePath.toString());
        
        assertTrue(Files.exists(tempDir.resolve("test.docx")));
    }
    
    @Test
    @DisplayName("Load reads DOCX content")
    void testLoad() throws IOException {
        // First create a valid docx
        document.setContent("Test content for loading");
        Path filePath = tempDir.resolve("load.docx");
        document.save(filePath.toString());
        
        // Now load it in a new document
        WordDocument loaded = new WordDocument();
        boolean result = loaded.load(filePath.toString());
        
        assertTrue(result);
        assertTrue(loaded.getContent().contains("Test content for loading"));
    }
    
    @Test
    @DisplayName("Load returns false for non-existent file")
    void testLoadNonExistent() {
        boolean result = document.load("/non/existent/file.docx");
        assertFalse(result);
    }
    
    @Test
    @DisplayName("Display preview contains format info")
    void testDisplayPreview() {
        document.setContent("Preview content");
        document.setTitle("Preview Title");
        document.setAuthor("Preview Author");
        
        String preview = document.getDisplayPreview();
        
        assertNotNull(preview);
        assertTrue(preview.contains("Word"));
        assertTrue(preview.contains("Preview Author"));
    }
    
    @Test
    @DisplayName("Display preview for empty document")
    void testDisplayPreviewEmpty() {
        String preview = document.getDisplayPreview();
        
        assertNotNull(preview);
        assertTrue(preview.contains("Empty document"));
    }
}
