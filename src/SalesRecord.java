public class SalesRecord {
    String date, product, customer, state;
    int quantity;
    double price;

    public SalesRecord(String date, String product, String customer, String state, int quantity, double price) {
        this.date = date;
        this.product = product;
        this.customer = customer;
        this.state = state;
        this.quantity = quantity;
        this.price = price;
    }

    public double getRevenue() {
        return quantity * price;
    }

    public String getProduct() {
        return product;
    }

    public String getState() {
        return state;
    }
}

