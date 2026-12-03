package Project1;

interface Payment {
    void pay(double amount);
}

abstract class OnlinePayment implements Payment {
    private String transactionId;
    private double amount;

    public OnlinePayment(String transactionId, double amount) {
        System.out.println("OnlinePayment constructor called");

        this.transactionId = transactionId;
        this.amount = amount;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public double getAmount() {
        return amount;
    }

    protected void setAmount(double amount) {
        this.amount = amount;
    }

    public void displayTransaction() {
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Transaction Amount: Rs." + amount);
    }
}