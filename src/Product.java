public class Product {

    private String productId;
    private String productName;
    private String category;
    private double price;
    private int quantity;

    // Constructor
    public Product(String productId, String productName, String category, double price, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    // Getters
    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    // Setters
    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "\n-----------------------------" +
                "\nProduct ID : " + productId +
                "\nName       : " + productName +
                "\nCategory   : " + category +
                "\nPrice      : ₹" + price +
                "\nQuantity   : " + quantity +
                "\n-----------------------------";
    }
}