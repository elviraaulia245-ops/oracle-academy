
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Deck deck = new Deck();
        deck.shuffle();

        Hand player = new Hand();
        Hand dealer = new Hand();

        player.addCard(deck.draw());
        player.addCard(deck.draw());

        dealer.addCard(deck.draw());
        dealer.addCard(deck.draw());

        System.out.println("=== BLACKJACK ===");

        System.out.println("\nKartu Pemain:");
        player.printHand();

        while (player.getTotal() < 21 && player.count < 5) {
            System.out.print("Ambil kartu lagi? (y/n): ");
            String jawab = input.next();

            if (jawab.equalsIgnoreCase("y")) {
                player.addCard(deck.draw());
                player.printHand();
            } else {
                break;
            }
        }

        while (dealer.getTotal() < 16 && dealer.count < 5) {
            dealer.addCard(deck.draw());
        }

        System.out.println("\nKartu Dealer:");
        dealer.printHand();

        System.out.println("\n=== HASIL AKHIR ===");

        if (player.getTotal() > 21) {
            System.out.println("Dealer menang!");
        } else if (dealer.getTotal() > 21) {
            System.out.println("Pemain menang!");
        } else if (player.getTotal() > dealer.getTotal()) {
            System.out.println("Pemain menang!");
        } else if (player.getTotal() < dealer.getTotal()) {
            System.out.println("Dealer menang!");
        } else {
            System.out.println("Hasil seri!");
        }

        input.close();
    }
}

