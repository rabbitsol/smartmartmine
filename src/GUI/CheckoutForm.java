package GUI;

import Model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class CheckoutForm {
    JPanel mainPanel;
    private JPanel navPanel, contentPanel, statusPanel, menuPanel;
    private JButton btnHome, btnProducts, btnSale, btnReports, backButton, confirmOrderButton;
    private JTable table1;
    private final JTextField nameField;

    public CheckoutForm() {
        nameField = App.textField(mainPanel);
        btnReports.setText("Orders");

        DefaultTableModel model = App.model("Item", "Qty", "Amount");
        for (CartItem i : App.cart.getCartItems()) {
            model.addRow(new Object[]{i.getProduct().getProductName(), i.getQuantity(), i.getTotalItem()});
        }
        table1.setModel(model);
        table1.setRowHeight(26);

        double subtotal = App.cart.calculateSubtotal();
        double discount = App.discount(subtotal);
        set("Order ID:ORD-001", "Order ID: (confirm par milegi)");
        set("Subtotal:", "Subtotal: " + subtotal);
        set("Discount:", "Discount: " + discount);
        set("Total(Rs):", "Total(Rs): " + (subtotal - discount));

        confirmOrderButton.addActionListener(e -> confirm());
        backButton.addActionListener(e -> App.show(mainPanel, new shoppingForm().mainPanel, "New Sale"));
        App.nav(mainPanel, btnHome, btnProducts, btnSale, btnReports);
    }

    private void set(String oldText, String newText) {
        JLabel label = App.label(mainPanel, oldText);
        if (label != null) label.setText(newText);
    }

    private void confirm() {
        String name = nameField == null ? "" : nameField.getText().trim();
        if (name.isEmpty() || App.cart.getCartItems().isEmpty()) {
            message("Customer name likhein aur bill khali na ho.");
            return;
        }
        for (CartItem i : App.cart.getCartItems()) {
            Product p = App.inventory.searchProduct(i.getProduct().getProductID());
            if (p == null || i.getQuantity() > p.getStockQuantity()) {
                message("Stock badal gaya hai. Bill dobara banayein.");
                return;
            }
        }
        Order order = new Order(name, App.cart.getCartItems());
        App.files.saveOrder(order);

        // cart clear hone se pehle receipt banani zaroori hai
        StringBuilder receipt = new StringBuilder("SMART MART\nSales Receipt\n\nOrder ID: "
                + order.getOrderID() + "\nCustomer: " + name + "\n");
        for (CartItem i : App.cart.getCartItems()) {
            receipt.append("\n").append(i.getProduct().getProductName()).append(" x ")
                    .append(i.getQuantity()).append("   ").append(i.getTotalItem());
            Product p = App.inventory.searchProduct(i.getProduct().getProductID());
            p.setStockQuantity(p.getStockQuantity() - i.getQuantity());
            App.inventory.updateProduct(p.getProductID(), p);
        }
        receipt.append("\n\nSubtotal: ").append(order.getSubtotal())
                .append("\nDiscount: ").append(order.getDiscount())
                .append("\nTOTAL Rs.: ").append(order.getGrandTotal())
                .append("\n\nThank you for Shopping");
        App.cart.clearCartItems();
        App.show(mainPanel, new Receiptform(receipt.toString()).mainPanel, "Receipt");
    }

    private void message(String text) {
        JOptionPane.showMessageDialog(mainPanel, text);
    }
}