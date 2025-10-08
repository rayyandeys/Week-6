class Phone {
    protected String brand;
    protected String model;

    public Phone() {
        System.out.println("Phone default constructor called");
    }

    public Phone(String brand, String model) {
        this.brand = brand;
        this.model = model;
        System.out.println("Phone parameterized constructor called");
    }
}

class SmartPhone extends Phone {
    private String operatingSystem;

    public SmartPhone() {
        super();
        System.out.println("SmartPhone default constructor called");
    }

    public SmartPhone(String brand, String model, String os) {
        super(brand, model);
        this.operatingSystem = os;
        System.out.println("SmartPhone parameterized constructor called");
    }
}

public class LabPhoneSmartPhone {
    public static void main(String[] args) {
        System.out.println("Creating SmartPhone with default constructor:");
        SmartPhone sp1 = new SmartPhone();
        System.out.println();

        System.out.println("Creating SmartPhone with parameterized constructor:");
        SmartPhone sp2 = new SmartPhone("Apple", "iPhone 14", "iOS");
    }
}