import org.example.document.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

class HTMLDocumentTest {
    private HTMLDocument document;
    
    @TempDir
    Path tempDir;
    
    @BeforeEach
    void setUp() {
        document = new HTMLDocument();
    }
    
    @Test
    @DisplayName("Format name is HTML")
    void testFormatName() {
        assertEquals("HTML", document.getFormatName());
    }
    
    @Test
    @DisplayName("File extension is .html")
    void testFileExtension() {
        assertEquals(".html", document.getFileExtension());
    }
    
    @Test
    @DisplayName("MIME type is text/html")
    void testMimeType() {
        assertEquals("text/html", document.getMimeType());
    }
    
    @Test
    @DisplayName("Default page title")
    void testDefaultPageTitle() {
        assertEquals("Untitled Page", document.getPageTitle());
    }
    
    @Test
    @DisplayName("Set and get page title")
    void testSetPageTitle() {
        document.setPageTitle("My Custom Page");
        assertEquals("My Custom Page", document.getPageTitle());
    }
    
    @Test
    @DisplayName("Set and get CSS style")
    void testSetCssStyle() {
        String css = "body { color: red; }";
        document.setCssStyle(css);
        assertEquals(css, document.getCssStyle());
    }
    
    @Test
    @DisplayName("Save creates valid HTML file")
    void testSave() throws IOException {
        document.setContent("Hello World");
        document.setPageTitle("Test Page");
        
        Path filePath = tempDir.resolve("test.html");
        boolean result = document.save(filePath.toString());
        
        assertTrue(result);
        assertTrue(Files.exists(filePath));
        
        String content = Files.readString(filePath);
        assertTrue(content.contains("<!DOCTYPE html>"));
        assertTrue(content.contains("<title>Test Page</title>"));
        assertTrue(content.contains("Hello World"));
    }
    
    @Test
    @DisplayName("Save adds extension if missing")
    void testSaveAddsExtension() throws IOException {
        document.setContent("Test");
        
        Path filePath = tempDir.resolve("test");
        document.save(filePath.toString());
        
        assertTrue(Files.exists(tempDir.resolve("test.html")));
    }
    
    @Test
    @DisplayName("Load reads HTML content")
    void testLoad() throws IOException {
        String html = """
            <!DOCTYPE html>
            <html>
            <head><title>Loaded Page</title></head>
            <body><p>Loaded content</p></body>
            </html>
            """;
        
        Path filePath = tempDir.resolve("load.html");
        Files.writeString(filePath, html);
        
        boolean result = document.load(filePath.toString());
        
        assertTrue(result);
        assertTrue(document.getContent().contains("Loaded content"));
        assertEquals("Loaded Page", document.getPageTitle());
    }
    
    @Test
    @DisplayName("Load returns false for non-existent file")
    void testLoadNonExistent() {
        boolean result = document.load("/non/existent/file.html");
        assertFalse(result);
    }
    
    @Test
    @DisplayName("Display preview contains format info")
    void testDisplayPreview() {
        document.setContent("Preview content");
        document.setPageTitle("Preview Title");
        
        String preview = document.getDisplayPreview();
        
        assertNotNull(preview);
        assertTrue(preview.contains("HTML"));
        assertTrue(preview.contains("Preview Title"));
    }
    
    @Test
    @DisplayName("Display preview for empty document")
    void testDisplayPreviewEmpty() {
        String preview = document.getDisplayPreview();
        
        assertNotNull(preview);
        assertTrue(preview.contains("Empty document"));
    }
}
