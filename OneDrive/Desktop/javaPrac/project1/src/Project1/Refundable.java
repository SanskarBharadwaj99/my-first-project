package Project1;

interface Refundable {
    default void process() {
        System.out.println("Refund is being processed.");
    }
}

interface Reversible {
    default void process() {
        System.out.println("Payment reversal is being processed.");
    }
}
