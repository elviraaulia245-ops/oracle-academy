
public class MainStudent {
    public static void main(String[] args) {

        Student student1 = new Student("Mary Jones", 14, 46);
        Student student2 = new Student("John Stiner", 60, 173);
        Student student3 = new Student("Ari Samala", 31, 69);

        System.out.println("=== DATA MAHASISWA ===");

        student1.display();
        student2.display();
        student3.display();

        student3.addCredits(13, 52);

        System.out.println("=== DATA SETELAH UPDATE ===");

        student3.display();
    }
}
