package GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class dashboardForm {
    public JPanel mainPanel;
    private JPanel menuPanel, navPanel, contentPanel, statusPanel;
    private JButton btnHome, btnProducts, btnSale, btnReports, btnNewSale, btnAddProduct;
    private JLabel lblStats;
    private JTable tblStock;

    public dashboardForm() {
        DefaultTableModel model = App.model("ID", "Product", "Category", "Price (Rs.)", "Stock");
        App.fillProducts(model);
        tblStock.setModel(model);
        tblStock.setRowHeight(26);
        lblStats.setText("Products: " + App.inventory.getTotalProducts()
                + "     Items in Stock: " + App.inventory.getAvailableStock()
                + "     Orders: " + App.totalOrders());

        App.nav(mainPanel, btnHome, btnProducts, btnSale, btnReports);
        btnAddProduct.addActionListener(e -> App.show(mainPanel, new productForm().mainPanel, "Products"));
        btnNewSale.addActionListener(e -> App.show(mainPanel, new shoppingForm().mainPanel, "New Sale"));
    }

    public void showWindow() {
        JFrame frame = new JFrame("Smart Mart - Home");
        frame.setContentPane(mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 550);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}