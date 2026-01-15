package org.example.document;

public enum DocumentType {
    PDF("PDF Document", ".pdf", "Portable Document Format"),
    WORD("Word Document", ".docx", "Microsoft Word Document"),
    HTML("HTML Document", ".html", "HyperText Markup Language");
    
    private final String displayName;
    private final String extension;
    private final String description;
    
    DocumentType(String displayName, String extension, String description) {
        this.displayName = displayName;
        this.extension = extension;
        this.description = description;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    public String getExtension() {
        return extension;
    }
    
    public String getDescription() {
        return description;
    }
    
    @Override
    public String toString() {
        return displayName;
    }
    
    public static DocumentType fromExtension(String extension) {
        String ext = extension.toLowerCase();
        if (!ext.startsWith(".")) {
            ext = "." + ext;
        }
        
        for (DocumentType type : values()) {
            if (type.extension.equalsIgnoreCase(ext)) {
                return type;
            }
        }
        
        // Handle .htm as HTML
        if (".htm".equalsIgnoreCase(ext)) {
            return HTML;
        }
        
        return null;
    }
    
    public static DocumentType fromFilePath(String filePath) {
        int lastDot = filePath.lastIndexOf('.');
        if (lastDot == -1) {
            return null;
        }
        return fromExtension(filePath.substring(lastDot));
    }
}
