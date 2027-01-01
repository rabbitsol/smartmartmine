package Model;

import java.util.ArrayList;

public class Order {
    private static int nextorderID=1001;
    private int orderID;
    private String customerName;
    private ArrayList<CartItem> cartItems;
    private double subtotal;
    private double discount;
    private double grandTotal;
    public  Order(String customerName, ArrayList<CartItem> cartItems) {
        this.orderID = nextorderID++;
        this.customerName = customerName;
        this.cartItems = cartItems;
        this.subtotal=calculateSubtotal();
        this.discount=calculateDiscount();
        this.grandTotal=calculateGrandTotal();
    }
    public double calculateSubtotal() {
        double total=0;
        for (CartItem cartItem : cartItems) {
            total+=cartItem.getTotalItem();
        }
        return total;
    }
    public double calculateDiscount() {
        if(subtotal>=5000){
            return subtotal*10/100;
        }
        return 0;
    }
    public double calculateGrandTotal() {
        return subtotal-discount;
    }
    public int getOrderID() {
        return orderID;
    }
    public String getCustomerName() {
        return customerName;
    }
    public ArrayList<CartItem> getCartItems() {
        return cartItems;
    }
    public double getSubtotal() {
        return subtotal;
    }
    public double getDiscount() {
        return discount;
    }
    public double getGrandTotal() {
        return grandTotal;
    }
}
