/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tugas03_pbo;

import Tugas03_PBO.Kendaraan;
import Tugas03_PBO.KendaraanVIP;

/**
 *
 * @author Kyraa
 */
public class MainKendaraan {
    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("      BENGKEL KENDARAAN - JAVA OOP      ");
        System.out.println("========================================\n");

        // ---- OBJECT DARI CLASS KENDARAAN ----

        // Object dari Constructor 1 (tanpa parameter)
        Kendaraan k1 = new Kendaraan();
        k1.setIdKendaraan(1);
        k1.setNamaKendaraan("Honda Beat");
        k1.setJenisKendaraan("Motor");
        k1.setPlatNomor("DA 1234 ABC");
        k1.setStatusServis("Ganti Oli");
        System.out.println("[Kendaraan 1]");
        k1.tampilInfo();
        k1.create();
        System.out.println(k1.read());
        k1.update("Selesai", "DA 1234 ABC");
        k1.delete();

        // Object dari Constructor 2 (nama & plat nomor)
        Kendaraan k2 = new Kendaraan("Honda Vario", "DA 5678 YZ");
        System.out.println("\n[Kendaraan 2]");
        k2.tampilInfo();
        k2.create();
        System.out.println(k2.read());
        k2.update("Dalam Pengerjaan", "DA 5678 YZ");
        k2.delete();

        // Object dari Constructor 3 (lengkap)
        Kendaraan k3 = new Kendaraan(3, "Yamaha NMAX", "Motor", "DA 1357 ZZ", "Bore Up");
        System.out.println("\n[Kendaraan 3]");
        k3.tampilInfo();
        k3.create();
        System.out.println(k3.read());
        k3.update("Selesai", "DA 1357 ZZ");
        k3.delete();

        // ---- OBJECT DARI CLASS KENDARAAN PREMIUM (Turunan) ----

        System.out.println("\n========================================");
        System.out.println("         KENDARAAN PREMIUM              ");
        System.out.println("========================================");

        KendaraanVIP kp1 = new KendaraanVIP(
                4, "Ducati Superleggera V4", "Motor", "DA 8888 VIP", "Full Service",
                "Wahyu", 2500000);
        System.out.println("\n[KendaraanVIP]");
        kp1.tampilInfoVIP();
        kp1.create();
        System.out.println(kp1.read());
        kp1.update("Selesai", "DA 8888 VIP");
        kp1.delete();
        kp1.hitungTotalBiaya();
    }
}