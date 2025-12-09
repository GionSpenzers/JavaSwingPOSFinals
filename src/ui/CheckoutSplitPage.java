package ui;

import backend.Product;
import backend.ShoppingCart;
import backend.ShoppingCart.CartItem;
import util.NavigationManager;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class CheckoutSplitPage extends JPanel {
    private final ShoppingCart cart;
    private final NavigationManager nav;

    private JPanel cartItemsPanel;
    private JLabel subtotalLabel;
    private JLabel shippingLabel;
    private JLabel vatLabel;
    private JLabel totalLabel;

    private final double SHIPPING_COST = 40.0;
    private final double VAT_RATE = 0.12;

    public CheckoutSplitPage(NavigationManager nav, ShoppingCart cart) {
        this.nav = nav;
        this.cart = cart;

        setLayout(new BorderLayout());

        // --- Split pane ---
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setResizeWeight(0.5);

        // Left: Checkout form
        JPanel leftWrapper = new JPanel(new BorderLayout());
        leftWrapper.add(new CheckoutPage(nav, cart), BorderLayout.CENTER);
        leftWrapper.setPreferredSize(new Dimension(500, 800)); // FIXED WIDTH
        splitPane.setLeftComponent(leftWrapper);

        // Right: Order Summary
        JPanel rightPanel = new JPanel(new BorderLayout(10, 10));
        rightPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel cartTitle = new JLabel("Order Summary", SwingConstants.CENTER);
        cartTitle.setFont(new Font("Arial", Font.BOLD, 20));
        rightPanel.add(cartTitle, BorderLayout.NORTH);

        cartItemsPanel = new JPanel();
        cartItemsPanel.setLayout(new BoxLayout(cartItemsPanel, BoxLayout.Y_AXIS));
        JScrollPane scrollPane = new JScrollPane(cartItemsPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        rightPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel costPanel = new JPanel();
        costPanel.setLayout(new BoxLayout(costPanel, BoxLayout.Y_AXIS));
        subtotalLabel = new JLabel();
        shippingLabel = new JLabel();
        vatLabel = new JLabel();
        totalLabel = new JLabel();
        totalLabel.setFont(new Font("Arial", Font.BOLD, 20));
        costPanel.add(subtotalLabel);
        costPanel.add(shippingLabel);
        costPanel.add(vatLabel);
        costPanel.add(Box.createVerticalStrut(10));
        costPanel.add(totalLabel);
        rightPanel.add(costPanel, BorderLayout.SOUTH);

        splitPane.setRightComponent(rightPanel);
        add(splitPane, BorderLayout.CENTER);

        refreshCartSummary();
    }

    public void refreshCartSummary() {
        cartItemsPanel.removeAll();

        List<CartItem> items = cart.getItems();
        for (CartItem item : items) {
            cartItemsPanel.add(createCartItemPanel(item));
            cartItemsPanel.add(Box.createVerticalStrut(5));
        }

        double subtotal = cart.getTotalPrice();
        double vat = subtotal * VAT_RATE;
        double total = subtotal + vat + SHIPPING_COST;

        subtotalLabel.setText(String.format("Subtotal: ₱%.2f", subtotal));
        shippingLabel.setText(String.format("Shipping: ₱%.2f", SHIPPING_COST));
        vatLabel.setText(String.format("VAT (12%%): ₱%.2f", vat));
        totalLabel.setText(String.format("Total: ₱%.2f", total));

        cartItemsPanel.revalidate();
        cartItemsPanel.repaint();
        System.out.println("Cart item count (CheckoutSplitPage): " + cart.getItems().size());
    }

    private JPanel createCartItemPanel(ShoppingCart.CartItem item) {
        JPanel row = new JPanel(new BorderLayout());
        row.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
        row.setMinimumSize(new Dimension(0, 80));
        row.setPreferredSize(new Dimension(0, 80));

        JLabel imgLabel = new JLabel(new ImageIcon(
                new ImageIcon(item.getProduct().getImagePath()).getImage()
                        .getScaledInstance(60, 60, Image.SCALE_SMOOTH))
        );
        row.add(imgLabel, BorderLayout.WEST);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        JLabel nameLabel = new JLabel(item.getProduct().getName());
        nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        JLabel qtyLabel = new JLabel("Quantity: " + item.getQuantity());
        centerPanel.add(nameLabel);
        centerPanel.add(qtyLabel);
        row.add(centerPanel, BorderLayout.CENTER);

        JLabel priceLabel = new JLabel("₱" + String.format("%.2f", item.getTotalPrice()));
        priceLabel.setFont(new Font("Arial", Font.BOLD, 14));
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        rightPanel.add(priceLabel);
        row.add(rightPanel, BorderLayout.EAST);

        return row;
    }
}
