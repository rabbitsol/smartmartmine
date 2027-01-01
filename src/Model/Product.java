package Model;
public abstract class Product {
    private final int productID;
    private String productName;
    private int productPrice;
    private int StockQuantity;
    public Product(int productID, String productName, int productPrice, int StockQuantity) {
        this.productID = productID;
        this.productName = productName;
        this.productPrice = productPrice;
        this.StockQuantity = StockQuantity;
        if (productID<= 0 || productName == null || productName.trim().isEmpty() || productName.contains(",") ||
                productName.contains("\n") || productPrice < 0 || StockQuantity < 0) {
            throw new IllegalArgumentException("Invalid product details");
        }
    }
    public int getProductID() {
        return productID;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductPrice(int productPrice) {
        this.productPrice = productPrice;
    }

    public int getProductPrice() {
        return productPrice;
    }

    public void setStockQuantity(int StockQuantity) {
        this.StockQuantity = StockQuantity;
    }

    public int getStockQuantity() {
        return StockQuantity;
    }
   public abstract String getCategory();
}