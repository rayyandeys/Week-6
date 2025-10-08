abstract class Food {
    public final void prepare() {
        wash(); cook(); serve();
    }
    protected abstract void wash();
    protected abstract void cook();
    protected abstract void serve();
}

class Pizza extends Food {
    protected void wash() { System.out.println("Washing pizza ingredients."); }
    protected void cook() { System.out.println("Baking pizza."); }
    protected void serve() { System.out.println("Serving pizza slices."); }
}

class Soup extends Food {
    protected void wash() { System.out.println("Washing soup vegetables."); }
    protected void cook() { System.out.println("Boiling soup."); }
    protected void serve() { System.out.println("Serving soup in bowls."); }
}

public class MainFoodTemplate {
    public static void main(String[] args) {
        Food pizza = new Pizza();
        Food soup = new Soup();

        System.out.println("Preparing Pizza:");
        pizza.prepare();

        System.out.println("\nPreparing Soup:");
        soup.prepare();
    }
}
