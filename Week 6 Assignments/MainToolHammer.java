class Tool {
    private String brand = "Generic";
    protected int weight = 3;
    public String type = "Hand Tool";

    public String getBrand() { return brand; }
}

class Hammer extends Tool {
    void displayFields() {
        // System.out.println(brand); // Not accessible (private)
        System.out.println("Brand (via getter): " + getBrand());
        System.out.println("Weight (protected): " + weight);
        System.out.println("Type (public): " + type);
    }
}

public class MainToolHammer {
    public static void main(String[] args) {
        Hammer h = new Hammer();
        h.displayFields();
    }
}