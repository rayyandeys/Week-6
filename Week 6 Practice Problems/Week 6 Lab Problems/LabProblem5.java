// Base class
class Instrument {
    String name;
    String material;

    Instrument(String name, String material) {
        this.name = name;
        this.material = material;
    }

    void play() {
        System.out.println(name + " made of " + material + " is playing.");
    }
}

// Subclass 1
class Piano extends Instrument {
    int keys;

    Piano(String name, String material, int keys) {
        super(name, material);
        this.keys = keys;
    }

    void play() {
        super.play();
        System.out.println("It has " + keys + " keys.");
    }
}

// Subclass 2
class Guitar extends Instrument {
    int strings;

    Guitar(String name, String material, int strings) {
        super(name, material);
        this.strings = strings;
    }

    void play() {
        super.play();
        System.out.println("It has " + strings + " strings.");
    }
}

// Subclass 3
class Drum extends Instrument {
    String type;

    Drum(String name, String material, String type) {
        super(name, material);
        this.type = type;
    }

    void play() {
        super.play();
        System.out.println("This is a " + type + " drum.");
    }
}

// Main class to test
public class LabProblem5 {
    public static void main(String[] args) {
        Instrument[] instruments = {
            new Piano("Grand Piano", "Wood", 88),
            new Guitar("Electric Guitar", "Plastic", 6),
            new Drum("Snare Drum", "Metal", "snare")
        };

        for (Instrument i : instruments) {
            i.play();
            System.out.println();
        }
    }
}