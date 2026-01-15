import org.example.document.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

class DocumentFactoryTest {
    @Test
    @DisplayName("Create PDF document")
    void testCreatePDFDocument() {
        Document doc = DocumentFactory.createDocument(DocumentType.PDF);
        
        assertNotNull(doc);
        assertInstanceOf(PDFDocument.class, doc);
        assertEquals("PDF", doc.getFormatName());
        assertEquals(".pdf", doc.getFileExtension());
        assertEquals("application/pdf", doc.getMimeType());
    }
    
    @Test
    @DisplayName("Create Word document")
    void testCreateWordDocument() {
        Document doc = DocumentFactory.createDocument(DocumentType.WORD);
        
        assertNotNull(doc);
        assertInstanceOf(WordDocument.class, doc);
        assertEquals("Word", doc.getFormatName());
        assertEquals(".docx", doc.getFileExtension());
    }
    
    @Test
    @DisplayName("Create HTML document")
    void testCreateHTMLDocument() {
        Document doc = DocumentFactory.createDocument(DocumentType.HTML);
        
        assertNotNull(doc);
        assertInstanceOf(HTMLDocument.class, doc);
        assertEquals("HTML", doc.getFormatName());
        assertEquals(".html", doc.getFileExtension());
        assertEquals("text/html", doc.getMimeType());
    }
    
    @Test
    @DisplayName("Create document from file path - PDF")
    void testCreateDocumentFromPathPDF() {
        Document doc = DocumentFactory.createDocumentFromPath("/path/to/document.pdf");
        
        assertNotNull(doc);
        assertInstanceOf(PDFDocument.class, doc);
    }
    
    @Test
    @DisplayName("Create document from file path - DOCX")
    void testCreateDocumentFromPathDocx() {
        Document doc = DocumentFactory.createDocumentFromPath("/path/to/document.docx");
        
        assertNotNull(doc);
        assertInstanceOf(WordDocument.class, doc);
    }
    
    @Test
    @DisplayName("Create document from file path - HTML")
    void testCreateDocumentFromPathHtml() {
        Document doc = DocumentFactory.createDocumentFromPath("/path/to/document.html");
        
        assertNotNull(doc);
        assertInstanceOf(HTMLDocument.class, doc);
    }
    
    @Test
    @DisplayName("Create document from file path - HTM")
    void testCreateDocumentFromPathHtm() {
        Document doc = DocumentFactory.createDocumentFromPath("/path/to/document.htm");
        
        assertNotNull(doc);
        assertInstanceOf(HTMLDocument.class, doc);
    }
    
    @Test
    @DisplayName("Throw exception for null document type")
    void testCreateDocumentNullType() {
        assertThrows(IllegalArgumentException.class, () -> {
            DocumentFactory.createDocument(null);
        });
    }
    
    @Test
    @DisplayName("Throw exception for unknown file extension")
    void testCreateDocumentFromPathUnknownExtension() {
        assertThrows(IllegalArgumentException.class, () -> {
            DocumentFactory.createDocumentFromPath("/path/to/document.xyz");
        });
    }
    
    @Test
    @DisplayName("Check if type is supported")
    void testIsTypeSupported() {
        assertTrue(DocumentFactory.isTypeSupported(DocumentType.PDF));
        assertTrue(DocumentFactory.isTypeSupported(DocumentType.WORD));
        assertTrue(DocumentFactory.isTypeSupported(DocumentType.HTML));
    }
    
    @Test
    @DisplayName("Get supported types")
    void testGetSupportedTypes() {
        DocumentType[] types = DocumentFactory.getSupportedTypes();
        
        assertNotNull(types);
        assertTrue(types.length >= 3);
    }
    
    @Test
    @DisplayName("Get supported type count")
    void testGetSupportedTypeCount() {
        int count = DocumentFactory.getSupportedTypeCount();
        
        assertTrue(count >= 3);
    }
}
