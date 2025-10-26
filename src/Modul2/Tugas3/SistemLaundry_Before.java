package Modul2.Tugas3;
import java.util.Scanner;

public class SistemLaundry_Before {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Pertama
        String namaPelanggan;
        double beratKg;
        String jenisLaundry;
        double hargaPerKg = 0;
        double totalHarga;
        double diskon = 0;
        double bayarAkhir;

        System.out.println("== SISTEM LAUNDRY SEDERHANA ===");
        System.out.print("Masukkan Nama: ");
        namaPelanggan = input.nextLine();

        System.out.print("Masukkan Berat Cucian (kg): ");
        beratKg = input.nextDouble();
        input.nextLine();

        System.out.println("\nPilih Jenis Laundry:");
        System.out.println("1. Cuci Kering - Rp5000/kg");
        System.out.println("2. Cuci Setrika - Rp8000/kg");
        System.out.println("3. Express (1 Hari) - Rp14000/kg");
        System.out.print("Masukkan pilihan (1/2/3): ");
        int pilihan = input.nextInt();

        // Penentuan harga
        if (pilihan == 1) {
            jenisLaundry = "Cuci Kering";
            hargaPerKg = 5000;
        } else if (pilihan == 2) {
            jenisLaundry = "Cuci Setrika";
            hargaPerKg = 8000;
        } else if (pilihan == 3) {
            jenisLaundry = "Express (1 Hari)";
            hargaPerKg = 14000;
        } else {
            System.out.println("Pilihan tidak ada.");
            input.close();
            return;
        }

        // Hitung total harga
        totalHarga = hargaPerKg * beratKg;

        // Hitung diskon
        if (beratKg > 5) {
            diskon = totalHarga * 0.1;
        }

        // Hitung total bayar akhir
        bayarAkhir = totalHarga - diskon;

        // Cetak struk pembayaran
        System.out.println("\n=== STRUK PEMBAYARAN ===");
        System.out.println("Nama Pelanggan : " + namaPelanggan);
        System.out.println("Jenis Laundry  : " + jenisLaundry);
        System.out.println("Berat Cucian   : " + beratKg + " kg");
        System.out.println("Harga per Kg   : Rp" + hargaPerKg);
        System.out.println("Total Harga    : Rp" + totalHarga);
        System.out.println("Diskon         : Rp" + diskon);
        System.out.println("Total Bayar    : Rp" + bayarAkhir);
        System.out.println("--------------------------");
        System.out.println("Terima kasih sudah menggunakan layanan kami!");

        input.close();
    }
}
