class BasicMath {
    int calculate(int a, int b)      { return a + b; }
    double calculate(double a, double b) { return a + b; }
}

class AdvancedMath extends BasicMath {
    int calculate(int a, int b, int c)      { return a + b + c; }
    double calculate(double a, double b, double c) { return a + b + c; }
}

public class MainMathOperations {
    public static void main(String[] args) {
        BasicMath bm = new BasicMath();
        AdvancedMath am = new AdvancedMath();

        System.out.println("BasicMath int: " + bm.calculate(2, 3));
        System.out.println("BasicMath double: " + bm.calculate(2.5, 3.5));
        System.out.println("AdvancedMath int: " + am.calculate(1, 2, 3));
        System.out.println("AdvancedMath double: " + am.calculate(1.5, 2.5, 3.5));
    }
}