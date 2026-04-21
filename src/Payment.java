class Payment {
    int paymentId;
    double amount;

    Payment(int paymentId, double amount) {
        this.paymentId = paymentId;
        this.amount = amount;
    }

    String process() {
        return "Payment ID: " + paymentId + ", Amount: " + amount + " (PAID)";
    }
}