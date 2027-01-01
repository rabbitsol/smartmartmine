package Model;

public class Electronics extends Product {
    public Electronics(int productID, String productName, int productPrice, int StockQuantity) {
        super(productID, productName, productPrice, StockQuantity);
    }
    @Override
    public String getCategory() {
        return "Electronics";
    }
}
