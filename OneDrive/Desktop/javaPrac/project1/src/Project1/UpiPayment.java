package Project1;

class UpiPayment extends OnlinePayment
        implements Refundable, Reversible {

    public UpiPayment(String transactionId, double amount) {
        super(transactionId, amount);
        System.out.println("UPI constructor called");
    }

    @Override
    public void pay(double amount) {
        setAmount(amount);
        System.out.println("Payment method: UPI");
        System.out.println("UPI payment successful: Rs." + amount);
    }

    @Override
    public void process() {
        System.out.println("UPI payment processing:");

        Refundable.super.process();
        Reversible.super.process();
    }
}

class CardPayment extends OnlinePayment {

    public CardPayment(String transactionId, double amount) {
        super(transactionId, amount);
        System.out.println("Card constructor called");
    }

    @Override
    public void pay(double amount) {
        setAmount(amount);
        System.out.println("Payment method: Debit/Credit Card");
        System.out.println("Card payment successful: Rs." + amount);
    }
}
