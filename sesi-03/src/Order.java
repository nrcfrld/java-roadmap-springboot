public class Order {
    String id;
    int amount;
    String invoice_number;
    String email;

    Order(String id, int amount, String invoice_number, String email) {
        this.id = id;
        this.amount = amount;
        this.invoice_number = invoice_number;
        this.email = email;
    }
}
