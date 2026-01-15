package org.example.document;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class DocumentFactory {
    private static final Map<DocumentType, Supplier<Document>> documentCreators = new HashMap<>();
    static {
        registerDocumentType(DocumentType.PDF, PDFDocument::new);
        registerDocumentType(DocumentType.WORD, WordDocument::new);
        registerDocumentType(DocumentType.HTML, HTMLDocument::new);
    }
    
    public static Document createDocument(DocumentType type) {
        if (type == null) {
            throw new IllegalArgumentException("Document type cannot be null");
        }
        
        Supplier<Document> creator = documentCreators.get(type);
        if (creator == null) {
            throw new IllegalArgumentException("Unsupported document type: " + type);
        }
        
        return creator.get();
    }
    
    public static Document createDocumentFromPath(String filePath) {
        DocumentType type = DocumentType.fromFilePath(filePath);
        if (type == null) {
            throw new IllegalArgumentException("Unknown file extension: " + filePath);
        }
        return createDocument(type);
    }

    public static void registerDocumentType(DocumentType type, Supplier<Document> creator) {
        if (type == null || creator == null) {
            throw new IllegalArgumentException("Type and creator cannot be null");
        }
        documentCreators.put(type, creator);
    }
    
    public static boolean isTypeSupported(DocumentType type) {
        return documentCreators.containsKey(type);
    }
    
    public static DocumentType[] getSupportedTypes() {
        return documentCreators.keySet().toArray(new DocumentType[0]);
    }
    
    public static int getSupportedTypeCount() {
        return documentCreators.size();
    }
    
    private DocumentFactory() {
        throw new AssertionError("Factory class should not be instantiated");
    }
}
