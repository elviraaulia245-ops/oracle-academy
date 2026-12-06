
public class Nomor4C {
    public static void main(String[] args) {

        int a = 10;
        int b = 0;

        try {
            System.out.println(a / b);

        } catch (ArithmeticException e) {
            System.out.println("Terjadi kesalahan pembagian!");
        }
    }
}
