
import java.util.Scanner;

public class MainCard {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Card[] hand = new Card[5];
        int total = 0;
        int count = 0;
        int ace = 0;

        String jawab = "y";

        System.out.println("=== CARD GAME ===");

        while (count < 5 && total < 21 &&
               jawab.equalsIgnoreCase("y")) {

            int suitNumber = (int)(Math.random() * 4) + 1;
            int faceNumber = (int)(Math.random() * 13) + 1;

            Card newCard = new Card(suitNumber, faceNumber);

            hand[count] = newCard;
            count++;

            if (newCard.name.equals("Ace")) {
                ace++;
            }

            total += newCard.points;

            while (total > 21 && ace > 0) {
                total -= 10;
                ace--;
            }

            System.out.println("\nKartu yang didapat:");

            for (int i = 0; i < count; i++) {
                System.out.println(hand[i]);
            }

            System.out.println("Total poin: " + total);

            if (total > 21) {
                System.out.println("Poin melebihi 21!");
                break;
            }

            if (count == 5) {
                System.out.println("Jumlah kartu sudah 5!");
                break;
            }

            System.out.print("Ambil kartu lagi? (y/n): ");
            jawab = input.next();
        }

        System.out.println("\n=== HASIL AKHIR ===");
        System.out.println("Jumlah kartu: " + count);
        System.out.println("Total poin: " + total);

        if (total > 21) {
            System.out.println("Anda kalah!");
        } else {
            System.out.println("Permainan selesai!");
        }

        input.close();
    }
}
