/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

import java.util.HashSet;

/**
 *
 * @author WINDOWS 11
 */
public abstract class sewaKendaraan implements interfaceSewaKendaraan {
    
    private String platNomor;
    private String merkKendaraan;
    private double tarifSewaPerHari;

    public sewaKendaraan(String platNomor, String merkKendaraan, double tarifSewaPerHari) {
        setPlatNomor(platNomor);
        this.merkKendaraan = merkKendaraan;
        setTarifSewaPerHari(tarifSewaPerHari);
    }

    // Getter & Setter beserta validasi data
    public String getPlatNomor() {
        return platNomor;
    }

    public void setPlatNomor(String platNomor) {
        if (platNomor != null && !platNomor.trim().isEmpty()) {
            this.platNomor = platNomor;
        } else {
            this.platNomor = "N 0000 XX";
        }
    }

    public String getMerkKendaraan() {
        return merkKendaraan;
    }

    public void setMerkKendaraan(String merkKendaraan) {
        this.merkKendaraan = merkKendaraan;
    }

    public double getTarifSewaPerHari() {
        return tarifSewaPerHari;
    }

    public void setTarifSewaPerHari(double tarifSewaPerHari) {
        if (tarifSewaPerHari > 0) {
            this.tarifSewaPerHari = tarifSewaPerHari;
        } else {
            System.out.println("[Validasi] Tarif sewa tidak boleh <= 0. Diatur ke Rp 50.000.");
            this.tarifSewaPerHari = 50000;
        }
    }

    // Indikator e: Abstract Method yang wajib diimplementasikan oleh Subclass
    public abstract String getDetailFasilitas();

    // Implementasi method dari interface LayananRental
    @Override
    public void cetakStrukSewa(int lamaHari) {
        if (lamaHari <= 0) {
            System.out.println("[Validasi] Lama hari sewa minimal 1 hari!");
            return;
        }
        System.out.println("==========================================");
        System.out.println("Kendaraan     : " + getMerkKendaraan() + " (" + getPlatNomor() + ")");
        System.out.println("Fasilitas     : " + getDetailFasilitas());
        System.out.println("Tarif/Hari    : Rp " + getTarifSewaPerHari());
        System.out.println("Lama Sewa     : " + lamaHari + " hari");
        System.out.println("Total Tagihan : Rp " + hitungTotalSewa(lamaHari));
        System.out.println("==========================================");
    }
}


