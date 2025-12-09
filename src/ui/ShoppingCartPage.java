package ui;

import backend.Product;
import backend.ShoppingCart;
import backend.QuantitySelector;
import util.NavigationManager;


import javax.swing.*;
import java.awt.*;
import java.util.List;


public class ShoppingCartPage extends JPanel {
    private final ShoppingCart cart;
    private final NavigationManager nav;
    private JPanel itemsPanel;
    private JLabel subtotalLabel;


    public ShoppingCartPage(NavigationManager nav, ShoppingCart cart) {
        this.cart = cart;
        this.nav = nav;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 20, 20));


        // title
        JLabel title = new JLabel("Shopping Cart", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(title, BorderLayout.NORTH);

        // --- Items Panel ---
        itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));

        JScrollPane scrollPane = new JScrollPane(itemsPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        add(scrollPane, BorderLayout.CENTER);


        // --- Bottom panel: subtotal + buttons ---
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        // Subtotal on the right
        subtotalLabel = new JLabel("Subtotal: ₱" + cart.getTotalPrice(), SwingConstants.RIGHT);
        subtotalLabel.setFont(new Font("Arial", Font.BOLD, 18));
        bottomPanel.add(subtotalLabel, BorderLayout.NORTH);

        // Buttons: Clear and Order
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        JButton backButton = new JButton("Back to Menu");
        JButton clearButton = new JButton("Clear");
        JButton checkoutButton = new JButton("Check Out");

        backButton.setPreferredSize(new Dimension(150, 40));
        backButton.setFont(new Font("Arial", Font.PLAIN, 18));
        clearButton.setPreferredSize(new Dimension(120, 40));
        clearButton.setFont(new Font("Arial", Font.PLAIN, 18));
        checkoutButton.setPreferredSize(new Dimension(120, 40));
        checkoutButton.setFont(new Font("Arial", Font.PLAIN, 18));

        // action listeners
        backButton.addActionListener(e -> nav.navigate("menu"));
        clearButton.addActionListener(e -> {
            int result = JOptionPane.showConfirmDialog(
                    this,
                    "Do you want to clear your cart?",
                    "Confirm Clear",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );
            if (result == JOptionPane.YES_OPTION) {
                cart.clear();
                refreshItems();
            }
        });
        checkoutButton.addActionListener(e -> {nav.openCheckoutPage(cart);});



        buttonPanel.add(backButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(checkoutButton);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);
        refreshItems(); // populate items
    }

    public void refreshItems() {
        itemsPanel.removeAll();

        List<ShoppingCart.CartItem> items = cart.getItems();
        for (ShoppingCart.CartItem item : items) {
            itemsPanel.add(createCartRow(item));
            itemsPanel.add(Box.createVerticalStrut(10)); // spacing between rows
        }

        subtotalLabel.setText("Subtotal: ₱" + String.format("%.2f", cart.getTotalPrice()));

        itemsPanel.revalidate();
        itemsPanel.repaint();

        System.out.println("Refreshing cart items, count=" + cart.getItems().size());
    }

    private JPanel createCartRow(ShoppingCart.CartItem item) {
        JPanel row = new JPanel(new BorderLayout());
        row.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));

        Product product = item.getProduct();

        // --- Left panel: Image + Name + Delete ---
        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));

        // Product image
        JLabel imgLabel = new JLabel(new ImageIcon(new ImageIcon(product.getImagePath())
                .getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH)));

        // Name + Delete button stacked vertically
        JPanel nameDeletePanel = new JPanel();
        nameDeletePanel.setLayout(new BoxLayout(nameDeletePanel, BoxLayout.Y_AXIS));
        nameDeletePanel.setAlignmentY(Component.CENTER_ALIGNMENT);

        JLabel nameLabel = new JLabel(product.getName());
        nameLabel.setFont(new Font("Arial", Font.BOLD, 16));

        JButton deleteButton = new JButton("Delete");
        deleteButton.setFont(new Font("Arial", Font.PLAIN, 12));
        deleteButton.setPreferredSize(new Dimension(80, 25));
        deleteButton.addActionListener(e -> {
            int result = JOptionPane.showConfirmDialog(
                    this, "Do you want to delete " + product.getName() + " from your cart?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );
            if (result == JOptionPane.YES_OPTION) {
                cart.removeProduct(product);
                refreshItems();
            }
        });

        nameDeletePanel.add(nameLabel);
        nameDeletePanel.add(Box.createVerticalStrut(5));
        nameDeletePanel.add(deleteButton);

        leftPanel.add(imgLabel);
        leftPanel.add(nameDeletePanel);
        row.add(leftPanel, BorderLayout.WEST);

        // --- Right panel: Quantity (top) + Price (bottom) ---
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Quantity label
        JLabel quantityLabel = new JLabel("Quantity:");
        quantityLabel.setFont(new Font("Arial", Font.BOLD, 16));
        quantityLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Quantity selector
        QuantitySelector qtySelector = new QuantitySelector();
        qtySelector.setQuantity(item.getQuantity());
        qtySelector.setAlignmentX(Component.CENTER_ALIGNMENT);
        qtySelector.addQuantityListener(e -> {
            cart.updateQuantity(product, qtySelector.getQuantity());
            refreshItems(); // refresh subtotal & price
        });

        // Price label
        JLabel priceLabel = new JLabel("Price: ₱" + String.format("%.2f", item.getTotalPrice()));
        priceLabel.setFont(new Font("Arial", Font.BOLD, 16));
        priceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Add to right panel
        rightPanel.add(quantityLabel);
        rightPanel.add(Box.createVerticalStrut(5));
        rightPanel.add(qtySelector);
        rightPanel.add(Box.createVerticalStrut(10));
        rightPanel.add(priceLabel);

        row.add(rightPanel, BorderLayout.EAST);

        return row;
    }
}
