import java.util.Scanner;

public class Day90 {
    static void salam(String nama) {
        System.out.println("Halo " + nama);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan nama: ");
        String nama = in.nextLine();

        salam(nama);
    }
}
