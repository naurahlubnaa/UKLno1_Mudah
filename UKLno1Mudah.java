import java.util.Scanner;

public class UKLno1Mudah {
    public static void main(String[] args) throws Exception {
Scanner input = new Scanner(System.in);

// Bagian 1: Perhitungan Biaya ekspedisi

        System.out.println("=== PROGRAM PERHITUNGAN BIAYA EKSPEDISI ===");

        System.out.println("Masukkan berat paket (kg): ");
        double berat = input.nextDouble();

        System.out.println("Masukkan jarak tempuh (km): ");
        double jarak = input.nextDouble();

        System.out.println("Masukkan panjang paket (cm): ");
        double panjang = input.nextDouble();

        System.out.println("Masukkan lebar paket (cm): ");
        double lebar = input.nextDouble();

        System.out.println("Masukkan tinggi paket (cm): ");
        double tinggi = input.nextDouble();

        double volume = panjang * lebar * tinggi;
        double BiayaPerKg;

        // Menentukan Biaya Per Kg berdasarkan jarak
        if(jarak <= 10) {
            BiayaPerKg = 4250;
        } else {
            BiayaPerKg = 6000;
        }

        double biaya = berat * BiayaPerKg;

        // Tambahan Biaya Volume
        if (volume > 100) {
            biaya += 50000;
        }
        
        System.out.println("===HASIL PERHITUNGAN===");
        System.out.println("Volume paket : "+ volume +"cm³");
        System.out.println("Biaya kirim : Rp "+biaya);

        input.close();
    }
}
