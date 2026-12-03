package Project1;
import java.util.ArrayList;
import java.util.List;

class OrderItem {
    private Product product;
    private int quantity;

    public OrderItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public double getItemTotal() {
        return product.getPrice() * quantity;
    }

    public void displayItem() {
        System.out.println(
                product.getProductName() +
                        " | Quantity: " + quantity +
                        " | Price: Rs." + product.getPrice() +
                        " | Total: Rs." + getItemTotal()
        );
    }
}

class Order {
    private int orderId;
    private Customer customer;
    private List<OrderItem> items;

    public Order(int orderId, Customer customer) {
        this.orderId = orderId;
        this.customer = customer;
        items = new ArrayList<>();
    }

    public void addProduct(Product product, int quantity) {
        OrderItem item = new OrderItem(product, quantity);
        items.add(item);
    }

    public double calculateTotal() {
        double total = 0;

        for (OrderItem item : items) {
            total += item.getItemTotal();
        }

        return total;
    }

    public void displayOrder() {
        System.out.println("\nOrder ID: " + orderId);
        System.out.println("\nCustomer Details:");
        customer.displayCustomer();

        System.out.println("\nOrder Items:");

        for (OrderItem item : items) {
            item.displayItem();
        }

        System.out.println("\nTotal Amount: Rs." + calculateTotal());
    }
}
