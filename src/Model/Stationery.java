package Model;

public class Stationery extends Product {
    public Stationery(int productID, String productName, int productPrice, int StockQuantity) {
        super(productID, productName, productPrice, StockQuantity);
    }
    @Override
    public String getCategory() {
        return "Stationery";
    }
}
