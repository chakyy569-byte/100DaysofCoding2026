public class Day94 {

    static void tampilkanBiodata(String nama, String prodi, int umur) {
        System.out.println("Nama  : " + nama);
        System.out.println("Prodi : " + prodi);
        System.out.println("Umur  : " + umur + " tahun");
    }

    public static void main(String[] args) {

        System.out.println("=== BIODATA MAHASISWA ===");

        tampilkanBiodata("Chakyy", "Informatika", 19);
    }
}
