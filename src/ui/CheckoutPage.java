package ui;

import backend.Checkout;
import backend.ShoppingCart;
import backend.Receipt;
import util.NavigationManager;

import javax.swing.*;
import java.awt.*;

public class CheckoutPage extends JPanel {
    private final NavigationManager nav;
    private final ShoppingCart cart;

    public CheckoutPage(NavigationManager nav, ShoppingCart cart) {
        this.nav = nav;
        this.cart = cart;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // --- Title ---
        JLabel title = new JLabel("Checkout", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        add(title, BorderLayout.NORTH);

        // --- Form panel using GridBagLayout ---
        JPanel formPanel = new JPanel(new GridBagLayout());
        add(formPanel, BorderLayout.CENTER);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        // --- Fields ---
        int row = 0;

        // First Name
        JTextField firstNameField = new JTextField(20);
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("First Name:"), gbc);
        gbc.gridx = 1;
        formPanel.add(firstNameField, gbc);
        row++;

        // Last Name
        JTextField lastNameField = new JTextField(20);
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Last Name:"), gbc);
        gbc.gridx = 1;
        formPanel.add(lastNameField, gbc);
        row++;

        // Email
        JTextField emailField = new JTextField(25);
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        formPanel.add(emailField, gbc);
        row++;

        // Phone
        JTextField phoneField = new JTextField(15);
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1;
        formPanel.add(phoneField, gbc);
        row++;

        // City
        JTextField cityField = new JTextField(20);
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("City:"), gbc);
        gbc.gridx = 1;
        formPanel.add(cityField, gbc);
        row++;

        // House No.
        JTextField houseField = new JTextField(10);
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("House No.:"), gbc);
        gbc.gridx = 1;
        formPanel.add(houseField, gbc);
        row++;

        // Street
        JTextField streetField = new JTextField(25);
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Street:"), gbc);
        gbc.gridx = 1;
        formPanel.add(streetField, gbc);
        row++;

        // Delivery Type
        JComboBox<String> deliveryTypeCombo = new JComboBox<>(new String[]{
                "==Select Delivery type==", "PICKUP", "DELIVERY"
        });
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Delivery Type:"), gbc);
        gbc.gridx = 1;
        formPanel.add(deliveryTypeCombo, gbc);
        row++;

        // Payment Method
        JComboBox<String> paymentMethodCombo = new JComboBox<>(new String[]{
                "==Select Payment Method=="
        });
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Payment Method:"), gbc);
        gbc.gridx = 1;
        formPanel.add(paymentMethodCombo, gbc);
        row++;

        // GCash Number (hidden initially)
        JLabel gcashLabel = new JLabel("GCash Number:");
        JTextField gcashField = new JTextField(20);
        gcashLabel.setVisible(false);
        gcashField.setVisible(false);
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(gcashLabel, gbc);
        gbc.gridx = 1;
        formPanel.add(gcashField, gbc);
        row++;

        // Notes
        JTextArea notesArea = new JTextArea(4, 25);
        JScrollPane notesScroll = new JScrollPane(notesArea);
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Notes:"), gbc);
        gbc.gridx = 1;
        formPanel.add(notesScroll, gbc);
        row++;

        // --- Bottom buttons ---
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton backButton = new JButton("Back to Menu");
        JButton submitButton = new JButton("Submit Order");
        buttonPanel.add(backButton);
        buttonPanel.add(submitButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // --- Listeners ---
        backButton.addActionListener(e -> nav.navigate("menu"));

        // Update payment options based on delivery type
        deliveryTypeCombo.addActionListener(e -> {
            String selected = (String) deliveryTypeCombo.getSelectedItem();
            paymentMethodCombo.removeAllItems();
            paymentMethodCombo.addItem("==Select Payment Method==");
            if ("PICKUP".equals(selected)) {
                paymentMethodCombo.addItem("CASH");
                paymentMethodCombo.addItem("EWALLET");
            } else if ("DELIVERY".equals(selected)) {
                paymentMethodCombo.addItem("COD");
                paymentMethodCombo.addItem("EWALLET");
            }
        });

        // Show/hide GCash field
        paymentMethodCombo.addActionListener(e -> {
            String selected = (String) paymentMethodCombo.getSelectedItem();
            boolean showGCash = "EWALLET".equals(selected);
            gcashLabel.setVisible(showGCash);
            gcashField.setVisible(showGCash);
            formPanel.revalidate();
            formPanel.repaint();
        });

        // Submit button
        submitButton.addActionListener(e -> {
            // Validation

            if (firstNameField.getText().isEmpty() || lastNameField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter your full name.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String email = emailField.getText().trim();
            if (email.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter your email.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!email.contains("@")) {
                JOptionPane.showMessageDialog(this, "Email must contain '@'.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            // Phone validation
            if (phoneField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter your phone number.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (cityField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter your city.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (houseField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter your house number.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (streetField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter your street name.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (deliveryTypeCombo.getSelectedIndex() == 0) {
                JOptionPane.showMessageDialog(this, "Please select a delivery type.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (paymentMethodCombo.getSelectedIndex() == 0) {
                JOptionPane.showMessageDialog(this, "Please select a payment method.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if ("EWALLET".equals(paymentMethodCombo.getSelectedItem()) && gcashField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter your GCash number.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }


            // Create checkout
            Checkout checkout = new Checkout(
                    firstNameField.getText(),
                    lastNameField.getText(),
                    emailField.getText(),
                    phoneField.getText(),
                    cityField.getText(),
                    houseField.getText(),
                    streetField.getText(),
                    Checkout.DeliveryType.valueOf(deliveryTypeCombo.getSelectedItem().toString()),
                    Checkout.PaymentMethod.valueOf(paymentMethodCombo.getSelectedItem().toString()),
                    notesArea.getText(),
                    gcashField.getText()
            );

            // Create receipt using Checkout object
            Receipt receipt = new Receipt(cart.getItems(), checkout);

            JTextArea textArea = new JTextArea(receipt.getFormattedReceipt());
            textArea.setEditable(false);
            textArea.setFont(new Font("Monospaced", Font.PLAIN, 12)); // <-- important
            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setPreferredSize(new Dimension(600, 500));

            int result = JOptionPane.showConfirmDialog(
                    this,
                    scrollPane,
                    "Order Receipt",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.INFORMATION_MESSAGE
            );

            // --- If user presses OK, show success message ---
            if (result == JOptionPane.OK_OPTION) {
                JOptionPane.showMessageDialog(this, "Your order has been successfully submitted!", "Order Success", JOptionPane.INFORMATION_MESSAGE);
                cart.clear();   // clears cart after
                nav.navigate("menu"); // Navigate back to menu or home
            }
        });
    }
}
