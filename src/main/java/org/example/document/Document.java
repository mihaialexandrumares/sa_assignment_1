package org.example.document;

public interface Document {
    String getFormatName();
    String getFileExtension();
    void setContent(String content);
    String getContent();
    boolean save(String filePath);
    boolean load(String filePath);
    String getDisplayPreview();
    String getMimeType();
}
