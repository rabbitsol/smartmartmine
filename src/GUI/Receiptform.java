package GUI;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.print.PrinterException;
import javax.swing.*;

public class Receiptform {
    JPanel mainPanel;
    private JPanel navPanel, contentPanel, statusPanel, menuPanel;
    private JButton btnHome, btnProducts, btnSale, btnReports, printButton, closeButton;

    public Receiptform(String receipt) {
        JTextArea area = new JTextArea(receipt);
        area.setEditable(false);
        area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 15));

        // design wale fixed labels ki jagah asal receipt
        JLabel heading = App.label(mainPanel, "SMART MART");
        if (heading != null) {
            Container box = heading.getParent();
            box.removeAll();
            box.setLayout(new BorderLayout());
            JScrollPane scroll = new JScrollPane(area);
            scroll.setPreferredSize(new Dimension(380, 320));
            box.add(scroll);
        }
        printButton.addActionListener(e -> {
            try {
                area.print();
            } catch (PrinterException ex) {
                JOptionPane.showMessageDialog(mainPanel, "Print nahi ho saka.");
            }
        });
        closeButton.addActionListener(e -> App.show(mainPanel, new dashboardForm().mainPanel, "Home"));
        App.nav(mainPanel, btnHome, btnProducts, btnSale, btnReports);
    }
}