package com.mycompany.tugas2;

import java.util.Scanner;

public class tugas2no3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // ================= INPUT =================
        System.out.print("Masukkan Jam Masuk  : ");
        int jamMasuk = input.nextInt();

        System.out.print("Masukkan Jam Keluar : ");
        int jamKeluar = input.nextInt();

        // ================= PROSES =================
        int lamaParkir;
        int biaya;

        // Menghitung lama parkir
        if (jamKeluar >= jamMasuk) {
            lamaParkir = jamKeluar - jamMasuk;
        } else {
            lamaParkir = (12 - jamMasuk) + jamKeluar;
        }

        // Menghitung biaya parkir
        if (lamaParkir <= 2) {
            biaya = 1500;
        } else {
            biaya = 1500 + (lamaParkir - 2) * 1000;
        }

        // ================= OUTPUT =================
        System.out.println("\n=== HASIL PARKIR ===");
        System.out.println("Keterangan Tarif : Biaya parkir 2 jam pertama 1500 dan per jam berikutnya 1000");
        System.out.println("Jam Masuk        : " + jamMasuk);
        System.out.println("Jam Keluar       : " + jamKeluar);
        System.out.println("Lama Parkir      : " + lamaParkir + " jam");
        System.out.println("Biaya Parkir     : Rp" + biaya);
    }
}