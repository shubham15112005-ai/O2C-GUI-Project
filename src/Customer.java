class Customer {
    int id;
    String name;

    Customer(int id, String name) {
        this.id = id;
        this.name = name;
    }

    String getData() {
        return "Customer ID: " + id + ", Name: " + name;
    }
}
