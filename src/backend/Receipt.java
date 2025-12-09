package backend;

import backend.Product;
import java.util.List;
import java.util.*;

public class Receipt {
    private List<ShoppingCart.CartItem> cart; // CartItem stores Product and quantity
    private String name;
    private String email;
    private String phone;
    private String address;
    private String deliveryType; // e.g., Standard, Express
    private String paymentMethod; // e.g., Cash, GCash
    private String gcashNumber; // Only used if paymentMethod is GCash
    private String notes;

    private final double VAT_RATE = 0.12;
    private final double SHIPPING_FEE = 40; // example fixed shipping

    public Receipt(List<ShoppingCart.CartItem> cart, String name, String email, String phone, String address,
                       String deliveryType, String paymentMethod, String gcashNumber, String notes) {
        this.cart = cart;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.deliveryType = deliveryType;
        this.paymentMethod = paymentMethod;
        this.gcashNumber = gcashNumber;
        this.notes = notes;
    }

    public Receipt(List<ShoppingCart.CartItem> cart, Checkout checkout) {
        this(cart,
                checkout.getFullName(),          // you can create a getFullName() in Checkout
                checkout.getEmail(),
                checkout.getPhone(),
                checkout.getFullAddress(),       // getFullAddress() returns house + street + city
                checkout.getDeliveryType().toString(),
                checkout.getPaymentMethod().toString(),
                checkout.getGcashNo(),
                checkout.getNotes()
        );
    }

    public String getFormattedReceipt() {
        StringBuilder sb = new StringBuilder();
        sb.append("Receipt:\n");
        sb.append(String.format("%-20s %5s %15s\n", "Product", "Qty", "Price"));
        sb.append("-------------------------------------------\n");
        // Group items by type
        Map<String, List<ShoppingCart.CartItem>> groupedItems = new LinkedHashMap<>();
        for (ShoppingCart.CartItem item : cart) {
            groupedItems.putIfAbsent(item.getProduct().getProductType(), new ArrayList<>());
            groupedItems.get(item.getProduct().getProductType()).add(item);
        }

        int totalQty = 0;
        double subtotal = 0;

        for (String type : groupedItems.keySet()) {
            sb.append(type).append("\n"); // Product type header

            for (ShoppingCart.CartItem item : groupedItems.get(type)) {
                double amount = item.getQuantity() * item.getProduct().getPrice();
                totalQty += item.getQuantity();
                subtotal += amount;
                // Dash prefix, left-align product name, right-align qty and amount
                sb.append(String.format("%-20s %5d %15.2f\n",
                        item.getProduct().getName(), item.getQuantity(), amount));
            }
            sb.append("\n"); // Empty line between product types
        }

        sb.append("-------------------------------------------\n");
        sb.append(String.format("%-20s %5d %15.2f\n", "Subtotal", totalQty, subtotal));
        sb.append(String.format("%-20s %21.2f\n", "Shipping", 150.0));
        double vat = subtotal * 0.12;
        sb.append(String.format("%-20s %21.2f\n", "VAT (12%)", vat));
        double total = subtotal + 150 + vat;
        sb.append("-------------------------------------------\n");
        sb.append(String.format("%-20s %21.2f\n", "TOTAL", total));
        sb.append("-------------------------------------------\n\n");

        sb.append("Name: ").append(name).append("\n");
        sb.append("Email: ").append(email).append("\n");
        sb.append("Phone: ").append(phone).append("\n");
        sb.append("Address: ").append(address).append("\n");
        sb.append("Delivery Type: ").append(deliveryType).append("\n");
        sb.append("Payment Method: ").append(paymentMethod).append("\n");
        if ("EWALLET".equalsIgnoreCase(paymentMethod)) {
            sb.append("GCash Number: ").append(gcashNumber).append("\n");
        }
        sb.append("Notes: ").append(notes).append("\n");

        return sb.toString();
    }
}
