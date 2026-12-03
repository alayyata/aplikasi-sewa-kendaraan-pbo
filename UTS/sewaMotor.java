/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

/**
 *
 * @author WINDOWS 11
 */
 class SewaMotor extends sewaKendaraan{
    private int jumlahHelm;

    public SewaMotor(String platNomor, String merkKendaraan, double tarifSewaPerHari, int jumlahHelm) {
        super(platNomor, merkKendaraan, tarifSewaPerHari);
        setJumlahHelm(jumlahHelm); // Menggunakan setter untuk validasi
    }
        
    // Getter
    public int getJumlahHelm() {
        return jumlahHelm;
    }

    // Setter dengan validasi
    public void setJumlahHelm(int jumlahHelm) {
        if (jumlahHelm >= 1 && jumlahHelm <= 2) {
            this.jumlahHelm = jumlahHelm;
        } else {
            System.out.println("[Validasi] Jumlah helm motor harus 1 atau 2. Diatur ke default 1 helm.");
            this.jumlahHelm = 1;
        }
    }

    @Override
    public String getDetailFasilitas() {
        return "Termasuk " + getJumlahHelm() + " Helm SNI & Jas Hujan";
    }

    @Override
    public double hitungTotalSewa(int lamaHari) {
        return getTarifSewaPerHari() * lamaHari;
        }
    }


