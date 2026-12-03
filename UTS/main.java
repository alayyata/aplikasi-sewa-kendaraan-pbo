/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

/**
 *
 * @author WINDOWS 11
 */
import java.util.Scanner;
class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Menyiapkan daftar variasi unit kendaraan (Polymorphism dalam Array)
        sewaKendaraan[] daftarKendaraan = {
            new SewaMotor("AG 4512 AB", "Honda Vario 160", 85000, 2),
            new SewaMotor("AG 3319 XY", "Yamaha NMAX 155", 110000, 2),
            new SewaMotor("AG 7721 KL", "Vespa Sprint 150", 160000, 2),
            new SewaMobil("AG 9910 EF", "Honda Brio (City Car)", 300000, false),
            new SewaMobil("AG 1829 CD", "Toyota Avanza (MPV)", 350000, false),
            new SewaMobil("AG 5501 GH", "Toyota Innova Reborn", 550000, false)
        };

        System.out.println("=== APLIKASI RENTAL KENDARAAN WISATA ===");
        System.out.println("Daftar Unit Kendaraan Tersedia:");
        
        // Menampilkan seluruh variasi kendaraan secara otomatis
        for (int i = 0; i < daftarKendaraan.length; i++) {
            sewaKendaraan k = daftarKendaraan[i];
            String jenis = (k instanceof SewaMotor) ? "[Motor]" : "[Mobil]";
            System.out.println((i + 1) + ". " + jenis + " " + k.getMerkKendaraan() 
                               + " (" + k.getPlatNomor() + ") - Rp " + k.getTarifSewaPerHari() + "/hari");
        }

        System.out.print("\nPilih nomor kendaraan (1-" + daftarKendaraan.length + "): ");
        int pilihan = input.nextInt();

        // Validasi pilihan menu
        if (pilihan < 1 || pilihan > daftarKendaraan.length) {
            System.out.println("Nomor pilihan tidak valid!");
            input.close();
            return;
        }

        // Mengambil objek kendaraan sesuai pilihan pengguna
        sewaKendaraan kendaraanTerpilih = daftarKendaraan[pilihan - 1];

        System.out.print("Masukkan lama sewa (hari): ");
        int lamaHari = input.nextInt();

        // Opsi tambahan khusus sesuai tipe objek (Downcasting aman dengan instanceof)
        if (kendaraanTerpilih instanceof SewaMotor) {
            System.out.print("Jumlah helm yang dipinjam (1 atau 2): ");
            int helm = input.nextInt();
            ((SewaMotor) kendaraanTerpilih).setJumlahHelm(helm);
        } else if (kendaraanTerpilih instanceof SewaMobil) {
            System.out.print("Apakah menggunakan jasa supir? (true/false)"
                    + "): ");
            boolean supir = input.nextBoolean();
            ((SewaMobil) kendaraanTerpilih).setPakaiSupir(supir);
        }

        // Cetak struk akhir
        System.out.println("\nMemproses transaksi...");
        kendaraanTerpilih.cetakStrukSewa(lamaHari);

    }
}



