package Management;

import Model.Grocery;
import Model.Product;
import Model.Electronics;
import Model.Stationery;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
public class InventoryManager {
    public InventoryManager() {
        loadProducts();
    }
    private  final ArrayList<Product> products = new ArrayList<>();
    public void loadProducts() {
        try {
            File file = new File("Products.txt");
            file.createNewFile();
            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] data = line.split(",");
                int productID = Integer.parseInt(data[0]);
                String productName = data[1];
                String category = data[2];
                int productPrice = Integer.parseInt(data[3]);
                int stockQuantity = Integer.parseInt(data[4]);
                if (category.equals("Electronics")) {
                    products.add(new Electronics(productID, productName, productPrice, stockQuantity));
                } else if (category.equals("Stationery")) {
                    products.add(new Stationery(productID, productName, productPrice, stockQuantity));
                } else if (category.equals("Grocery")) {
                    products.add(new Grocery(productID, productName, productPrice, stockQuantity));
                }
            }
            sc.close();
        } catch (Exception e) {
            System.out.println("Error loading a file");
        }
    }
    public void saveProducts() {
        try {
            FileWriter fw = new FileWriter("Products.txt");
            for (Product p : products) {
                fw.write("ID:" + p.getProductID() + "\nName:" + p.getProductName() + "\nCategory:" + p.getCategory() +
                        "\nPrice:" + p.getProductPrice() + "\nQuantity:" + p.getStockQuantity() + "\n");
            }
            fw.close();
        } catch (IOException e) {
            System.out.println("Error saving a file");
        }
    }
    public void addProduct(Product p) {
        if (searchProduct(p.getProductID()) != null) {
            System.out.println("Product ID already exists.");
            return;
        }
        products.add(p);
        saveProducts();
        System.out.println("Product added successfully");
    }
    public Product searchProduct(int productID) {
        for (Product p : products) {
            if (p.getProductID() == productID) {
                return p;
            }
        }
        return null;
    }
    public void updateProduct(int productID, Product p) {
        Product p1 = searchProduct(productID);
        if (p1 != null) {
            p1.setProductPrice(p.getProductPrice());
            p1.setStockQuantity(p.getStockQuantity());
            saveProducts();
            System.out.println("Product updated successfully");
        } else {
            System.out.println("Product not found");
        }
    }

    public void deleteProduct(int productID) {
        Product p = searchProduct(productID);
        if (p != null) {
            products.remove(p);
            saveProducts();
            System.out.println("Product deleted successfully");
        } else {
            System.out.println("Product not found");
        }
    }

    public void getAllProducts() {
        if (products.isEmpty()) {
            System.out.println("No products available");
            return;
        }
        System.out.println("ID\nName\nPrice\nStockQuantity");
        for (Product p : products) {
            System.out.println("ID:" + p.getProductID() + "\nName:" + p.getProductName() + "\nCategory:" + p.getCategory() +
                    "\nPrice:" + p.getProductPrice() + "\nQuantity:" + p.getStockQuantity() + "\n");
        }
    }
}
