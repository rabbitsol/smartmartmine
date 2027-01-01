package Management;

import Model.CartItem;
import Model.Order;

import java.io.FileWriter;
import java.io.IOException;

public class FileManager {
    public void saveOrder(Order order) {
        try{
            FileWriter fw=new FileWriter("Orders.txt",true);
            fw.write("Order ID:"+order.getOrderID()+"\n");
            fw.write("Customer Name:"+order.getCustomerName()+"\n");
            fw.write("Prducts:");
            for(CartItem item:order.getCartItems()){
                fw.write(item.getProduct().getProductName()+"x"+item.getQuantity()+",");
            }
            fw.write("\n");
            fw.write("Sutotal:"+order.getSubtotal()+"\n");
            fw.write("Discount:"+order.getDiscount()+"\n");
            fw.write("GrandTotal:"+order.getGrandTotal()+"\n");
            fw.close();
            System.out.println("Order saved successfully");
        }catch(IOException e){
            System.out.println("Error while saving order");
            e.printStackTrace();
        }
    }
}
