class Order {
    int orderId;
    Customer customer;
    Product product;
    int quantity;
    double total;

    Order(int orderId, Customer customer, Product product, int quantity) {
        this.orderId = orderId;
        this.customer = customer;
        this.product = product;
        this.quantity = quantity;
        this.total = quantity * product.price;
    }

    String getData() {
        return "Order ID: " + orderId + ", " + customer.getData() +
               ", " + product.getData() +
               ", Qty: " + quantity + ", Total: " + total;
    }
}
