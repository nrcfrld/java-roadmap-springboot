public class Motorcycle extends Vehicle {
    public Motorcycle(String fuelType, Integer wheelCount, String color, String brand, String oilType) {
        super(fuelType, wheelCount, color, brand, oilType); // super itu menjalankan constructor yang ada di class parent (Vehicle)
    }

    // Annotation ngasih petunjuk untuk IDE / Compiler
    @Override
    public void forward() {
        System.out.println("Forwarding the motorcycle");
        System.out.println("Rev up  the engine and move forward");
    }
}
