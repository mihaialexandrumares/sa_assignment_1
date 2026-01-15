package org.example.document;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class AbstractDocument implements Document {
    protected String content;
    protected String filePath;
    protected LocalDateTime lastModified;
    protected boolean isDirty;
    
    public AbstractDocument() {
        this.content = "";
        this.isDirty = false;
        this.lastModified = LocalDateTime.now();
    }
    
    @Override
    public void setContent(String content) {
        this.content = content != null ? content : "";
        this.isDirty = true;
        this.lastModified = LocalDateTime.now();
    }
    
    @Override
    public String getContent() {
        return content;
    }
    
    public boolean isDirty() {
        return isDirty;
    }
    
    public void markAsSaved() {
        this.isDirty = false;
    }
    
    public LocalDateTime getLastModified() {
        return lastModified;
    }
    
    public String getFormattedLastModified() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return lastModified.format(formatter);
    }
    
    public String getFilePath() {
        return filePath;
    }
    
    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }
    
    protected boolean writeToFile(String path, String data) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            writer.write(data);
            this.filePath = path;
            markAsSaved();
            return true;
        }
        catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
            return false;
        }
    }
    
    protected String readFromFile(String path) {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line).append("\n");
            }
            this.filePath = path;
            return sb.toString();
        }
        catch (IOException e) {
            System.err.println("Error reading from file: " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public String toString() {
        return String.format("%s Document [Modified: %s, Dirty: %s]", 
            getFormatName(), getFormattedLastModified(), isDirty);
    }
}
