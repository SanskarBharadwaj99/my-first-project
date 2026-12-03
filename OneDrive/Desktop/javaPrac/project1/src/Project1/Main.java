package Project1;

public class Main {

    public static void main(String[] args) {

        // 1. Create Address
        Address address = new Address(
                101, "MG Road", "Bangalore", "560001"
        );

        // 2. Create Customer
        Customer customer = new Customer(
                1, "Sanskar", address
        );

        // 3. Create Products independently
        Product p1 = new Product(101, "Laptop", 55000);
        Product p2 = new Product(102, "Mobile", 25000);
        Product p3 = new Product(103, "Headphones", 2000);

        // 4. Create Seller and add Products
        Seller seller = new Seller(1, "ABC Electronics");

        seller.addProduct(p1);
        seller.addProduct(p2);
        seller.addProduct(p3);

        // Display Seller Products
        seller.displayProducts();

        // 5. Create Order
        Order order = new Order(501, customer);

        // 6. Add Products to Order
        order.addProduct(p1, 1);
        order.addProduct(p2, 2);
        order.addProduct(p3, 3);

        // 7. Display Order
        order.displayOrder();

        // 8. Create Payment Processor
        PaymentProcessor processor = new PaymentProcessor();

        // 9. UPI Payment
        System.out.println("\n--- UPI PAYMENT ---");

        UpiPayment upi = new UpiPayment(
                "TXN101", 0
        );

        processor.processPayment(
                upi, order.calculateTotal()
        );

        // Display Transaction
        upi.displayTransaction();

        // 10. Refund and Reversal
        System.out.println("\n--- REFUND / REVERSAL ---");

        upi.process();

        // 11. Card Payment Demonstration
        System.out.println("\n--- CARD PAYMENT ---");

        CardPayment card = new CardPayment(
                "TXN102", 0
        );

        processor.processPayment(
                card, order.calculateTotal()
        );

        card.displayTransaction();
    }
}
