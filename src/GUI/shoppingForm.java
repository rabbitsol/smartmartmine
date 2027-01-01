package GUI;

import Model.*;
import java.util.regex.Pattern;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

public class shoppingForm {
    JPanel mainPanel;
    private JPanel navPanel, contentPanel, statusPanel, menuPanel;
    private JButton btnHome, btnProducts, btnSale, btnReports;
    private JTable table1, table2;
    private JTextField textField1, textField2;
    private JButton addToBillButton, removeItemButton, checkoutButton;
    private final DefaultTableModel items = App.model("ID", "Product", "Category", "Price (Rs.)", "Stock");
    private final DefaultTableModel bill = App.model("Item", "Qty", "Amount");
    private final JLabel subtotalLabel, discountLabel, totalLabel;

    public shoppingForm() {
        subtotalLabel = App.label(mainPanel, "12");
        discountLabel = App.label(mainPanel, "13");
        totalLabel = App.label(mainPanel, "3490");
        JLabel caption = App.label(mainPanel, "Discount 5%");
        if (caption != null) caption.setText("Discount");

        App.fillProducts(items);
        table1.setModel(items);
        table1.setRowHeight(26);
        table2.setModel(bill);
        table2.setRowHeight(26);
        textField2.setText("1");
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(items);
        table1.setRowSorter(sorter);
        textField1.getDocument().addDocumentListener(new DocumentListener() {
            private void filter() {
                sorter.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(textField1.getText())));
            }
            public void insertUpdate(DocumentEvent e) { filter(); }
            public void removeUpdate(DocumentEvent e) { filter(); }
            public void changedUpdate(DocumentEvent e) { filter(); }
        });
        addToBillButton.addActionListener(e -> add());
        removeItemButton.addActionListener(e -> remove());
        checkoutButton.addActionListener(e -> {
            if (App.cart.getCartItems().isEmpty()) message("Bill khali hai.");
            else App.show(mainPanel, new CheckoutForm().mainPanel, "Checkout");
        });
        App.nav(mainPanel, btnHome, btnProducts, btnSale, btnReports);
        refresh();
    }

    private void add() {
        int view = table1.getSelectedRow();
        if (view < 0) {
            message("Pehle product select karein.");
            return;
        }
        Product p = App.inventory.searchProduct((Integer) items.getValueAt(table1.convertRowIndexToModel(view), 0));
        try {
            int qty = Integer.parseInt(textField2.getText().trim());
            int inCart = 0;
            for (CartItem i : App.cart.getCartItems()) {
                if (i.getProduct().getProductID() == p.getProductID()) inCart = i.getQuantity();
            }
            if (qty <= 0 || qty + inCart > p.getStockQuantity()) message("Quantity sahi nahi ya stock kam hai.");
            else App.cart.addtoCart(p, qty);
        } catch (NumberFormatException ex) {
            message("Qty mein number likhein.");
        }
        refresh();
    }

    private void remove() {
        int row = table2.getSelectedRow();
        if (row < 0) return;
        App.cart.removefromCart(App.cart.getCartItems().get(row).getProduct().getProductID());
        refresh();
    }

    private void refresh() {
        bill.setRowCount(0);
        for (CartItem i : App.cart.getCartItems()) {
            bill.addRow(new Object[]{i.getProduct().getProductName(), i.getQuantity(), i.getTotalItem()});
        }
        double subtotal = App.cart.calculateSubtotal();
        double discount = App.discount(subtotal);
        if (subtotalLabel != null) subtotalLabel.setText(String.valueOf(subtotal));
        if (discountLabel != null) discountLabel.setText(String.valueOf(discount));
        if (totalLabel != null) totalLabel.setText(String.valueOf(subtotal - discount));
    }

    private void message(String text) {
        JOptionPane.showMessageDialog(mainPanel, text);
    }
}