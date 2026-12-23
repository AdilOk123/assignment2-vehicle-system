public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);   // call the Vehicle constructor
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println("Car engine started. Fuel: " + fuelType);
    }

    @Override
    public void stopEngine() {
        System.out.println("Car engine stopped. Doors: " + doors);
    }
}
