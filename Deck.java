
import java.util.Random;

public class Deck {
    Card[] cardArray = new Card[52];
    int nextCard = 0;

    Deck() {
        int count = 0;

        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 13; j++) {
                cardArray[count] = new Card(i, j);
                count++;
            }
        }
    }

    public void shuffle() {
        Random random = new Random();

        for (int i = 51; i > 0; i--) {
            int j = random.nextInt(i + 1);

            Card temp = cardArray[i];
            cardArray[i] = cardArray[j];
            cardArray[j] = temp;
        }

        nextCard = 0;
    }

    public Card draw() {
        if (nextCard < 52) {
            return cardArray[nextCard++];
        }

        return null;
    }

    public void print() {
        for (Card card : cardArray) {
            System.out.println(card);
        }
    }
}

