
public class MainFish {

    public static Fish nicestFish(Fish fish1, Fish fish2) {
        if (fish1.getFriendliness() >= fish2.getFriendliness()) {
            return fish1;
        } else {
            return fish2;
        }
    }

    public static Fish nicestFish(Fish... fishes) {
        if (fishes.length == 0) {
            return null;
        }

        Fish temp = fishes[0];

        for (int i = 1; i < fishes.length; i++) {
            if (fishes[i].getFriendliness() >
                temp.getFriendliness()) {
                temp = fishes[i];
            }
        }

        return temp;
    }

    public static void main(String[] args) {

        Fish fish1 = new Fish("Amber", "AngelFish", 5);
        Fish fish2 = new Fish("James", "Guppy", 3);

        System.out.println("=== DATA IKAN ===");

        fish1.display();
        fish2.display();

        Fish hasil = nicestFish(fish1, fish2);

        System.out.println("Ikan paling ramah: " + hasil.getName());

        Fish hasil2 = nicestFish(new Fish[]{fish1, fish2});

        System.out.println("Ikan paling ramah: " + hasil2.getName());
    }
}