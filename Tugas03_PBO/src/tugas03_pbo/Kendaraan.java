/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Kyraa
 */
package Tugas03_PBO;

public class Kendaraan {
    private int idKendaraan;
    private String namaKendaraan;
    private String jenisKendaraan;
    private String platNomor;
    private String statusServis;

    // Constructor 1 - tanpa parameter
    public Kendaraan() {
        this.idKendaraan = 0;
        this.namaKendaraan = "Unknown";
        this.jenisKendaraan = "Umum";
        this.platNomor = "-";
        this.statusServis = "Belum Diservis";
    }

    // Constructor 2 - dengan nama dan plat nomor
    public Kendaraan(String namaKendaraan, String platNomor) {
        this.idKendaraan = 1;
        this.namaKendaraan = namaKendaraan;
        this.jenisKendaraan = "Umum";
        this.platNomor = platNomor;
        this.statusServis = "Menunggu";
    }

    // Constructor 3 - lengkap
    public Kendaraan(int idKendaraan, String namaKendaraan, String jenisKendaraan,
                     String platNomor, String statusServis) {
        this.idKendaraan = idKendaraan;
        this.namaKendaraan = namaKendaraan;
        this.jenisKendaraan = jenisKendaraan;
        this.platNomor = platNomor;
        this.statusServis = statusServis;
    }

    public int getIdKendaraan() { return idKendaraan; }
    public String getNamaKendaraan() { return namaKendaraan; }
    public String getJenisKendaraan() { return jenisKendaraan; }
    public String getPlatNomor() { return platNomor; }
    public String getStatusServis() { return statusServis; }

    public void setIdKendaraan(int idKendaraan) { this.idKendaraan = idKendaraan; }
    public void setNamaKendaraan(String namaKendaraan) { this.namaKendaraan = namaKendaraan; }
    public void setJenisKendaraan(String jenisKendaraan) { this.jenisKendaraan = jenisKendaraan; }
    public void setPlatNomor(String platNomor) { this.platNomor = platNomor; }
    public void setStatusServis(String statusServis) { this.statusServis = statusServis; }

    public void create() {
        System.out.println("=== CREATE ===");
        System.out.println("SQL: INSERT INTO kendaraan (id_kendaraan, nama_kendaraan, jenis_kendaraan, plat_nomor, status_servis) VALUES ("
                + idKendaraan + ", '" + namaKendaraan + "', '" + jenisKendaraan
                + "', '" + platNomor + "', '" + statusServis + "')");
    }

    public String read() {
        System.out.println("=== READ ===");
        System.out.println("SQL: SELECT * FROM kendaraan WHERE id_kendaraan = " + idKendaraan);
        return "ID: " + idKendaraan + " | Nama: " + namaKendaraan + " | Jenis: " + jenisKendaraan
                + " | Plat: " + platNomor + " | Status: " + statusServis;
    }

    public void update(String statusBaru, String platBaru) {
        System.out.println("=== UPDATE ===");
        System.out.println("SQL: UPDATE kendaraan SET status_servis = '" + statusBaru
                + "', plat_nomor = '" + platBaru + "' WHERE id_kendaraan = " + idKendaraan);
        this.statusServis = statusBaru;
        this.platNomor = platBaru;
    }

    public void delete() {
        System.out.println("=== DELETE ===");
        System.out.println("SQL: DELETE FROM kendaraan WHERE id_kendaraan = " + idKendaraan);
    }

    public void tampilInfo() {
        System.out.println("--- Info Kendaraan ---");
        System.out.println("ID        : " + idKendaraan);
        System.out.println("Nama      : " + namaKendaraan);
        System.out.println("Jenis     : " + jenisKendaraan);
        System.out.println("Plat Nomor: " + platNomor);
        System.out.println("Status    : " + statusServis);
    }
}