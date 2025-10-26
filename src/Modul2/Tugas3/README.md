# 🧺 Sistem Laundry Sederhana (Refactored)

Program ini merupakan simulasi **Sistem Laundry Sederhana** berbasis konsol.  
Dibuat menggunakan **bahasa Java** dan telah melalui proses **Refactoring** serta dokumentasi **JavaDoc**.

---

## 📘 Deskripsi Program
Program ini memungkinkan pengguna untuk:
- Memasukkan data pelanggan dan berat cucian.
- Memilih jenis layanan laundry (Cuci Kering, Cuci Setrika, Express).
- Menghitung total harga, diskon otomatis jika berat > 5 kg.
- Menampilkan struk pembayaran lengkap.

---

## 🧩 Fitur Utama
- **Input pelanggan dan cucian**
- **Hitung total harga otomatis**
- **Diskon otomatis (10%) jika berat > 5 kg**
- **Struk pembayaran**
- **Dokumentasi dengan JavaDoc**
- **Refactoring untuk peningkatan keterbacaan kode**

---

## 🛠️ Refactoring yang Diterapkan
1. **Rename Variable**  
   Mengubah nama variabel agar lebih deskriptif (`totalHrga` → `totalHarga`).
2. **Introduce Constant**  
   Menambahkan `BATAS_DISKON` dan `PERSEN_DISKON` sebagai konstanta.
3. **Extract Method**  
   Memisahkan logika tertentu menjadi method mandiri seperti `getDiskon()`.
4. **Encapsulate Input**  
   Memindahkan proses input ke method seperti `inputPelanggan()`, `inputBerat()`, dan `inputPilihan()`.
5. **Improve Readability**  
   Menyusun ulang urutan kode dan menambah JavaDoc untuk setiap method.

---

## Cara Menjalankan Program

1. Buka terminal (Command Prompt, Git Bash, atau PowerShell)
2. Arahkan ke folder tempat file berada, misalnya:
   ```bash
   cd "D:/Semester 3/Codelab/src/Modul2/Tugas3"
