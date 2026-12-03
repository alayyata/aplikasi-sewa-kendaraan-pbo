/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

/**
 *
 * @author WINDOWS 11
 */
    class SewaMobil extends sewaKendaraan {
    private boolean pakaiSupir;
    private double biayaSupirPerHari;

    public SewaMobil(String platNomor, String merkKendaraan, double tarifSewaPerHari, boolean pakaiSupir) {
        super(platNomor, merkKendaraan, tarifSewaPerHari);
        this.pakaiSupir = pakaiSupir;
        setBiayaSupirPerHari(150000); // Nilai default biaya supir
    }

    
    public boolean getPakaiSupir() {
        return pakaiSupir;
    }

    // Setter untuk pakaiSupir
    public void setPakaiSupir(boolean pakaiSupir) {
        this.pakaiSupir = pakaiSupir;
    }

    // Getter untuk biayaSupirPerHari
    public double getBiayaSupirPerHari() {
        return biayaSupirPerHari;
    }

    // Setter dengan validasi untuk biayaSupirPerHari
    public void setBiayaSupirPerHari(double biayaSupirPerHari) {
        if (biayaSupirPerHari >= 0) {
            this.biayaSupirPerHari = biayaSupirPerHari;
        } else {
            System.out.println("[Validasi] Biaya supir tidak boleh negatif Diatur ke Rp 150.000.");
            this.biayaSupirPerHari = 150000;
        }
    }

    @Override
    public String getDetailFasilitas() {
        String layananSupir = getPakaiSupir() ? "Dengan Supir" : "Lepas Kunci (Tanpa Supir)";
        return "Full AC, Audio, Kapasitas 6 Orang (" + layananSupir + ")";
    }

    @Override
    public double hitungTotalSewa(int lamaHari) {
        double totalDasar = getTarifSewaPerHari() * lamaHari;
        if (getPakaiSupir()) {
            return totalDasar + (getBiayaSupirPerHari() * lamaHari);
        }
        return totalDasar;
    }
}


