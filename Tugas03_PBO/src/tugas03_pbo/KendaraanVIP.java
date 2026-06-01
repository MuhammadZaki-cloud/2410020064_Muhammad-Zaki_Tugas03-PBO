/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Kyraa
 */
package Tugas03_PBO;

public class KendaraanVIP extends Kendaraan {

    private String namaMekanik;
    private double biayaServis;

    public KendaraanVIP(int idKendaraan, String namaKendaraan, String jenisKendaraan,
                            String platNomor, String statusServis,
                            String namaMekanik, double biayaServis) {
        super(idKendaraan, namaKendaraan, jenisKendaraan, platNomor, statusServis);
        this.namaMekanik = namaMekanik;
        this.biayaServis = biayaServis;
    }

    public String getNamaMekanik() { return namaMekanik; }
    public void setNamaMekanik(String namaMekanik) { this.namaMekanik = namaMekanik; }
    public double getBiayaServis() { return biayaServis; }
    public void setBiayaServis(double biayaServis) { this.biayaServis = biayaServis; }

    public double hitungTotalBiaya() {
        double total = biayaServis + (biayaServis * 10.0 / 100);
        System.out.println("Biaya servis    : Rp" + biayaServis);
        System.out.println("Pajak (10%)     : Rp" + (biayaServis * 10.0 / 100));
        System.out.println("Total biaya     : Rp" + total);
        return total;
    }

    public void tampilInfoVIP() {
        tampilInfo();
        System.out.println("Mekanik   : " + namaMekanik);
        System.out.println("Biaya     : Rp" + biayaServis);
        System.out.println("--- Rincian Biaya ---");
        hitungTotalBiaya();
    }
}