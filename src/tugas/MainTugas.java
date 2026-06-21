package tugas;

// Nama : Gusti Achmad Reza Anana
// NPM  : 2410010130

public class MainTugas {

    public static void main(String[] args) {

        String[] kategori = {
                "Elektronik",
                "Aksesoris",
                "Peralatan Kantor"
        };

        System.out.println("=== KATEGORI BARANG ===");

        for (String k : kategori) {
            System.out.println("- " + k);
        }

        System.out.println();

        Gudang gudang = new Gudang("barang.txt");

        gudang.tambahBarang(
                new Barang("Laptop", 7000000, 5));

        gudang.tambahBarang(
                new Barang("Mouse", 150000, 20));

        gudang.tambahBarang(
                new Barang("Keyboard", 300000, 10));

        gudang.tambahBarang(
                new Barang("Printer", 2500000, 3));

        gudang.tambahBarang(
                new Barang("Monitor", 1800000, 4));

        System.out.println("DATA SEBELUM DISIMPAN");
        gudang.tampilkanSemua();

        gudang.simpanKeBerkas();

        System.out.println();

        Gudang gudangBaru =
                new Gudang("barang.txt");

        gudangBaru.muatDariBerkas();

        System.out.println();
        System.out.println("DATA HASIL MEMBACA FILE");

        gudangBaru.tampilkanSemua();

        System.out.println();
        System.out.println(
                "Total Nilai Persediaan = Rp"
                        + gudangBaru.totalNilai()
        );
    }
}