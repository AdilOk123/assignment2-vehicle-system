public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2020, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2022, false);
        Truck truck = new Truck("Volvo", 2019, 18.5, 3);

        Driver driver1 = new Driver("Aliya", "KZ12345");
        Driver driver2 = new Driver("Dias", "KZ67890");

        // One driver can have several vehicles
        car.setDriver(driver1);
        motorcycle.setDriver(driver1);
        truck.setDriver(driver2);

        Vehicle[] vehicles = {car, motorcycle, truck};

        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();

            // Safe handling of null
            if (vehicle.getDriver() != null) {
                vehicle.getDriver().displayDriverInfo();
            } else {
                System.out.println("No driver assigned.");
            }
            System.out.println();
        }
    }
}
