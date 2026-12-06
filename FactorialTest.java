public class FactorialTest {
    public int num = 10; // Nilai global untuk faktorial

    // Method untuk menghitung faktorial
    public int getFactorial() {
        int factorial = 1;
        for (int i = num; i > 0; i--) {
            factorial *= i;
        }
        return factorial;
    }

    // Override method toString() sesuai format soal
    @Override
    public String toString() {
        String formula = "";
        for (int i = 1; i <= num; i++) {
            if (i == 1) {
                formula += i;
            } else {
                formula += "*" + i;
            }
        }
        return "Factorial: " + num + "! = " + formula + " = " + getFactorial();
    }

    // Method main untuk menjalankan program
    public static void main(String[] args) {
        FactorialTest obj = new FactorialTest();
        System.out.println(obj.toString());
    }
}