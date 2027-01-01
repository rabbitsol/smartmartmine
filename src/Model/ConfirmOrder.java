package Model;
import Management.FileManager;
import Management.ShoppingCart;
class ConfirmOrder {
    public Order ConfirmOrder(String customerName, ShoppingCart cart, FileManager fileManager) {

        if (cart.getCartItems().isEmpty()) {
            System.out.println("Cart is empty!");
            return null;
        }
        Order order = new Order(customerName, cart.getCartItems());
        fileManager.saveOrder(order);
        System.out.println("Order Confirmed!");
        System.out.println("Order ID: " + order.getOrderID());
        System.out.println("Subtotal: " + order.getSubtotal());
        System.out.println("Discount: " + order.getDiscount());
        System.out.println("Grand Total: " + order.getGrandTotal());
        cart.clearCartItems();
        return order;
    }
}
