package org.example.document;

public class HTMLDocument extends AbstractDocument {
    private static final String FORMAT_NAME = "HTML";
    private static final String FILE_EXTENSION = ".html";
    private static final String MIME_TYPE = "text/html";
    
    private String pageTitle;
    private String cssStyle;
    
    public HTMLDocument() {
        super();
        this.pageTitle = "Untitled Page";
        this.cssStyle = getDefaultCSS();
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
    
    public void setPageTitle(String pageTitle) {
        this.pageTitle = pageTitle;
    }
    
    public String getPageTitle() {
        return pageTitle;
    }
    
    public void setCssStyle(String cssStyle) {
        this.cssStyle = cssStyle;
    }
    
    public String getCssStyle() {
        return cssStyle;
    }
    
    @Override
    public boolean save(String filePath) {
        String path = ensureExtension(filePath);
        String htmlContent = generateHTMLStructure();
        return writeToFile(path, htmlContent);
    }
    
    @Override
    public boolean load(String filePath) {
        String loadedContent = readFromFile(filePath);
        if (loadedContent != null) {
            content = extractContentFromHTML(loadedContent);
            extractMetadata(loadedContent);
            markAsSaved();
            return true;
        }
        return false;
    }
    
    @Override
    public String getDisplayPreview() {
        StringBuilder preview = new StringBuilder();

        if (content != null && !content.isEmpty()) {
            String[] lines = content.split("\n");
            for (String line : lines) {
                if (!line.trim().isEmpty()) {
                    preview.append("<p>").append(escapeHtml(line)).append("</p>\n");
                }
            }
        }
        else {
            preview.append("<p>(Empty document)</p>\n");
        }

        return preview.toString();
    }
    
    private String generateHTMLStructure() {
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>\n");
        html.append("<html lang=\"en\">\n");
        html.append("<head>\n");
        html.append("    <meta charset=\"UTF-8\">\n");
        html.append("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
        html.append("    <meta name=\"generator\" content=\"Document Editor\">\n");
        html.append("    <meta name=\"created\" content=\"").append(getFormattedLastModified()).append("\">\n");
        html.append("    <title>").append(escapeHtml(pageTitle)).append("</title>\n");
        html.append("    <style>\n");
        html.append(cssStyle);
        html.append("    </style>\n");
        html.append("</head>\n");
        html.append("<body>\n");
        html.append("    <main>\n");
        
        String[] paragraphs = content.split("\n\n");
        for (String para : paragraphs) {
            if (!para.trim().isEmpty()) {
                String[] lines = para.split("\n");
                html.append("        <p>\n");
                for (int i = 0; i < lines.length; i++) {
                    html.append("            ").append(escapeHtml(lines[i]));
                    if (i < lines.length - 1) {
                        html.append("<br>\n");
                    } else {
                        html.append("\n");
                    }
                }
                html.append("        </p>\n");
            }
        }
        
        html.append("    </main>\n");
        html.append("</body>\n");
        html.append("</html>\n");
        return html.toString();
    }
    
    private String extractContentFromHTML(String htmlContent) {
        StringBuilder extracted = new StringBuilder();
        
        int bodyStart = htmlContent.indexOf("<body");
        int bodyEnd = htmlContent.indexOf("</body>");
        
        if (bodyStart != -1 && bodyEnd != -1) {
            int contentStart = htmlContent.indexOf(">", bodyStart) + 1;
            String bodyContent = htmlContent.substring(contentStart, bodyEnd);

            String text = bodyContent.replaceAll("<br\\s*/?>", "\n")
                                     .replaceAll("</p>", "\n\n")
                                     .replaceAll("<[^>]+>", "")
                                     .replaceAll("&nbsp;", " ")
                                     .replaceAll("\\s+\n", "\n")
                                     .trim();

            extracted.append(unescapeHtml(text));
        }
        else {
            extracted.append(htmlContent.replaceAll("<[^>]+>", "").trim());
        }
        
        return extracted.toString();
    }

    private void extractMetadata(String htmlContent) {
        int titleStart = htmlContent.indexOf("<title>");
        int titleEnd = htmlContent.indexOf("</title>");
        if (titleStart != -1 && titleEnd != -1) {
            pageTitle = unescapeHtml(htmlContent.substring(titleStart + 7, titleEnd));
        }
        
        int styleStart = htmlContent.indexOf("<style>");
        int styleEnd = htmlContent.indexOf("</style>");
        if (styleStart != -1 && styleEnd != -1) {
            cssStyle = htmlContent.substring(styleStart + 7, styleEnd).trim();
        }
    }
    
    private String escapeHtml(String text) {
        return text.replace("&", "&amp;")
                   .replace("<", "&lt;")
                   .replace(">", "&gt;")
                   .replace("\"", "&quot;");
    }
    
    private String unescapeHtml(String text) {
        return text.replace("&amp;", "&")
                   .replace("&lt;", "<")
                   .replace("&gt;", ">")
                   .replace("&quot;", "\"")
                   .replace("&#39;", "'")
                   .replace("&apos;", "'");
    }
    
    private String getDefaultCSS() {
        return """
                body {
                    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
                    line-height: 1.6;
                    max-width: 800px;
                    margin: 0 auto;
                    padding: 20px;
                    color: #333;
                    background-color: #fff;
                }
                main {
                    padding: 20px;
                }
                p {
                    margin-bottom: 1em;
                }
        """;
    }
    
    private String ensureExtension(String path) {
        if (!path.toLowerCase().endsWith(FILE_EXTENSION) && 
            !path.toLowerCase().endsWith(".htm")) {
            return path + FILE_EXTENSION;
        }
        return path;
    }
}
