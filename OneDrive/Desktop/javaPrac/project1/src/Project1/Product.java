package Project1;
import java.util.ArrayList;
import java.util.List;

class Product {
    private int productId;
    private String productName;
    private double price;

    public Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public void displayProduct() {
        System.out.println(productId + " | " +
                productName + " | Rs." + price);
    }
}

class Seller {
    private int sellerId;
    private String sellerName;
    private List<Product> products;

    public Seller(int sellerId, String sellerName) {
        this.sellerId = sellerId;
        this.sellerName = sellerName;
        products = new ArrayList<>();
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void displayProducts() {
        System.out.println("\nSeller: " + sellerName);
        System.out.println("Available Products:");

        for (Product product : products) {
            product.displayProduct();
        }
    }
}

