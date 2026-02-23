package com.mycompany.tugas2;

import java.util.Scanner;

public class tugas2no2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // ===== INPUT =====
        System.out.print("Masukkan angka pertama: ");
        int a = input.nextInt();

        System.out.print("Masukkan angka kedua: ");
        int b = input.nextInt();

        System.out.print("Masukkan angka ketiga: ");
        int c = input.nextInt();

        // ===== PROSES =====
        int terbesar = a;

        if (b > terbesar) {
            terbesar = b;
        }

        if (c > terbesar) {
            terbesar = c;
        }

        // ===== OUTPUT =====
        System.out.println("Nilai terbesar adalah: " + terbesar);
    }
}