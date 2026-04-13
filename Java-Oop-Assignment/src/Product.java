public class Product {
    private int productId;
    private String productName;
    private double price;

    // Getter
    public double getPrice() {
        return price;
    }

    // Setter
    public void setPrice(double price) {
        this.price = price;
    }

    public void setProductDetails(int id, String name) {
        this.productId = id;
        this.productName = name;
    }

    public void displayProduct() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
    }
}