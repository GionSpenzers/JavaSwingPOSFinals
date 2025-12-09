package ui.items;

import backend.Product;
import backend.ProductDatabase;
import backend.QuantitySelector;
import backend.ShoppingCart;
import util.NavigationManager;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class IceCreamPage extends JPanel {
    private final NavigationManager nav;
    private final ShoppingCart cart;

    public IceCreamPage(NavigationManager nav, ShoppingCart cart) {
        this.nav = nav;
        this.cart = cart;

        setLayout(new BorderLayout());

        // top element
        JLabel title = new JLabel("ICE CREAM", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        topPanel.add(title, BorderLayout.CENTER);
        add(topPanel, BorderLayout.NORTH);

        // center: 3 buttons
        List<Product> iceCream = ProductDatabase.getIceCream();
        int n = Math.max(1, iceCream.size());

        JPanel gridPanel = new JPanel(new GridLayout(1, n, 20, 0));
        gridPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

        for (Product p : iceCream) {
            // a vertical product card
            JPanel card = new JPanel();
            card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
            card.setOpaque(false);

            // IMAGE BUTTON (fixed 200x200)
            JButton btn = new JButton();
            ImageIcon rawIcon = new ImageIcon(p.getImagePath());
            Image scaledImg = rawIcon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
            btn.setIcon(new ImageIcon(scaledImg));
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            btn.setPreferredSize(new Dimension(200, 200));
            btn.setMaximumSize(new Dimension(200, 200));
            btn.setMinimumSize(new Dimension(200, 200));
            btn.setFocusable(false);
            btn.setBorder(BorderFactory.createEmptyBorder());

            // Click behaviour (replace with quantity dialog / cart logic later)
            btn.addActionListener(e -> {
                int qty = QuantitySelector.showDialog(this, "Enter quantity for " + p.getName());
                if (qty > 0) {
                    cart.addProduct(p, qty);  // <-- this goes to the shared cart
                    JOptionPane.showMessageDialog(this,
                            qty + " x " + p.getName() + " added to cart!",
                            "Added",
                            JOptionPane.INFORMATION_MESSAGE);
                }
            });

            // NAME LABEL
            JLabel nameLabel = new JLabel(p.getName(), SwingConstants.CENTER);
            nameLabel.setFont(new Font("Arial", Font.BOLD, 18));
            nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            // PRICE LABEL
            JLabel priceLabel = new JLabel("₱" + p.getPrice(), SwingConstants.CENTER);
            priceLabel.setFont(new Font("Arial", Font.PLAIN, 16));
            priceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            // Add components with tight spacing so they hug each other
            card.add(btn);
            card.add(Box.createVerticalStrut(5)); // small gap between image and name
            card.add(nameLabel);
            card.add(Box.createVerticalStrut(2)); // tiny gap between name and price
            card.add(priceLabel);

            gridPanel.add(card);
        }

        // scroll pane
        JScrollPane scrollPane = new JScrollPane(gridPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        add(scrollPane, BorderLayout.CENTER);



        // left and right space
        JPanel leftSpace = new JPanel();
        leftSpace.setPreferredSize(new Dimension(100, 0));
        JPanel rightSpace = new JPanel();
        rightSpace.setPreferredSize(new Dimension(100, 0));
        add(leftSpace, BorderLayout.WEST);
        add(rightSpace, BorderLayout.EAST);


        // bottom panel
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JButton backButton = new JButton("Back");
        backButton.setPreferredSize(new Dimension(120, 40));
        backButton.setFont(new Font("Arial", Font.PLAIN, 18));
        backButton.addActionListener(e -> nav.navigate("menu"));
        bottomPanel.add(backButton, BorderLayout.WEST);

        JButton viewCartButton = new JButton("View Cart");
        viewCartButton.setPreferredSize(new Dimension(120, 40));
        viewCartButton.setFont(new Font("Arial", Font.PLAIN, 18));
        viewCartButton.addActionListener(e -> {nav.openCartPage(cart);});
        bottomPanel.add(viewCartButton, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);
    }
}
