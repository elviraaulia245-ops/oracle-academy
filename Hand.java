
public class Hand {
    Card[] cards = new Card[5];
    int count = 0;

    public void addCard(Card card) {
        if (count < 5 && card != null) {
            cards[count] = card;
            count++;
        }
    }

    public int getTotal() {
        int total = 0;
        int ace = 0;

        for (int i = 0; i < count; i++) {
            total += cards[i].points;

            if (cards[i].name.equals("Ace")) {
                ace++;
            }
        }

        while (total > 21 && ace > 0) {
            total -= 10;
            ace--;
        }

        return total;
    }

    public void printHand() {
        for (int i = 0; i < count; i++) {
            System.out.println(cards[i]);
        }

        System.out.println("Total poin: " + getTotal());
    }
}
