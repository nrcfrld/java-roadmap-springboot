public abstract class Vehicle {
    public String fuelType;
    public Integer wheelCount;
    public String color;
    public String brand;
    public String oilType;

    public Vehicle(String fuelType, Integer wheelCount, String color, String brand, String oilType) {
        this.fuelType = fuelType;
        this.wheelCount = wheelCount;
        this.color = color;
        this.brand = brand;
        this.oilType = oilType;
    }

    public void forward(){
        System.out.println("Vehicle is moving forward");
    }

    public void backward(){
        System.out.println("Vehicle is moving backward");
    }

    public void brake(){
        System.out.println("Vehicle is stopping");
    }
}
