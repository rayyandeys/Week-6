public class Animal {
    protected String species;
    protected String habitat;
    protected int lifespan;
    protected boolean isWildlife;

    public Animal(String species, String habitat, int lifespan, boolean isWildlife) {
        this.species = species;
        this.habitat = habitat;
        this.lifespan = lifespan;
        this.isWildlife = isWildlife;
        System.out.println("Animal constructor: Creating " + species);
    }

    public void eat() { System.out.println("Animal is eating"); }
    public void sleep() { System.out.println("Animal is sleeping"); }
    public void move() { System.out.println("Animal is moving"); }
    public String getAnimalInfo() {
        return species + " (" + habitat + "), Lifespan: " + lifespan +
               " yrs, Wildlife: " + isWildlife;
    }
}

class Mammal extends Animal {
    protected String furColor;
    protected boolean hasWarmBlood;
    protected int gestationPeriod;

    public Mammal(String species, String habitat, int lifespan, boolean isWildlife,
                  String furColor, int gestationPeriod) {
        super(species, habitat, lifespan, isWildlife);
        this.furColor = furColor;
        this.hasWarmBlood = true;
        this.gestationPeriod = gestationPeriod;
        System.out.println("Mammal constructor: Adding mammal traits");
    }

    // Override move
    @Override
    public void move() {
        super.move();
        System.out.println("Mammal is walking/running");
    }

    // Mammal-specific methods
    public void nurse() { System.out.println("Mammal is nursing offspring"); }
    public void regulateTemperature() { System.out.println("Maintaining body temperature"); }
}

class Dog extends Mammal {
    private String breed;
    private boolean isDomesticated;
    private int loyaltyLevel; // 1-10 scale
    private String favoriteActivity;

    // Constructor 1: Basic
    public Dog() {
        super("Dog", "Domestic", 14, false, "Varied", 63);
        this.breed = "Unknown";
        this.isDomesticated = true;
        this.loyaltyLevel = 8;
        this.favoriteActivity = "Chasing balls";
        System.out.println("Dog constructor: Creating " + breed + " dog");
    }
    // Constructor 2: Detailed
    public Dog(String species, String habitat, int lifespan, boolean isWildlife,
               String furColor, int gestationPeriod,
               String breed, boolean isDomesticated, int loyaltyLevel, String favoriteActivity) {
        super(species, habitat, lifespan, isWildlife, furColor, gestationPeriod);
        this.breed = breed;
        this.isDomesticated = isDomesticated;
        this.loyaltyLevel = loyaltyLevel;
        this.favoriteActivity = favoriteActivity;
        System.out.println("Dog constructor: Creating " + breed + " dog");
    }
    // Constructor 3: Copy
    public Dog(Dog other) {
        this(other.species, other.habitat, other.lifespan, other.isWildlife,
             other.furColor, other.gestationPeriod,
             other.breed, other.isDomesticated, other.loyaltyLevel, other.favoriteActivity);
    }

    // Overriding
    @Override
    public void eat() {
        super.eat();
        System.out.println("Dog is eating - wagging tail while eating");
    }
    @Override
    public void move() {
        System.out.println("Dog is running and playing");
    }
    @Override
    public void sleep() {
        System.out.println("Dog is sleeping in doghouse");
    }

    // Dog-specific methods
    public void bark() { System.out.println("Woof! Woof!"); }
    public void fetch() { System.out.println("Dog is fetching the ball"); }
    public void showLoyalty() { System.out.println("Loyalty Level: " + loyaltyLevel); }

    // Demonstrate inheritance calls
    public void demonstrateInheritance() {
        System.out.println("-- From Animal --");
        System.out.println(super.getAnimalInfo());
        super.eat();
        System.out.println("-- From Mammal --");
        super.nurse();
        super.regulateTemperature();
        System.out.println("-- Dog-specific --");
        this.bark();
        this.showLoyalty();
    }

    public static void main(String[] args) {
        System.out.println("== Default Dog Construction ==");
        Dog d1 = new Dog();
        System.out.println();
        System.out.println("== Detailed Dog Construction ==");
        Dog d2 = new Dog(
            "Dog", "Urban", 13, false, "Brown", 62, "Labrador", true, 10, "Swimming"
        );
        System.out.println();
        System.out.println("== Dog Copy Constructor ==");
        Dog d3 = new Dog(d2);
        System.out.println();

        System.out.println("== Test method overriding ==");
        d2.eat(); d2.move(); d2.sleep();
        System.out.println();

        System.out.println("== Inherited member access ==");
        System.out.println("Breed: " + d2.breed + ", Fur: " + d2.furColor + ", Species: " + d2.species);
        System.out.println("Animal Info: " + d2.getAnimalInfo());
        d2.nurse(); d2.regulateTemperature(); d2.fetch();
        System.out.println();

        System.out.println("== IS-A checks and instanceof ==");
        System.out.println("d2 instanceof Dog: " + (d2 instanceof Dog));
        System.out.println("d2 instanceof Mammal: " + (d2 instanceof Mammal));
        System.out.println("d2 instanceof Animal: " + (d2 instanceof Animal));
        System.out.println();

        System.out.println("== demonstrateInheritance() ==");
        d2.demonstrateInheritance();
    }
}
