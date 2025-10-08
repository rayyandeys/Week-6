class Light {
    String color;
    int intensity;

    Light() {
        this("White", 100);
        System.out.println("Light() constructor called");
    }
    Light(String color) {
        this(color, 100);
        System.out.println("Light(String) constructor called");
    }
    Light(String color, int intensity) {
        this.color = color;
        this.intensity = intensity;
        System.out.println("Light(String, int) constructor called");
    }
}

class LED extends Light {
    int efficiency;

    LED() {
        this("Red", 200, 90);
        System.out.println("LED() constructor called");
    }
    LED(String color, int intensity, int efficiency) {
        super(color, intensity);
        this.efficiency = efficiency;
        System.out.println("LED(String, int, int) constructor called");
    }
}

public class MainLightLED {
    public static void main(String[] args) {
        System.out.println("Testing Light class:");
        Light l1 = new Light();
        Light l2 = new Light("Blue");
        Light l3 = new Light("Yellow", 50);

        System.out.println("\nTesting LED class:");
        LED led1 = new LED();
        LED led2 = new LED("Green", 75, 95);
    }
}