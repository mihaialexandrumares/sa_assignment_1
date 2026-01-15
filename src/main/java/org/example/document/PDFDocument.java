package org.example.document;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.text.PDFTextStripper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PDFDocument extends AbstractDocument {
    private static final String FORMAT_NAME = "PDF";
    private static final String FILE_EXTENSION = ".pdf";
    private static final String MIME_TYPE = "application/pdf";
    private static final float MARGIN = 50;
    private static final float FONT_SIZE = 12;
    private static final float LEADING = 1.5f * FONT_SIZE;

    public PDFDocument() {
        super();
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

    @Override
    public boolean save(String filePath) {
        String path = ensureExtension(filePath);

        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage(PDRectangle.A4);
            document.addPage(page);

            float pageWidth = page.getMediaBox().getWidth();
            float pageHeight = page.getMediaBox().getHeight();
            float usableWidth = pageWidth - 2 * MARGIN;

            PDPageContentStream contentStream = new PDPageContentStream(document, page);
            contentStream.setFont(PDType1Font.HELVETICA, FONT_SIZE);
            contentStream.setLeading(LEADING);

            float yPosition = pageHeight - MARGIN;
            contentStream.beginText();
            contentStream.newLineAtOffset(MARGIN, yPosition);

            List<String> lines = wrapText(content, usableWidth);

            for (String line : lines) {
                if (yPosition - LEADING < MARGIN) {
                    contentStream.endText();
                    contentStream.close();

                    page = new PDPage(PDRectangle.A4);
                    document.addPage(page);
                    contentStream = new PDPageContentStream(document, page);
                    contentStream.setFont(PDType1Font.HELVETICA, FONT_SIZE);
                    contentStream.setLeading(LEADING);

                    yPosition = pageHeight - MARGIN;
                    contentStream.beginText();
                    contentStream.newLineAtOffset(MARGIN, yPosition);
                }

                contentStream.showText(line);
                contentStream.newLine();
                yPosition -= LEADING;
            }

            contentStream.endText();
            contentStream.close();

            document.save(path);
            this.filePath = path;
            markAsSaved();
            return true;

        } catch (IOException e) {
            System.err.println("Error saving PDF: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean load(String filePath) {
        try (PDDocument document = PDDocument.load(new File(filePath))) {
            PDFTextStripper stripper = new PDFTextStripper();
            content = stripper.getText(document);
            this.filePath = filePath;
            markAsSaved();
            return true;
        } catch (IOException e) {
            System.err.println("Error loading PDF: " + e.getMessage());
            return false;
        }
    }

    @Override
    public String getDisplayPreview() {
        StringBuilder preview = new StringBuilder();

        if (content != null && !content.isEmpty()) {
            String[] lines = content.split("\n");
            int pageNum = 1;
            int lineCount = 0;
            for (String line : lines) {
                if (lineCount > 0 && lineCount % 40 == 0) {
                    pageNum++;
                    preview.append("\n--- Page ").append(pageNum).append(" ---\n\n");
                }
                preview.append(line).append("\n");
                lineCount++;
            }
        } else {
            preview.append("(Empty document)\n");
        }

        return preview.toString();
    }

    private List<String> wrapText(String text, float maxWidth) throws IOException {
        List<String> lines = new ArrayList<>();

        if (text == null || text.isEmpty()) {
            return lines;
        }

        String[] paragraphs = text.split("\n");

        for (String paragraph : paragraphs) {
            if (paragraph.isEmpty()) {
                lines.add("");
                continue;
            }

            String[] words = paragraph.split(" ");
            StringBuilder currentLine = new StringBuilder();

            for (String word : words) {
                String testLine = currentLine.isEmpty() ? word : currentLine + " " + word;
                float width = PDType1Font.HELVETICA.getStringWidth(testLine) / 1000 * FONT_SIZE;

                if (width > maxWidth && !currentLine.isEmpty()) {
                    lines.add(currentLine.toString());
                    currentLine = new StringBuilder(word);
                } else {
                    currentLine = new StringBuilder(testLine);
                }
            }

            if (!currentLine.isEmpty()) {
                lines.add(currentLine.toString());
            }
        }

        return lines;
    }

    private String ensureExtension(String path) {
        if (!path.toLowerCase().endsWith(FILE_EXTENSION)) {
            return path + FILE_EXTENSION;
        }
        return path;
    }
}