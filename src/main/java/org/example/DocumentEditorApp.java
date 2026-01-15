package org.example;

import org.example.ui.EditorPanel;
import org.example.ui.CarConfigurationPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class DocumentEditorApp extends JFrame {

    private static final String APP_TITLE = "Assignment 1: Car Management System App";
    private JTabbedPane tabbedPane;
    private EditorPanel editorPanel;

    public DocumentEditorApp() {
        initializeFrame();
        initializeComponents();
        setupMenuBar();
        setupWindowListener();
    }

    private void initializeFrame() {
        setTitle(APP_TITLE);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(1100, 700);
        setMinimumSize(new Dimension(800, 600));
        setLocationRelativeTo(null);
    }

    private void initializeComponents() {
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 12));

        editorPanel = new EditorPanel();
        tabbedPane.addTab("Document Editor", editorPanel);

        CarConfigurationPanel carPanel = new CarConfigurationPanel();
        carPanel.setSendToEditorCallback(content -> {
            editorPanel.setContent(content);
            tabbedPane.setSelectedIndex(0);
        });
        tabbedPane.addTab("Car Configuration", carPanel);

        add(tabbedPane, BorderLayout.CENTER);
    }

    private void setupMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        fileMenu.setMnemonic('F');

        JMenuItem newItem = new JMenuItem("New");
        newItem.setAccelerator(KeyStroke.getKeyStroke("ctrl N"));
        newItem.addActionListener(_ -> { if (tabbedPane.getSelectedIndex() == 0) triggerAction("new"); });

        JMenuItem openItem = new JMenuItem("Open...");
        openItem.setAccelerator(KeyStroke.getKeyStroke("ctrl O"));
        openItem.addActionListener(_ -> { if (tabbedPane.getSelectedIndex() == 0) triggerAction("open"); });

        JMenuItem saveItem = new JMenuItem("Save...");
        saveItem.setAccelerator(KeyStroke.getKeyStroke("ctrl S"));
        saveItem.addActionListener(_ -> { if (tabbedPane.getSelectedIndex() == 0) triggerAction("save"); });

        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(_ -> handleExit());

        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        JMenu viewMenu = new JMenu("View");
        viewMenu.setMnemonic('V');

        JMenuItem docTab = new JMenuItem("Document Editor");
        docTab.setAccelerator(KeyStroke.getKeyStroke("ctrl 1"));
        docTab.addActionListener(_ -> tabbedPane.setSelectedIndex(0));

        JMenuItem carTab = new JMenuItem("Car Configuration");
        carTab.setAccelerator(KeyStroke.getKeyStroke("ctrl 2"));
        carTab.addActionListener(_ -> tabbedPane.setSelectedIndex(1));

        viewMenu.add(docTab);
        viewMenu.add(carTab);

        JMenu helpMenu = new JMenu("Help");
        helpMenu.setMnemonic('H');

        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(_ -> showAboutDialog());

        JMenuItem patternsItem = new JMenuItem("Design Patterns");
        patternsItem.addActionListener(_ -> showPatternsDialog());

        helpMenu.add(patternsItem);
        helpMenu.addSeparator();
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(viewMenu);
        menuBar.add(helpMenu);
        setJMenuBar(menuBar);
    }

    private void triggerAction(String action) {
        var am = editorPanel.getActionMap().get(action);
        if (am != null) am.actionPerformed(new java.awt.event.ActionEvent(this, 0, action));
    }

    private void setupWindowListener() {
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { handleExit(); }
        });
    }

    private void handleExit() {
        if (JOptionPane.showConfirmDialog(this, "Exit?", "Confirm",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            dispose();
            System.exit(0);
        }
    }

    private void showAboutDialog() {
        JOptionPane.showMessageDialog(this,
                "<html><h2>Design Patterns Demo</h2>" +
                        "<p>1. Document Editor - Factory Pattern</p>" +
                        "<p>2. Car Configuration - Builder Pattern</p></html>",
                "About", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showPatternsDialog() {
        JOptionPane.showMessageDialog(this,
                "<html><h2>Design Patterns</h2>" +
                        "<h3>Factory Pattern</h3><p>Creates documents without specifying concrete classes</p>" +
                        "<h3>Builder Pattern</h3><p>Constructs cars step by step with optional parameters</p></html>",
                "Design Patterns", JOptionPane.INFORMATION_MESSAGE);
    }

    static void main() {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception _) {}
        SwingUtilities.invokeLater(() -> new DocumentEditorApp().setVisible(true));
    }
}