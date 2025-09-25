class Game {
    String name;
    Game(String name) { this.name = name; }
    public String toString() { return "Game: " + name; }
    public boolean equals(Object obj) {
        if (obj instanceof Game) {
            Game other = (Game) obj;
            return name.equals(other.name);
        }
        return false;
    }
    public int hashCode() { return name.hashCode(); }
}

class CardGame extends Game {
    int cards;
    CardGame(String name, int cards) {
        super(name);
        this.cards = cards;
    }
    public String toString() { return super.toString() + ", Cards: " + cards; }
    public boolean equals(Object obj) {
        if (obj instanceof CardGame) {
            CardGame other = (CardGame) obj;
            return super.equals(other) && cards == other.cards;
        }
        return false;
    }
    public int hashCode() { return super.hashCode() + cards * 31; }
}

public class MainGameCardGame {
    public static void main(String[] args) {
        Game g1 = new Game("Chess");
        CardGame cg1 = new CardGame("Poker", 52);
        CardGame cg2 = new CardGame("Poker", 52);

        System.out.println(g1);
        System.out.println(cg1);
        System.out.println("cg1 equals cg2? " + cg1.equals(cg2));
    }
}