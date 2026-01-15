package org.example.ui;

import org.example.document.DocumentFactory;
import org.example.document.DocumentType;
import org.example.document.AbstractDocument;
import org.example.document.Document;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.File;

public class EditorPanel extends JPanel {
    private JComboBox<DocumentType> documentTypeCombo;
    private JTextArea contentArea;
    private JLabel statusLabel;
    private JLabel documentInfoLabel;
    private JButton newButton;
    private JButton saveButton;
    private JButton loadButton;
    private Document currentDocument;
    private JFileChooser fileChooser;

    public EditorPanel() {
        initializeComponents();
        createLayout();
        setupEventHandlers();
        createNewDocument();
    }

    public void setContent(String content) {
        contentArea.setText(content);
        if (currentDocument != null) {
            currentDocument.setContent(content);
        }
        updateDocumentInfo();
        updateStatus("Content received from Car Configuration");
    }

    public String getContent() {
        return contentArea.getText();
    }

    private void initializeComponents() {
        documentTypeCombo = new JComboBox<>(DocumentType.values());
        documentTypeCombo.setSelectedItem(DocumentType.WORD);

        contentArea = new JTextArea();
        contentArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        contentArea.setLineWrap(true);
        contentArea.setWrapStyleWord(true);
        contentArea.setMargin(new Insets(10, 10, 10, 10));

        statusLabel = new JLabel("Ready");
        statusLabel.setBorder(new EmptyBorder(5, 10, 5, 10));

        documentInfoLabel = new JLabel("");
        documentInfoLabel.setBorder(new EmptyBorder(5, 10, 5, 10));
        documentInfoLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        newButton = new JButton("New");
        newButton.setMnemonic(KeyEvent.VK_N);
        saveButton = new JButton("Save");
        saveButton.setMnemonic(KeyEvent.VK_S);
        loadButton = new JButton("Open");
        loadButton.setMnemonic(KeyEvent.VK_O);

        fileChooser = new JFileChooser();
        fileChooser.setCurrentDirectory(new File(System.getProperty("user.home")));
    }

    private void createLayout() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel topPanel = new JPanel(new BorderLayout(10, 0));
        JPanel typePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        typePanel.add(new JLabel("Document Type:"));
        typePanel.add(documentTypeCombo);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        buttonPanel.add(newButton);
        buttonPanel.add(loadButton);
        buttonPanel.add(saveButton);

        topPanel.add(typePanel, BorderLayout.WEST);
        topPanel.add(buttonPanel, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        JPanel editorPanel = new JPanel(new BorderLayout());
        editorPanel.setBorder(new TitledBorder("Content Editor"));
        editorPanel.add(new JScrollPane(contentArea), BorderLayout.CENTER);
        add(editorPanel, BorderLayout.CENTER);

        JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Color.LIGHT_GRAY));
        statusBar.add(statusLabel, BorderLayout.WEST);
        statusBar.add(documentInfoLabel, BorderLayout.EAST);
        add(statusBar, BorderLayout.SOUTH);
    }

    private void setupEventHandlers() {
        documentTypeCombo.addActionListener(_ -> {
            if (confirmDiscardChanges()) createNewDocument();
        });
        newButton.addActionListener(_ -> { if (confirmDiscardChanges()) createNewDocument(); });
        saveButton.addActionListener(_ -> saveDocument());
        loadButton.addActionListener(_ -> { if (confirmDiscardChanges()) loadDocument(); });

        contentArea.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { onContentChanged(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { onContentChanged(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { onContentChanged(); }
        });

        setupKeyboardShortcuts();
    }

    private void setupKeyboardShortcuts() {
        InputMap im = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap am = getActionMap();

        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_N, KeyEvent.CTRL_DOWN_MASK), "new");
        am.put("new", new AbstractAction() {
            public void actionPerformed(ActionEvent e) { if (confirmDiscardChanges()) createNewDocument(); }
        });

        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_S, KeyEvent.CTRL_DOWN_MASK), "save");
        am.put("save", new AbstractAction() {
            public void actionPerformed(ActionEvent e) { saveDocument(); }
        });

        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_O, KeyEvent.CTRL_DOWN_MASK), "open");
        am.put("open", new AbstractAction() {
            public void actionPerformed(ActionEvent e) { if (confirmDiscardChanges()) loadDocument(); }
        });
    }

    private void createNewDocument() {
        DocumentType type = (DocumentType) documentTypeCombo.getSelectedItem();
        currentDocument = DocumentFactory.createDocument(type);
        contentArea.setText("");
        updateStatus("New " + type.getDisplayName() + " created");
        updateDocumentInfo();
    }

    private void saveDocument() {
        if (currentDocument == null) return;
        currentDocument.setContent(contentArea.getText());

        fileChooser.resetChoosableFileFilters();
        String ext = currentDocument.getFileExtension().substring(1);
        fileChooser.addChoosableFileFilter(new FileNameExtensionFilter(
                currentDocument.getFormatName() + " (*." + ext + ")", ext));

        if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            String path = fileChooser.getSelectedFile().getAbsolutePath();
            if (!path.toLowerCase().endsWith(currentDocument.getFileExtension())) {
                path += currentDocument.getFileExtension();
            }
            if (currentDocument.save(path)) {
                updateStatus("Saved: " + path);
                updateDocumentInfo();
            }
            else {
                JOptionPane.showMessageDialog(this, "Failed to save", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void loadDocument() {
        fileChooser.resetChoosableFileFilters();
        fileChooser.addChoosableFileFilter(new FileNameExtensionFilter("All Documents", "pdf", "docx", "html", "htm"));

        if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            String path = fileChooser.getSelectedFile().getAbsolutePath();
            try {
                currentDocument = DocumentFactory.createDocumentFromPath(path);
                if (currentDocument.load(path)) {
                    contentArea.setText(currentDocument.getContent());
                    documentTypeCombo.setSelectedItem(DocumentType.fromFilePath(path));
                    updateStatus("Loaded: " + path);
                    updateDocumentInfo();
                }
            }
            catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(this, "Unsupported format", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void onContentChanged() {
        if (currentDocument != null) {
            currentDocument.setContent(contentArea.getText());
            updateDocumentInfo();
        }
    }

    private void updateStatus(String msg) { statusLabel.setText(msg); }

    private void updateDocumentInfo() {
        if (currentDocument == null) { documentInfoLabel.setText(""); return; }
        String info = currentDocument.getFormatName() + " | " + contentArea.getText().length() + " chars";
        if (currentDocument instanceof AbstractDocument && ((AbstractDocument)currentDocument).isDirty()) {
            info += " | Modified";
        }
        documentInfoLabel.setText(info);
    }

    private boolean confirmDiscardChanges() {
        if (currentDocument instanceof AbstractDocument && ((AbstractDocument)currentDocument).isDirty()) {
            return JOptionPane.showConfirmDialog(this, "Discard unsaved changes?", "Unsaved Changes",
                    JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
        }
        return true;
    }
}