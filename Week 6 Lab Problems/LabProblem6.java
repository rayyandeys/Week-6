// Base class
class Box {
    void pack() {
        System.out.println("Packing a box...");
    }

    void unpack() {
        System.out.println("Unpacking a box...");
    }
}

// Subclass with enhanced behavior
class GiftBox extends Box {
    @Override
    void pack() {
        super.pack();  // Use original pack
        System.out.println("Adding ribbon and gift wrap.");
    }

    @Override
    void unpack() {
        super.unpack();  // Use original unpack
        System.out.println("Removing ribbon and gift wrap.");
    }
}

// Main class to test
public class LabProblem6 {
    public static void main(String[] args) {
        Box regularBox = new Box();
        GiftBox gift = new GiftBox();

        System.out.println("Regular Box:");
        regularBox.pack();
        regularBox.unpack();

        System.out.println("\nGift Box:");
        gift.pack();
        gift.unpack();
    }
}
