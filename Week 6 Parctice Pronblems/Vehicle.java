import java.util.Random;

public class Vehicle {
    // Protected fields for inheritance
    protected String brand;
    protected String model;
    protected int year;
    protected String engineType;

    // Private fields requiring getters/setters
    private String registrationNumber;
    private boolean isRunning;

    // Default constructor
    public Vehicle() {
        this.brand = "Generic";
        this.model = "Unknown";
        this.year = 2000;
        this.engineType = "Petrol";
        this.registrationNumber = generateRegistrationNumber();
        this.isRunning = false;
        System.out.println("Vehicle default constructor called");
    }

    // Parameterized constructor
    public Vehicle(String brand, String model, int year, String engineType) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.engineType = engineType;
        this.registrationNumber = generateRegistrationNumber();
        this.isRunning = false;
        System.out.println("Vehicle parameterized constructor called");
    }

    // Random registration number generator
    private String generateRegistrationNumber() {
        Random r = new Random();
        return "REG" + (10000 + r.nextInt(90000));
    }

    // Vehicle operations
    public void start() {
        isRunning = true;
        System.out.println("Vehicle started");
    }
    public void stop() {
        isRunning = false;
        System.out.println("Vehicle stopped");
    }
    public String getVehicleInfo() {
        return brand + " " + model + " (" + year + "), Engine: " + engineType +
               ", Reg#: " + registrationNumber + ", Running: " + isRunning;
    }
    public void displaySpecs() {
        System.out.println("Brand: " + brand + "\nModel: " + model +
                           "\nYear: " + year + "\nEngine: " + engineType);
    }

    // Getters/Setters
    public String getRegistrationNumber() { return registrationNumber; }
    public void setRegistrationNumber(String reg) { this.registrationNumber = reg; }
    public boolean isRunning() { return isRunning; }
}

class Car extends Vehicle {
    // Car-specific fields
    private int numberOfDoors;
    private String fuelType;
    private String transmissionType;

    // Default constructor
    public Car() {
        super();
        this.numberOfDoors = 4;
        this.fuelType = "Petrol";
        this.transmissionType = "Automatic";
        System.out.println("Car default constructor called");
    }

    // Parameterized constructor
    public Car(String brand, String model, int year, String engineType,
               int numberOfDoors, String fuelType, String transmissionType) {
        super(brand, model, year, engineType);
        this.numberOfDoors = numberOfDoors;
        this.fuelType = fuelType;
        this.transmissionType = transmissionType;
        System.out.println("Car parameterized constructor called");
    }

    // Override parent methods
    @Override
    public void start() {
        super.start();
        System.out.println("Car systems booted - Dashboard on");
    }
    @Override
    public void displaySpecs() {
        super.displaySpecs();
        System.out.println("Doors: " + numberOfDoors +
                           "\nFuel: " + fuelType +
                           "\nTransmission: " + transmissionType);
    }

    // Car-specific methods
    public void openTrunk() {
        System.out.println("Trunk opened");
    }
    public void playRadio() {
        System.out.println("Radio playing music");
    }

    // Main method for all required tests
    public static void main(String[] args) {
        System.out.println("== Constructor chaining ==");
        Car c1 = new Car();
        System.out.println();

        Car c2 = new Car("Tata", "Altroz", 2023, "Diesel", 4, "Diesel", "Manual");
        System.out.println();

        System.out.println("== Inherited/protected field access ==");
        System.out.println("Brand: " + c2.brand);
        System.out.println("Model: " + c2.model);
        System.out.println("Vehicle info: " + c2.getVehicleInfo());
        System.out.println();

        System.out.println("== Start sequence (with super) ==");
        c2.start();
        System.out.println();

        System.out.println("== Method resolution and overriding ==");
        c2.displaySpecs();
        c2.openTrunk();
        c2.playRadio();
        System.out.println();

        Vehicle v = new Car("Honda", "Civic", 2019, "Petrol", 4, "Petrol", "Automatic");
        System.out.println("== Polymorphism (vehicle ref to Car) ==");
        v.displaySpecs(); // resolved to Car's displaySpecs()
    }
}