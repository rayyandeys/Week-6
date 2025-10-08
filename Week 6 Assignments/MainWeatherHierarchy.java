class Weather {
    Weather() { System.out.println("Weather constructor"); }
    void report() { System.out.println("General weather"); }
}

class Storm extends Weather {
    Storm() { super(); System.out.println("Storm constructor"); }
    void report() { System.out.println("Stormy weather"); }
}

class Thunderstorm extends Storm {
    Thunderstorm() { super(); System.out.println("Thunderstorm constructor"); }
    void report() { System.out.println("Thunderstorm weather"); }
}

class Sunshine extends Weather {
    Sunshine() { super(); System.out.println("Sunshine constructor"); }
    void report() { System.out.println("Sunny weather"); }
}

public class MainWeatherHierarchy {
    public static void main(String[] args) {
        Weather[] weathers = {
            new Weather(),
            new Storm(),
            new Thunderstorm(),
            new Sunshine()
        };
        System.out.println("--- Reporting Weather ---");
        for (Weather w : weathers) {
            w.report();
        }
    }
}
