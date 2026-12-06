
public class Fish {

    private String name;
    private String typeOfFish;
    private int friendliness;

    public Fish() {
        name = "Unknown";
        typeOfFish = "Unknown";
        friendliness = 3;
    }

    public Fish(String t, int f) {
        name = "Unknown";
        typeOfFish = t;
        friendliness = f;
    }

    public Fish(String n, String t, int f) {
        name = n;
        typeOfFish = t;
        friendliness = f;
    }

    public int getFriendliness() {
        return friendliness;
    }

    public String getName() {
        return name;
    }

    public String getTypeOfFish() {
        return typeOfFish;
    }

    public void display() {
        System.out.println("Nama: " + name);
        System.out.println("Jenis ikan: " + typeOfFish);
        System.out.println("Keramahan: " + friendliness);
        System.out.println();
    }
}