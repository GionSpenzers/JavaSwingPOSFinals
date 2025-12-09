package ui;

import backend.ShoppingCart;
import util.NavigationManager;

import javax.swing.*;
import java.awt.*;

public class MenuPage extends JPanel {
    private final ShoppingCart cart;

    public MenuPage(NavigationManager nav, ShoppingCart cart) {
        this.cart = cart;
        setLayout(new BorderLayout());

        // top element
        JLabel title = new JLabel("MENU", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        topPanel.add(title, BorderLayout.CENTER);
        add(topPanel, BorderLayout.NORTH);

        // center
        JPanel centerPanel = new JPanel(new GridLayout(1, 3, 20, 20));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        String[] names = {"Cake", "Donut", "Ice Cream"};
        String[] imagePaths = {
                "asset/icon/cake_promo.png",
                "asset/icon/donut_promo.png",
                "asset/icon/icecream_promo.png"
        };
        String[] targets = {"cake", "donut", "icecream"};

        for (int i = 0; i < names.length; i++) {

            JPanel card = new JPanel();
            card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
            card.setOpaque(false);

            // IMAGE BUTTON
            JButton btn = new JButton();
            ImageIcon rawIcon = new ImageIcon(imagePaths[i]);
            Image scaled = rawIcon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
            btn.setIcon(new ImageIcon(scaled));
            btn.setPreferredSize(new Dimension(200, 200));
            btn.setMaximumSize(new Dimension(200, 200));
            btn.setMinimumSize(new Dimension(200, 200));
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            btn.setBorder(BorderFactory.createEmptyBorder());
            btn.setFocusable(false);

            // BUTTON ACTION LISTENER
            int index = i;
            btn.addActionListener(e -> nav.navigate(targets[index]));

            // NAME LABEL
            JLabel nameLabel = new JLabel(names[i], SwingConstants.CENTER);
            nameLabel.setFont(new Font("Arial", Font.BOLD, 22));
            nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            // assemble card
            card.add(btn);
            card.add(Box.createVerticalStrut(8));
            card.add(nameLabel);

            centerPanel.add(card);
        }

        add(centerPanel, BorderLayout.CENTER);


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

        JButton backButton = new JButton("Logout");
        backButton.setPreferredSize(new Dimension(120, 40));
        backButton.setFont(new Font("Arial", Font.PLAIN, 18));
        backButton.addActionListener(e -> {
            LoginPage loginPage = (LoginPage) nav.getPage("login");
            loginPage.reset();
            cart.clear();

            nav.navigate("login");
            nav.resize(500, 500);
        });
        bottomPanel.add(backButton, BorderLayout.WEST);

        JButton viewCartButton = new JButton("View Cart");
        viewCartButton.setPreferredSize(new Dimension(120, 40));
        viewCartButton.setFont(new Font("Arial", Font.PLAIN, 18));
        viewCartButton.addActionListener(e -> {nav.openCartPage(cart);});
        bottomPanel.add(viewCartButton, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);
    }
}
