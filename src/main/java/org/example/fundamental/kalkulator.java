package org.example.fundamental;

public class kalkulator {

    public static void main(String[] args) {
        System.out.println("===== TEST OPERASI INTEGER =====\n");

        testPenjumlahan();
        testPengurangan();
        testPerkalian();
        testPembagian();

        System.out.println("\n===== TEST INTEGER SELESAI! =====");
    }

    public static void testPenjumlahan() {
        System.out.println("TEST PENJUMLAHAN:");

        int hasil1 = basekalkulator.tambah(10, 5);
        System.out.println("  10 + 5 = " + hasil1);

        int hasil2 = basekalkulator.tambah(100, 50);
        System.out.println("  100 + 50 = " + hasil2);

        int hasil3 = basekalkulator.tambah(-10, 5);
        System.out.println("  -10 + 5 = " + hasil3);

        System.out.println();
    }

    public static void testPengurangan() {
        System.out.println("TEST Pengurangan:");

        int hasil1 = basekalkulator.kurang(10, 5);
        System.out.println("  10 - 5 = " + hasil1);

        int hasil2 = basekalkulator.kurang(100, 50);
        System.out.println("  100 - 50 = " + hasil2);

        int hasil3 = basekalkulator.kurang(-10, 5);
        System.out.println("  -10 - 5 = " + hasil3);

        System.out.println();
    }

    public static void testPerkalian() {
        System.out.println("TEST Perkalian");

        int hasil1 = basekalkulator.kali(5, 10);
        System.out.println("  5 x 10 = " + hasil1);

        int hasil2 = basekalkulator.kali(12, 0);
        System.out.println("  12 x 0 = " + hasil2);

        System.out.println();
    }

    public static void testPembagian() {
        System.out.println("TEST Pembagian");

        int hasil1 = basekalkulator.bagi(10, 5);
        System.out.println("  10 / 5 = " + hasil1);

        int hasil2 = basekalkulator.bagi(12, 3);
        System.out.println("  12 / 3 = " + hasil2);

        System.out.println();
    }
}