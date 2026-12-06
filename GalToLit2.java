package galToLit;

import java.util.Scanner;

public class GalToLit {
    public static void main(String[] args) {
        // Inisialisasi Scanner untuk menerima input
        Scanner in = new Scanner(System.in);
        
        System.out.print("Masukkan jumlah galon: ");
        double gallons = in.nextDouble();
        
        // Menghitung hasil konversi
        double liters = gallons * 3.785;
        
        // Menampilkan hasil
        System.out.println(gallons + " gallons equals " + liters + " liters");
        
        in.close();
    }
}