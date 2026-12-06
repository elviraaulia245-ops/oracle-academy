
public class Card {
    String suit;
    String name;
    int points;

    Card(int n1, int n2) {
        suit = getSuit(n1);
        name = getName(n2);
        points = getPoints(n2);
    }

    String getSuit(int n) {
        String[] suits = {
            "Clubs", "Diamonds", "Hearts", "Spades"
        };
        return suits[n - 1];
    }

    String getName(int n) {
        String[] names = {
            "Ace", "Two", "Three", "Four", "Five",
            "Six", "Seven", "Eight", "Nine", "Ten",
            "Jack", "Queen", "King"
        };
        return names[n - 1];
    }

    int getPoints(int n) {
        if (n == 1) return 11;
        if (n >= 11) return 10;
        return n;
    }

    public String toString() {
        return "The " + name + " of " + suit;
    }
}
