package util;

import backend.ShoppingCart;
import ui.CheckoutSplitPage;
import ui.ShoppingCartPage;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;

public class NavigationManager {
    private JFrame mainFrame;
    private HashMap<String, JPanel> pages = new HashMap<>();

    public NavigationManager() {
        mainFrame = new JFrame("POS System");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(900, 600);
        mainFrame.setLocationRelativeTo(null);
        mainFrame.setLayout(new CardLayout());
    }

    public void addPage(String name, JPanel panel) {
        pages.put(name, panel);
        mainFrame.add(panel, name);
        mainFrame.revalidate();
        mainFrame.repaint();
    }

    public void navigate(String pageName) {
        CardLayout c1 = (CardLayout) mainFrame.getContentPane().getLayout();
        c1.show(mainFrame.getContentPane(), pageName);
        mainFrame.repaint();
    }

    public void resize(int w, int h) {
        mainFrame.setSize(w, h);
        mainFrame.setLocationRelativeTo(null);
    }

    public JFrame getMainFrame() {
        return mainFrame;
    }
    public void openCartPage(ShoppingCart cart) {
        // Remove old page if it exists
        if (pages.containsKey("cart")) {
            mainFrame.remove(pages.get("cart"));
        }

        // Build a fresh cart page
        ShoppingCartPage newPage = new ShoppingCartPage(this, cart);
        pages.put("cart", newPage);
        mainFrame.add(newPage, "cart");

        // Show it
        CardLayout c1 = (CardLayout) mainFrame.getContentPane().getLayout();
        c1.show(mainFrame.getContentPane(), "cart");

        mainFrame.revalidate();
        mainFrame.repaint();
    }

    public void openCheckoutPage(ShoppingCart cart) {
        if (pages.containsKey("checkout")) {
            mainFrame.remove(pages.get("checkout"));
        }

        CheckoutSplitPage checkoutPage = new CheckoutSplitPage(this, cart);
        pages.put("checkout", checkoutPage);
        mainFrame.add(checkoutPage, "checkout");

        CardLayout c1 = (CardLayout) mainFrame.getContentPane().getLayout();
        c1.show(mainFrame.getContentPane(), "checkout");

        mainFrame.revalidate();
        mainFrame.repaint();
    }

    public JPanel getPage(String name) {
        return pages.get(name);
    }

}
