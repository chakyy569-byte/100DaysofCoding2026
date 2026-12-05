
import java.util.Scanner;

public class Day94 {

    static double penjumlahan(double z, double y) {
        return z + y;
    }

    static double pengurangan(double z, double y) {
        return z - y;
    }

    static double perkalian(double z, double y) {
        return z * y;
    }

    static double pembagian(double z, double y) {
        return z / y;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka pertama: ");
        double angka1 = input.nextDouble();

        System.out.print("Masukkan angka kedua: ");
        double angka2 = input.nextDouble();

        System.out.println("\n=== HASIL PERHITUNGAN ===");

        System.out.println("Penjumlahan : " +
            penjumlahan(angka1, angka2));

        System.out.println("Pengurangan : " +
            pengurangan(angka1, angka2));

        System.out.println("Perkalian   : " +
            perkalian(angka1, angka2));

        if (angka2 != 0) {
            System.out.println("Pembagian   : " +
                pembagian(angka1, angka2));
        } else {
            System.out.println("Pembagian   : Tidak bisa dibagi nol");
        }

        input.close();
    }
}
