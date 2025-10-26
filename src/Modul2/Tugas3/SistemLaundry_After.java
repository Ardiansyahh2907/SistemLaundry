package Modul2.Tugas3;

import java.util.Scanner;

/**
 * Kelas {@code SistemLaundry_After} merupakan sebuah simulasi sistem laundry sederhana
 * Program ini juga menerapkan beberapa konsep refactoring.
 *
 * <p>Fitur utama:
 * <ul>
 *  <li>Input data pelanggan dan cucian</li>
 *  <li>Perhitungan total harga dan diskon</li>
 *  <li>Pencetakan struk pembayaran</li>
 *  </ul>
 *  </p>
 *
 */
public class SistemLaundry_After {
    /** Batas berat cucian yang mendapatkan diskon */
    public static final int BATAS_DISKON = 5;

    /** Persentase diskon yang diberikan jika berat melebihi batas */
    public static final double PERSEN_DISKON = 0.1;

    /**
     * Method utama yang menjalankan program laundry.
     *
     * @param args argumen baris perintah
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String nama;
        double beratKg;
        String jenis;
        double hargaPerKg = 0;
        double totalHarga;
        double diskon = 0;
        double bayarAkhir;

        System.out.println("== SISTEM LAUNDRY SEDERHANA ===");
        System.out.print("Masukkan Nama: ");
        nama = inputPelanggan(input);

        System.out.print("Masukkan Berat Cucian (kg): ");
        beratKg = inputBerat(input);
        input.nextLine();

        System.out.println("\nPilih Jenis Laundry:");
        System.out.println("1. Cuci Kering - Rp5000/kg");
        System.out.println("2. Cuci Setrika - Rp8000/kg");
        System.out.println("3. Express (1 Hari) - Rp14000/kg");
        System.out.print("Masukkan pilihan (1/2/3): ");
        int pilihan = inputPilihan(input);

        if (pilihan == 1) {
            jenis = "Cuci Kering";
            hargaPerKg = 5000;
        } else if (pilihan == 2) {
            jenis = "Cuci Setrika";
            hargaPerKg = 8000;
        } else if (pilihan == 3) {
            jenis = "Express (1 Hari)";
            hargaPerKg = 14000;
        } else {
            System.out.println("Pilihan tidak ada.");
            input.close();
            return;
        }

        totalHarga = hargaPerKg * beratKg;

        if (beratKg > BATAS_DISKON) {
            diskon = getDiskon(totalHarga);
        }

        /**
         * Mencetak struk pembayaran lengkap berdasarkan data transaksi.
         *
         * @param nama nama pelanggan
         * @param jenis jenis layanan laundry
         * @param beratKg berat cucian
         * @param hargaPerKg harga per kilogram
         * @param totalHarga total harga sebelum diskon
         * @param diskon total diskon yang didapatkan
         * @param bayarAkhir total harga yang harus dibayar setelah diskon
         */
        bayarAkhir = totalHarga - diskon;
        System.out.println("\n=== STRUK PEMBAYARAN ===");
        System.out.println("Nama Pelanggan : " + nama);
        System.out.println("Jenis Laundry  : " + jenis);
        System.out.println("Berat Cucian   : " + beratKg + " kg");
        System.out.println("Harga per Kg   : Rp" + hargaPerKg);
        System.out.println("Total Harga    : Rp" + totalHarga);
        System.out.println("Diskon         : Rp" + diskon);
        System.out.println("Total Bayar    : Rp" + bayarAkhir);
        System.out.println("--------------------------");
        System.out.println("Terima kasih sudah menggunakan layanan kami!");
        input.close();
    }

    /**
     * Menghitung nilai diskon berdasarkan total harga.
     *
     * @param totalHarga total harga sebelum diskon
     * @return nilai diskon yang diperoleh
     */
    private static double getDiskon(double totalHarga) {
        double diskon;
        diskon = totalHarga * PERSEN_DISKON;
        return diskon;
    }

    /**
     * Menerima input pilihan jenis laundry dari pengguna.
     *
     * @param input objek {@link Scanner} untuk membaca input pengguna
     * @return angka pilihan laundry (1, 2, atau 3)
     */
    private static int inputPilihan(Scanner input) {
        int pilihan = input.nextInt();
        return pilihan;
    }

    /**
     * Menerima input berat cucian dari pengguna.
     *
     * @param input objek {@link Scanner} untuk membaca input pengguna
     * @return berat cucian dalam kilogram
     */
    private static double inputBerat(Scanner input) {
        double beratKg;
        beratKg = input.nextDouble();
        return beratKg;
    }

    /**
     * Menerima input nama pelanggan dari pengguna.
     *
     * @param input objek {@link Scanner} untuk membaca input pengguna
     * @return nama pelanggan dalam bentuk string
     */
    private static String inputPelanggan(Scanner input) {
        String namaPelanggan;
        namaPelanggan = input.nextLine();
        return namaPelanggan;
    }
}
