package Model;

public class Grocery extends Product {
    public Grocery(int productID, String productName, int productPrice, int StockQuantity) {
        super(productID, productName, productPrice, StockQuantity);
    }
    @Override
    public String getCategory() {
        return "Grocery";
    }
}
