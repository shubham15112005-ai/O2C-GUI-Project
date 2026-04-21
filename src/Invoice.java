class Invoice {
    int invoiceId;
    Order order;

    Invoice(int invoiceId, Order order) {
        this.invoiceId = invoiceId;
        this.order = order;
    }

    String generate() {
        return "Invoice ID: " + invoiceId + ", " + order.getData();
    }
}