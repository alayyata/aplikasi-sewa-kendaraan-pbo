# Aplikasi Rental Kendaraan Wisata

## Deskripsi Aplikasi
Aplikasi berbasis Java untuk mensimulasikan sistem penyewaan kendaraan wisata (motor dan mobil). Program ini mengelola data kendaraan, menghitung total biaya sewa secara otomatis berdasarkan durasi hari penyewaan serta layanan tambahan (jumlah helm atau jasa supir wisata), dan mencetak struk transaksi. Aplikasi dapat dijalankan melalui **Console/Terminal** maupun antarmuka grafis **GUI (Java Swing JFrame Form)**.

## Fitur Utama
1. **Pilihan Variasi Kendaraan:** Menyediakan pilihan unit Motor (Honda Vario 160, Yamaha NMAX 155, Vespa Sprint 150) dan Mobil (Honda Brio, Toyota Avanza, Toyota Innova Reborn).
2. **Opsi Layanan Dinamis:** Pengaturan jumlah helm (1 atau 2) khusus untuk penyewaan motor, serta opsi tambahan jasa supir wisata (+Rp 150.000/hari) khusus untuk penyewaan mobil.
3. **Validasi Data Otomatis:** Mencegah input tarif negatif/nol, durasi sewa kurang dari 1 hari, dan batas maksimal jumlah helm.
4. **Dua Mode Antarmuka:** Mendukung mode terminal interaktif (`main.java`) dan tampilan desktop GUI (`fromSewa.java`).

## Penerapan Konsep Pemrograman Berorientasi Objek (PBO)
- **Class dan Object:** Program dibangun menggunakan struktur multi-class terpisah dalam package `UTS` (`interfaceSewaKendaraan`, `sewaKendaraan`, `sewaMotor`, `sewaMobil`, `main`, dan `fromSewa`).
- **Attribute dan Method:** Menggunakan atribut spesifik kendaraan serta method berparameter seperti `hitungTotalSewa(int lamaHari)` dan `cetakStrukSewa(int lamaHari)`.
- **Encapsulation:** Seluruh atribut pada class `sewaKendaraan`, `sewaMotor`, dan `sewaMobil` menggunakan access modifier `private` dengan method *getter* dan *setter* yang dilengkapi validasi.
- **Inheritance:** Class `sewaMotor` dan `sewaMobil` mewarisi atribut dan method umum dari superclass `sewaKendaraan` menggunakan kata kunci `extends`.
- **Abstraction:** `sewaKendaraan` dideklarasikan sebagai `abstract class` dengan abstract method `getDetailFasilitas()` yang wajib diimplementasikan oleh subclass.
- **Interface:** `interfaceSewaKendaraan` menjadi kontrak standar transaksi rental yang diimplementasikan oleh `sewaKendaraan` menggunakan `implements`.
- **Polymorphism:** Menggunakan referensi tipe superclass (`sewaKendaraan[]`) serta *method overriding* (`@Override`) pada `hitungTotalSewa()` dan `getDetailFasilitas()` sehingga perhitungan biaya dan fasilitas menyesuaikan jenis objek saat runtime.

## Struktur File (Package `UTS`)
- `interfaceSewaKendaraan.java` — Interface kontrak transaksi rental.
- `sewaKendaraan.java` — Abstract superclass kendaraan wisata.
- `sewaMotor.java` — Subclass penyewaan motor.
- `sewaMobil.java` — Subclass penyewaan mobil.
- `main.java` — Class utama untuk menjalankan program via Console/Terminal.
- `fromSewa.java` & `fromSewa.form` — JFrame Form untuk menjalankan program via GUI Java Swing.

## Cara Menjalankan Program

### A. Melalui NetBeans IDE
1. Buka proyek di **NetBeans IDE**.
2. Untuk menjalankan tampilan **GUI**: klik kanan `fromSewa.java` > pilih **Run File** (atau tekan `Shift + F6`).
3. Untuk menjalankan tampilan **Console**: klik kanan `main.java` > pilih **Run File**.

### B. Melalui Terminal / Command Prompt (CMD)
1. Buka terminal dan arahkan ke folder `src` (di luar folder package `UTS`).
2. Kompilasi seluruh file Java:
   ```bash
   javac UTS/*.java
   ```
3. Jalankan mode Console atau GUI:
   ```bash
   java UTS.main
   ```
   *(atau `java UTS.fromSewa` untuk membuka jendela GUI)*
## Class Diagram UML
![Class Diagram Rental Kendaraan](Diagram%20Sewa%20Kendaraan%20GUI.drawio.png)
