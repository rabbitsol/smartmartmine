package Management;

import Model.CartItem;
import Model.Product;

import java.util.ArrayList;

public class ShoppingCart {
    private ArrayList<CartItem> cartItems;
    private InventoryManager inventary;
    public ShoppingCart(InventoryManager inventary) {
        cartItems = new ArrayList<>();
        this.inventary = inventary;
    }
    public boolean addtoCart(Product product, int quantity) {
        Product availableprod= inventary.searchProduct(product.getProductID());
        if(availableprod==null){
            System.out.println("Product not found");
            return false;
        }
        for(CartItem cartItem : cartItems){
            if(cartItem.getProduct().getProductID()==product.getProductID()){
                int newQuantity = cartItem.getQuantity()+quantity;
                if(newQuantity>availableprod.getStockQuantity()){
                    System.out.println("Insufficient stock");
                    return false;
                }
                cartItem.setQuantity(newQuantity);
                return true;
            }
        }
        cartItems.add(new CartItem(product,quantity));
        return true;
    }
    public void removefromCart(int productID) {
        for(CartItem cartItem : cartItems){
            if(cartItem.getProduct().getProductID()==productID){
                cartItems.remove(cartItem);
                return;
            }
        }
        System.out.println("Product not found in shopping cart.");
    }
    public boolean updateQuantity(int productID, int quantity) {
        Product product=inventary.searchProduct(productID);
        if(product==null||quantity<=0||quantity>product.getStockQuantity()){
            System.out.println("Invalid quantity.");
            return false;
        }
        for(CartItem cartItem : cartItems){
            if(cartItem.getProduct().getProductID()==productID){
                cartItem.setQuantity(quantity);
                return true;
            }
        }
        System.out.println("Product not found in shopping cart.");
        return false;
    }
    public double calculateSubtotal(){
        double total=0;
        for(CartItem cartItem : cartItems){
            total+=cartItem.getTotalItem();
        }
        return total;
    }
    public ArrayList<CartItem> getCartItems() {
    return cartItems;
    }
    public void clearCartItems() {
        cartItems.clear();
    }
}
