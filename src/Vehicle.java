// Abstract superclass for all vehicles
public abstract class Vehicle {
    protected String brand;   // protected: visible in subclasses
    protected int year;
    private Driver driver;    // private: access only through methods

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    // Abstract methods: every subclass must write its own version
    public abstract void startEngine();

    public abstract void stopEngine();

    // Concrete method: shared by all subclasses
    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public Driver getDriver() {
        return driver;
    }
}
