import org.example.document.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

class DocumentTypeTest {
    @Test
    @DisplayName("PDF document type properties")
    void testPDFDocumentType() {
        DocumentType type = DocumentType.PDF;
        
        assertEquals("PDF Document", type.getDisplayName());
        assertEquals(".pdf", type.getExtension());
        assertEquals("Portable Document Format", type.getDescription());
        assertEquals("PDF Document", type.toString());
    }
    
    @Test
    @DisplayName("Word document type properties")
    void testWordDocumentType() {
        DocumentType type = DocumentType.WORD;
        
        assertEquals("Word Document", type.getDisplayName());
        assertEquals(".docx", type.getExtension());
        assertEquals("Microsoft Word Document", type.getDescription());
    }
    
    @Test
    @DisplayName("HTML document type properties")
    void testHTMLDocumentType() {
        DocumentType type = DocumentType.HTML;
        
        assertEquals("HTML Document", type.getDisplayName());
        assertEquals(".html", type.getExtension());
        assertEquals("HyperText Markup Language", type.getDescription());
    }
    
    @Test
    @DisplayName("Get document type from extension - with dot")
    void testFromExtensionWithDot() {
        assertEquals(DocumentType.PDF, DocumentType.fromExtension(".pdf"));
        assertEquals(DocumentType.WORD, DocumentType.fromExtension(".docx"));
        assertEquals(DocumentType.HTML, DocumentType.fromExtension(".html"));
    }
    
    @Test
    @DisplayName("Get document type from extension - without dot")
    void testFromExtensionWithoutDot() {
        assertEquals(DocumentType.PDF, DocumentType.fromExtension("pdf"));
        assertEquals(DocumentType.WORD, DocumentType.fromExtension("docx"));
        assertEquals(DocumentType.HTML, DocumentType.fromExtension("html"));
    }
    
    @Test
    @DisplayName("Get document type from extension - case insensitive")
    void testFromExtensionCaseInsensitive() {
        assertEquals(DocumentType.PDF, DocumentType.fromExtension(".PDF"));
        assertEquals(DocumentType.WORD, DocumentType.fromExtension(".DOCX"));
        assertEquals(DocumentType.HTML, DocumentType.fromExtension(".HTML"));
    }
    
    @Test
    @DisplayName("Get document type from extension - HTM maps to HTML")
    void testFromExtensionHtm() {
        assertEquals(DocumentType.HTML, DocumentType.fromExtension(".htm"));
        assertEquals(DocumentType.HTML, DocumentType.fromExtension("htm"));
    }
    
    @Test
    @DisplayName("Get document type from extension - unknown returns null")
    void testFromExtensionUnknown() {
        assertNull(DocumentType.fromExtension(".xyz"));
        assertNull(DocumentType.fromExtension("unknown"));
    }
    
    @Test
    @DisplayName("Get document type from file path")
    void testFromFilePath() {
        assertEquals(DocumentType.PDF, DocumentType.fromFilePath("/path/to/file.pdf"));
        assertEquals(DocumentType.WORD, DocumentType.fromFilePath("C:\\docs\\file.docx"));
        assertEquals(DocumentType.HTML, DocumentType.fromFilePath("webpage.html"));
    }
    
    @Test
    @DisplayName("Get document type from file path - no extension returns null")
    void testFromFilePathNoExtension() {
        assertNull(DocumentType.fromFilePath("/path/to/file"));
        assertNull(DocumentType.fromFilePath("noextension"));
    }
}
