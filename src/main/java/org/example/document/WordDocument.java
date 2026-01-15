package org.example.document;

import org.apache.poi.xwpf.usermodel.*;
import java.io.*;

public class WordDocument extends AbstractDocument {
    private static final String FORMAT_NAME = "Word";
    private static final String FILE_EXTENSION = ".docx";
    private static final String MIME_TYPE = "application/vnd.openxmlformats-officedocument.wordprocessingml.document";

    private String author;
    private String title;

    public WordDocument() {
        super();
        this.author = "Document Editor User";
        this.title = "Untitled Document";
    }

    @Override
    public String getFormatName() {
        return FORMAT_NAME;
    }

    @Override
    public String getFileExtension() {
        return FILE_EXTENSION;
    }

    @Override
    public String getMimeType() {
        return MIME_TYPE;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public boolean save(String filePath) {
        String path = ensureExtension(filePath);

        try (XWPFDocument document = new XWPFDocument()) {
            var properties = document.getProperties();
            var coreProperties = properties.getCoreProperties();
            coreProperties.setCreator(author);
            coreProperties.setTitle(title);

            String[] paragraphs = content.split("\n");

            for (String paragraphText : paragraphs) {
                XWPFParagraph paragraph = document.createParagraph();
                XWPFRun run = paragraph.createRun();
                run.setText(paragraphText);
                run.setFontFamily("Calibri");
                run.setFontSize(11);
            }

            try (FileOutputStream out = new FileOutputStream(path)) {
                document.write(out);
            }

            this.filePath = path;
            markAsSaved();
            return true;

        } catch (IOException e) {
            System.err.println("Error saving Word document: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean load(String filePath) {
        try (FileInputStream fis = new FileInputStream(filePath);
             XWPFDocument document = new XWPFDocument(fis)) {

            StringBuilder sb = new StringBuilder();
            for (XWPFParagraph paragraph : document.getParagraphs()) {
                sb.append(paragraph.getText()).append("\n");
            }

            content = sb.toString().trim();

            try {
                var properties = document.getProperties();
                var coreProperties = properties.getCoreProperties();

                String docAuthor = coreProperties.getCreator();
                if (docAuthor != null && !docAuthor.isEmpty()) {
                    this.author = docAuthor;
                }

                String docTitle = coreProperties.getTitle();
                if (docTitle != null && !docTitle.isEmpty()) {
                    this.title = docTitle;
                }
            }
            catch (Exception e) {
                //
            }

            this.filePath = filePath;
            markAsSaved();
            return true;

        }
        catch (IOException e) {
            System.err.println("Error loading Word document: " + e.getMessage());
            return false;
        }
    }

    @Override
    public String getDisplayPreview() {
        StringBuilder preview = new StringBuilder();

        if (content != null && !content.isEmpty()) {
            String[] paragraphs = content.split("\n\n");
            for (String para : paragraphs) {
                preview.append("¶ ").append(para).append("\n\n");
            }
        }
        else {
            preview.append("(Empty document)\n");
        }

        return preview.toString();
    }

    private String ensureExtension(String path) {
        if (!path.toLowerCase().endsWith(FILE_EXTENSION)) {
            return path + FILE_EXTENSION;
        }
        return path;
    }
}