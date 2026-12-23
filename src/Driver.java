public class Driver {
    private String name;
    private String licenseNumber;

    public Driver(String name, String licenseNumber) {
        this.name = name;
        this.licenseNumber = licenseNumber;
    }

    // Default access (no modifier): visible only inside the same package
    void displayDriverInfo() {
        System.out.println("Driver: " + name + ", License: " + licenseNumber);
    }
}
