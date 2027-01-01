package GUI;

import Model.*;
import java.util.regex.Pattern;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

public class productForm {
    JPanel mainPanel;
    private JPanel menuPanel, navPanel, contentPanel, statusPanel, formPanel, listPanel, buttonPanel;
    private JButton btnHome, btnProducts, btnSale, btnReports, btnAdd, btnUpdate, btnDelete;
    private JTextField txtID, txtName, txtPrice, txtStock, txtSearch;
    private JComboBox<String> cmbCategory;
    private JTable tblProducts;
    private final DefaultTableModel model = App.model("ID", "Product", "Category", "Price (Rs.)", "Stock");

    public productForm() {
        cmbCategory.setModel(new DefaultComboBoxModel<>(new String[]{"Electronics", "Grocery", "Stationery"}));
        App.fillProducts(model);
        tblProducts.setModel(model);
        tblProducts.setRowHeight(26);
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
        tblProducts.setRowSorter(sorter);
        txtSearch.getDocument().addDocumentListener(new DocumentListener() {
            private void filter() {
                sorter.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(txtSearch.getText())));
            }
            public void insertUpdate(DocumentEvent e) { filter(); }
            public void removeUpdate(DocumentEvent e) { filter(); }
            public void changedUpdate(DocumentEvent e) { filter(); }
        });
        tblProducts.getSelectionModel().addListSelectionListener(e -> {
            int view = tblProducts.getSelectedRow();
            if (view < 0) return;
            int row = tblProducts.convertRowIndexToModel(view);
            txtID.setText(model.getValueAt(row, 0).toString());
            txtName.setText(model.getValueAt(row, 1).toString());
            cmbCategory.setSelectedItem(model.getValueAt(row, 2));
            txtPrice.setText(model.getValueAt(row, 3).toString());
            txtStock.setText(model.getValueAt(row, 4).toString());
        });
        btnAdd.addActionListener(e -> save(true));
        btnUpdate.addActionListener(e -> save(false));
        btnDelete.addActionListener(e -> delete());
        App.nav(mainPanel, btnHome, btnProducts, btnSale, btnReports);
    }

    private void save(boolean isNew) {
        try {
            int id = Integer.parseInt(txtID.getText().trim());
            String name = txtName.getText().trim();
            int price = Integer.parseInt(txtPrice.getText().trim());
            int stock = Integer.parseInt(txtStock.getText().trim());
            String category = (String) cmbCategory.getSelectedItem();
            Product p = category.equals("Electronics") ? new Electronics(id, name, price, stock)
                    : category.equals("Grocery") ? new Grocery(id, name, price, stock)
                    : new Stationery(id, name, price, stock);
            boolean done = isNew ? App.inventory.addProduct(p) : App.inventory.updateProduct(id, p);
            if (done) App.fillProducts(model);
            else message(isNew ? "Yeh ID pehle se hai." : "Yeh ID nahi mili.");
        } catch (IllegalArgumentException ex) {
            message("Sab fields sahi bharein. ID, Price aur Stock number hon.");
        }
    }

    private void delete() {
        try {
            int id = Integer.parseInt(txtID.getText().trim());
            if (JOptionPane.showConfirmDialog(mainPanel, "Delete karna hai?", "Delete",
                    JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
            if (App.inventory.deleteProduct(id)) {
                App.cart.removefromCart(id);
                App.fillProducts(model);
            } else message("Yeh ID nahi mili.");
        } catch (NumberFormatException ex) {
            message("Pehle product select karein.");
        }
    }

    private void message(String text) {
        JOptionPane.showMessageDialog(mainPanel, text);
    }
}