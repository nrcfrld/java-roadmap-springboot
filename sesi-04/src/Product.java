public class Product {
    private int id;
    private String name;
    private int quantity;
    private double price;
    private int quantitySold;

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) throws Exception {
        if(id < 0) {
            throw new Exception("ID cannot be negative.");
        }
        this.id = id;
    }

    // Setter
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setQuantitySold(int quantitySold) {
        this.quantitySold = quantitySold;
    }

    // Behavior
    public void productBought(int quantity) {
        this.quantity -= quantity;
        this.quantitySold += quantity;
    }

    public int getQuantitySold() {
        return quantitySold;
    }
}
