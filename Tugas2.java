package com.mycompany.tugas2;

import java.util.Scanner;

public class Tugas2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // ================= INPUT =================
        System.out.print("Masukkan bilangan pertama: ");
        int a = input.nextInt();

        System.out.print("Masukkan bilangan kedua: ");
        int b = input.nextInt();

        System.out.print("Masukkan bilangan ketiga: ");
        int c = input.nextInt();

        // ================= PROSES =================
        boolean ribuanA = prosesCekRibuan(a);
        boolean ribuanB = prosesCekRibuan(b);
        boolean ribuanC = prosesCekRibuan(c);

        // ================= OUTPUT =================
        tampilkanHasil(a, ribuanA);
        tampilkanHasil(b, ribuanB);
        tampilkanHasil(c, ribuanC);
    }

    // ===== PROSES: Mengecek ribuan =====
    public static boolean prosesCekRibuan(int angka) {
        return angka >= 1000 && angka <= 9999;
    }

    // ===== OUTPUT: Menampilkan hasil =====
    public static void tampilkanHasil(int angka, boolean hasil) {
        if (hasil) {
            System.out.println(angka + " adalah bilangan ribuan");
        } else {
            System.out.println(angka + " bukan bilangan ribuan");
        }
    }
}
