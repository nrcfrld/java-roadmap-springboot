public class Car extends Vehicle {
    public Car(String fuelType, Integer wheelCount, String color, String brand, String oilType) {
        super(fuelType, wheelCount, color, brand, oilType); // super itu menjalankan constructor yang ada di class parent (Vehicle)
    }
}
