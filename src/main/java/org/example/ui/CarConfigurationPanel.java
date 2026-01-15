package org.example.ui;

import org.example.car.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class CarConfigurationPanel extends JPanel {
    private JComboBox<CarModel> modelCombo;
    private JComboBox<EngineType> engineCombo;
    private JComboBox<TransmissionType> transmissionCombo;
    private JComboBox<String> colorCombo;
    private JComboBox<String> rimsCombo;
    private JCheckBox sunroofCheck;
    private JCheckBox leatherSeatsCheck;
    private JCheckBox gpsCheck;
    private JCheckBox soundSystemCheck;
    private JCheckBox absCheck;
    private JCheckBox airbagsCheck;
    private JCheckBox rearCameraCheck;
    private JLabel basePriceLabel;
    private JLabel totalPriceLabel;
    private JButton buildButton;
    private JButton resetButton;
    private JButton sendToEditorButton;
    private final List<Car> orderedCars;
    private DefaultListModel<String> ordersListModel;
    private JList<String> ordersList;
    private Consumer<String> sendToEditorCallback;

    private static final String[] COLORS = {
            "White", "Black", "Silver", "Red", "Blue", "Green", "Yellow", "Orange", "Gray"
    };

    private static final String[] RIMS = {
            "Standard Steel", "Alloy 17\"", "Alloy 18\"", "Alloy 19\"", "Chrome 18\"", "Chrome 20\""
    };

    public CarConfigurationPanel() {
        orderedCars = new ArrayList<>();
        initializeComponents();
        createLayout();
        setupEventHandlers();
        updateEngineAndTransmissionOptions();
        updatePrice();
    }

    public void setSendToEditorCallback(Consumer<String> callback) {
        this.sendToEditorCallback = callback;
    }

    private void initializeComponents() {
        modelCombo = new JComboBox<>(CarModel.values());
        modelCombo.setToolTipText("Select a car model");

        engineCombo = new JComboBox<>();
        transmissionCombo = new JComboBox<>();

        colorCombo = new JComboBox<>(COLORS);
        rimsCombo = new JComboBox<>(RIMS);
        sunroofCheck = new JCheckBox("Sunroof (+$1,500)");

        leatherSeatsCheck = new JCheckBox("Leather Seats (+$2,000)");
        gpsCheck = new JCheckBox("GPS Navigation (+$800)");
        soundSystemCheck = new JCheckBox("Premium Sound System (+$1,200)");

        absCheck = new JCheckBox("ABS Braking (+$500)");
        airbagsCheck = new JCheckBox("Airbags (+$400)");
        airbagsCheck.setSelected(true); // Default safety feature
        rearCameraCheck = new JCheckBox("Rear Camera (+$700)");

        basePriceLabel = new JLabel("Base Price: $0");
        basePriceLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        totalPriceLabel = new JLabel("Total: $0");
        totalPriceLabel.setFont(new Font("Arial", Font.BOLD, 18));
        totalPriceLabel.setForeground(new Color(0, 100, 0));

        buildButton = new JButton("Build & Order Car");
        buildButton.setFont(new Font("Arial", Font.PLAIN, 14));
        buildButton.setBackground(new Color(46, 125, 50));
        buildButton.setFocusPainted(false);

        resetButton = new JButton("Reset");
        resetButton.setFocusPainted(false);

        sendToEditorButton = new JButton("Send to Document Editor");
        sendToEditorButton.setFont(new Font("Arial", Font.PLAIN, 12));
        sendToEditorButton.setBackground(new Color(33, 150, 243));
        sendToEditorButton.setFocusPainted(false);
        sendToEditorButton.setToolTipText("Send current configuration to Document Editor tab");

        ordersListModel = new DefaultListModel<>();
        ordersList = new JList<>(ordersListModel);
        ordersList.setFont(new Font("Arial", Font.PLAIN, 12));
    }

    private void createLayout() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel configPanel = createConfigurationPanel();
        JPanel ordersPanel = createOrdersPanel();

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, configPanel, ordersPanel);
        splitPane.setResizeWeight(0.6);
        splitPane.setOneTouchExpandable(true);

        add(splitPane, BorderLayout.CENTER);
    }

    private JPanel createConfigurationPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        JPanel sectionsPanel = new JPanel();
        sectionsPanel.setLayout(new BoxLayout(sectionsPanel, BoxLayout.Y_AXIS));
        sectionsPanel.add(createModelSection());
        sectionsPanel.add(Box.createVerticalStrut(10));
        sectionsPanel.add(createEngineSection());
        sectionsPanel.add(Box.createVerticalStrut(10));
        sectionsPanel.add(createExteriorSection());
        sectionsPanel.add(Box.createVerticalStrut(10));
        sectionsPanel.add(createInteriorSection());
        sectionsPanel.add(Box.createVerticalStrut(10));
        sectionsPanel.add(createSafetySection());
        sectionsPanel.add(Box.createVerticalStrut(10));
        sectionsPanel.add(createPriceSection());

        JScrollPane scrollPane = new JScrollPane(sectionsPanel);
        scrollPane.setBorder(new TitledBorder("Configure Your Car"));
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        buttonPanel.add(resetButton);
        buttonPanel.add(buildButton);
        buttonPanel.add(sendToEditorButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createModelSection() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new TitledBorder("1. Select Model"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Car Model:"), gbc);

        gbc.gridx = 1; gbc.weightx = 1.0;
        panel.add(modelCombo, gbc);

        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, panel.getPreferredSize().height));
        return panel;
    }

    private JPanel createEngineSection() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new TitledBorder("2. Engine & Transmission"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Engine:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        panel.add(engineCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panel.add(new JLabel("Transmission:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        panel.add(transmissionCombo, gbc);

        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, panel.getPreferredSize().height));
        return panel;
    }

    private JPanel createExteriorSection() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new TitledBorder("3. Exterior Options"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Color:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        panel.add(colorCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panel.add(new JLabel("Rims:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        panel.add(rimsCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        panel.add(sunroofCheck, gbc);

        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, panel.getPreferredSize().height));
        return panel;
    }

    private JPanel createInteriorSection() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new TitledBorder("4. Interior Features"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(3, 5, 3, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridx = 0; gbc.weightx = 1.0;

        gbc.gridy = 0;
        panel.add(leatherSeatsCheck, gbc);
        gbc.gridy = 1;
        panel.add(gpsCheck, gbc);
        gbc.gridy = 2;
        panel.add(soundSystemCheck, gbc);

        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, panel.getPreferredSize().height));
        return panel;
    }

    private JPanel createSafetySection() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new TitledBorder("5. Safety Features"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(3, 5, 3, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridx = 0; gbc.weightx = 1.0;

        gbc.gridy = 0;
        panel.add(absCheck, gbc);
        gbc.gridy = 1;
        panel.add(airbagsCheck, gbc);
        gbc.gridy = 2;
        panel.add(rearCameraCheck, gbc);

        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, panel.getPreferredSize().height));
        return panel;
    }

    private JPanel createPriceSection() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new TitledBorder("Price Summary"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(basePriceLabel, gbc);

        gbc.gridy = 1;
        panel.add(totalPriceLabel, gbc);

        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, panel.getPreferredSize().height));
        return panel;
    }

    private JPanel createOrdersPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        JScrollPane ordersScroll = new JScrollPane(ordersList);
        ordersScroll.setBorder(new TitledBorder("Completed Orders"));

        panel.add(ordersScroll, BorderLayout.CENTER);

        return panel;
    }

    private void setupEventHandlers() {
        modelCombo.addActionListener(_ -> {
            updateEngineAndTransmissionOptions();
            updatePrice();
        });

        engineCombo.addActionListener(_ -> updatePrice());
        transmissionCombo.addActionListener(_ -> updatePrice());

        rimsCombo.addActionListener(_ -> updatePrice());

        sunroofCheck.addActionListener(_ -> updatePrice());
        leatherSeatsCheck.addActionListener(_ -> updatePrice());
        gpsCheck.addActionListener(_ -> updatePrice());
        soundSystemCheck.addActionListener(_ -> updatePrice());
        absCheck.addActionListener(_ -> updatePrice());
        airbagsCheck.addActionListener(_ -> updatePrice());
        rearCameraCheck.addActionListener(_ -> updatePrice());

        buildButton.addActionListener(_ -> buildCar());
        resetButton.addActionListener(_ -> resetConfiguration());
        sendToEditorButton.addActionListener(_ -> sendToDocumentEditor());
    }

    private void updateEngineAndTransmissionOptions() {
        CarModel selectedModel = (CarModel) modelCombo.getSelectedItem();
        if (selectedModel == null) return;

        engineCombo.removeAllItems();
        for (EngineType engine : selectedModel.getAvailableEngines()) {
            engineCombo.addItem(engine);
        }

        transmissionCombo.removeAllItems();
        for (TransmissionType trans : selectedModel.getAvailableTransmissions()) {
            transmissionCombo.addItem(trans);
        }
    }

    private void updatePrice() {
        CarModel model = (CarModel) modelCombo.getSelectedItem();
        if (model == null) return;

        double basePrice = model.getBasePrice();
        basePriceLabel.setText(String.format("Base Price: $%,.2f", basePrice));

        Car tempCar = buildCarFromCurrentConfig();
        if (tempCar != null) {
            totalPriceLabel.setText(String.format("Total: $%,.2f", tempCar.getTotalPrice()));
        }
    }

    public Car buildCarFromCurrentConfig() {
        CarModel model = (CarModel) modelCombo.getSelectedItem();
        EngineType engine = (EngineType) engineCombo.getSelectedItem();
        TransmissionType transmission = (TransmissionType) transmissionCombo.getSelectedItem();

        if (model == null || engine == null || transmission == null) {
            return null;
        }

        return new Car.Builder(model.getDisplayName(), model.getBasePrice())
                .engineType(engine)
                .transmission(transmission)
                .color((String) colorCombo.getSelectedItem())
                .rims((String) rimsCombo.getSelectedItem())
                .sunroof(sunroofCheck.isSelected())
                .leatherSeats(leatherSeatsCheck.isSelected())
                .gps(gpsCheck.isSelected())
                .soundSystem(soundSystemCheck.isSelected())
                .abs(absCheck.isSelected())
                .airbags(airbagsCheck.isSelected())
                .rearCamera(rearCameraCheck.isSelected())
                .build();
    }

    private void buildCar() {
        Car car = buildCarFromCurrentConfig();
        if (car != null) {
            orderedCars.add(car);
            ordersListModel.addElement(String.format("#%d: %s", orderedCars.size(), car));

            JOptionPane.showMessageDialog(this,
                    "Car ordered successfully!\n\n" + car,
                    "Order Confirmed",
                    JOptionPane.INFORMATION_MESSAGE);

            resetConfiguration();
        }
    }

    private void sendToDocumentEditor() {
        Car car = buildCarFromCurrentConfig();
        if (car != null) {
            String orderSummary = car.getOrderSummary();

            if (sendToEditorCallback != null) {
                sendToEditorCallback.accept(orderSummary);
                JOptionPane.showMessageDialog(this,
                        "Car configuration sent to Document Editor!\nSwitch to the Document Editor tab to view and save.",
                        "Sent Successfully",
                        JOptionPane.INFORMATION_MESSAGE);
            }
            else {
                JOptionPane.showMessageDialog(this,
                        "Document Editor connection not available.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void resetConfiguration() {
        modelCombo.setSelectedIndex(0);
        colorCombo.setSelectedIndex(0);
        rimsCombo.setSelectedIndex(0);
        sunroofCheck.setSelected(false);
        leatherSeatsCheck.setSelected(false);
        gpsCheck.setSelected(false);
        soundSystemCheck.setSelected(false);
        absCheck.setSelected(false);
        airbagsCheck.setSelected(true);
        rearCameraCheck.setSelected(false);

        updateEngineAndTransmissionOptions();
        updatePrice();
    }

}