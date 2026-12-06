public class Soal1 {
    public static void main(String[] args) {
        // Cara 1: Menggunakan literal string secara langsung
        String myString1 = "abc";
        
        // Cara 2: Menggunakan kata kunci 'new'
        String myString2 = new String("abc");
        
        // Cara 3: Menggunakan operasi konkatenasi string
        String myString3 = "ab" + "c";

        System.out.println("myString1: " + myString1);
        System.out.println("myString2: " + myString2);
        System.out.println("myString3: " + myString3);
    }
}