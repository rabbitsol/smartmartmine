package GUI;

public class App {
    package GUI;

import Management.*;
import Model.*;
import java.awt.*;
import java.io.IOException;
import java.nio.file.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

    class App {
        static final InventoryManager inventory = new InventoryManager();
        static final ShoppingCart cart = new ShoppingCart(inventory);
        static final FileManager files = new FileManager();

        static DefaultTableModel model(String... columns) {
            return new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) { return false; }
            };
        }

        static void fillProducts(DefaultTableModel m) {
            m.setRowCount(0);
            for (Product p : inventory.getAllProducts()) {
                m.addRow(new Object[]{p.getProductID(), p.getProductName(), p.getCategory(),
                        p.getProductPrice(), p.getStockQuantity()});
            }
        }

        static void nav(JPanel current, JButton home, JButton products, JButton sale, JButton orders) {
            home.addActionListener(e -> show(current, new dashboardForm().mainPanel, "Home"));
            products.addActionListener(e -> show(current, new productForm().mainPanel, "Products"));
            sale.addActionListener(e -> show(current, new shoppingForm().mainPanel, "New Sale"));
            orders.addActionListener(e -> showOrders(current));
        }

        static void show(JPanel current, JPanel next, String title) {
            JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(current);
            frame.setTitle("Smart Mart - " + title);
            frame.setContentPane(next);
            frame.revalidate();
        }

        static String orderText() {
            try {
                Path file = Paths.get("Orders.txt");
                return Files.exists(file) ? new String(Files.readAllBytes(file)) : "";
            } catch (IOException e) {
                return "";
            }
        }

        static int totalOrders() {
            return (int) orderText().lines().filter(l -> l.startsWith("Order ID:")).count();
        }

        static void showOrders(JPanel parent) {
            String text = orderText().isEmpty() ? "Abhi koi order nahi." : orderText();
            JTextArea area = new JTextArea(text, 18, 35);
            area.setEditable(false);
            JOptionPane.showMessageDialog(parent, new JScrollPane(area), "Orders", JOptionPane.PLAIN_MESSAGE);
        }

        static double discount(double subtotal) {
            return subtotal >= 5000 ? subtotal * 10 / 100 : 0;
        }

        /* Jin components ka field name nahi, unhein text ya type se dhoondta hai */
        static JLabel label(Container c, String text) {
            for (Component child : c.getComponents()) {
                if (child instanceof JLabel && text.equals(((JLabel) child).getText())) return (JLabel) child;
                if (child instanceof Container) {
                    JLabel found = label((Container) child, text);
                    if (found != null) return found;
                }
            }
            return null;
        }

        static JTextField textField(Container c) {
            for (Component child : c.getComponents()) {
                if (child instanceof JTextField) return (JTextField) child;
                if (child instanceof Container) {
                    JTextField found = textField((Container) child);
                    if (found != null) return found;
                }
            }
            return null;
        }
    }
}
