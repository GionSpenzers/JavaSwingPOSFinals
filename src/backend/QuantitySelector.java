package backend;

import ui.items.CakePage;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class QuantitySelector extends JPanel {
    private int quantity = 1;
    private final JLabel qtyLabel;
    private ActionListener listener;

    public QuantitySelector() {
        setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
        JButton minusBtn = new JButton("-");
        JButton plusBtn = new JButton("+");
        qtyLabel = new JLabel(String.valueOf(quantity), SwingConstants.CENTER);
        qtyLabel.setFont(new Font("Arial", Font.BOLD, 18));
        qtyLabel.setPreferredSize(new Dimension(40, 30));

        minusBtn.addActionListener(e -> {
            if (quantity > 1) {
                quantity--;
                qtyLabel.setText(String.valueOf(quantity));
                if (listener != null) listener.actionPerformed(e);
            }
        });

        plusBtn.addActionListener(e -> {
            quantity++;
            qtyLabel.setText(String.valueOf(quantity));
            if (listener != null) listener.actionPerformed(e);
        });

        add(minusBtn);
        add(qtyLabel);
        add(plusBtn);
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int q) {
        this.quantity = Math.max(1, q);
        qtyLabel.setText(String.valueOf(this.quantity));
        if (listener != null) listener.actionPerformed(null);
    }

    public void addQuantityListener(ActionListener l) {
        this.listener = l;
    }

    public static int showDialog(Component parent, String title) {
        QuantitySelector selector = new QuantitySelector();

        int result = JOptionPane.showOptionDialog(
                parent,
                selector,
                title,
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                null,
                null
        );

        if (result == JOptionPane.OK_OPTION) {
            return selector.getQuantity();
        } else {
            return 0; // user cancelled
        }
    }
}
