import org.example.document.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

class PDFDocumentTest {
    private PDFDocument document;
    
    @TempDir
    Path tempDir;
    
    @BeforeEach
    void setUp() {
        document = new PDFDocument();
    }
    
    @Test
    @DisplayName("Format name is PDF")
    void testFormatName() {
        assertEquals("PDF", document.getFormatName());
    }
    
    @Test
    @DisplayName("File extension is .pdf")
    void testFileExtension() {
        assertEquals(".pdf", document.getFileExtension());
    }
    
    @Test
    @DisplayName("MIME type is application/pdf")
    void testMimeType() {
        assertEquals("application/pdf", document.getMimeType());
    }
    
    @Test
    @DisplayName("Save creates valid PDF file")
    void testSave() throws IOException {
        document.setContent("Hello World\nThis is a test PDF document.");
        
        Path filePath = tempDir.resolve("test.pdf");
        boolean result = document.save(filePath.toString());
        
        assertTrue(result);
        assertTrue(Files.exists(filePath));
        assertTrue(Files.size(filePath) > 0);
        
        byte[] bytes = Files.readAllBytes(filePath);
        String header = new String(bytes, 0, 4);
        assertEquals("%PDF", header);
    }
    
    @Test
    @DisplayName("Save adds extension if missing")
    void testSaveAddsExtension() throws IOException {
        document.setContent("Test");
        
        Path filePath = tempDir.resolve("test");
        document.save(filePath.toString());
        
        assertTrue(Files.exists(tempDir.resolve("test.pdf")));
    }
    
    @Test
    @DisplayName("Save handles long content with pagination")
    void testSaveLongContent() throws IOException {
        StringBuilder longContent = new StringBuilder();
        for (int i = 0; i < 100; i++) {
            longContent.append("Line ").append(i).append(": This is a test line for pagination.\n");
        }
        document.setContent(longContent.toString());
        
        Path filePath = tempDir.resolve("long.pdf");
        boolean result = document.save(filePath.toString());
        
        assertTrue(result);
        assertTrue(Files.exists(filePath));
    }
    
    @Test
    @DisplayName("Load reads PDF content")
    void testLoad() throws IOException {
        document.setContent("Test content for loading");
        Path filePath = tempDir.resolve("load.pdf");
        document.save(filePath.toString());
        
        PDFDocument loaded = new PDFDocument();
        boolean result = loaded.load(filePath.toString());
        
        assertTrue(result);
        assertTrue(loaded.getContent().contains("Test content for loading"));
    }
    
    @Test
    @DisplayName("Load returns false for non-existent file")
    void testLoadNonExistent() {
        boolean result = document.load("/non/existent/file.pdf");
        assertFalse(result);
    }
    
    @Test
    @DisplayName("Display preview contains format info")
    void testDisplayPreview() {
        document.setContent("Preview content");
        
        String preview = document.getDisplayPreview();
        
        assertNotNull(preview);
        assertTrue(preview.contains("PDF"));
        assertTrue(preview.contains("PDFBox"));
    }
    
    @Test
    @DisplayName("Display preview for empty document")
    void testDisplayPreviewEmpty() {
        String preview = document.getDisplayPreview();
        
        assertNotNull(preview);
        assertTrue(preview.contains("Empty document"));
    }
    
    @Test
    @DisplayName("Save empty content")
    void testSaveEmptyContent() throws IOException {
        document.setContent("");
        
        Path filePath = tempDir.resolve("empty.pdf");
        boolean result = document.save(filePath.toString());
        
        assertTrue(result);
        assertTrue(Files.exists(filePath));
    }
}
