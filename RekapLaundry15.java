package Jobsheet11;

import java.util.Scanner;

public class RekapLaundry15 {
    static String[] layanan = { "Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express" };
    static int[] hargaPerKg = { 6000, 8000, 5000, 12000 };
    static String[] namaHari = { "Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu" };

    public static void inputData(int[][] data, Scanner sc) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("Input berat cucian untuk layanan " + layanan[i] + ":");
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  Hari " + namaHari[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    public static void tampilTabel(int[][] data) {
        System.out.println("REKAP BERAT CUCIAN (KG)");
        System.out.printf("%-15s %-12s", "Layanan", "Harga/kg");
        for (String h : namaHari) {
            System.out.printf("%-10s", h);
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s Rp%-10d", layanan[i], hargaPerKg[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-10d", data[i][j]);
            }
            System.out.println();
        }
    }

    public static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    public static void tampilLayananTertinggi(int[][] data) {
        int idxMax = 0;
        int maxTotal = totalPerLayanan(data, 0);

        for (int i = 1; i < data.length; i++) {
            int total = totalPerLayanan(data, i);
            if (total > maxTotal) {
                maxTotal = total;
                idxMax = i;
            }
        }

        System.out.println("\nLayanan dengan total berat tertinggi: " + layanan[idxMax] + " (" + maxTotal + " kg)");
    }

    public static int hariTersibuk(int[][] data) {
        int jumlahHari = data[0].length;
        int idxHariMax = 0;
        int maxBeratHari = 0;

        for (int i = 0; i < data.length; i++) {
            maxBeratHari += data[i][0];
        }

        for (int j = 1; j < jumlahHari; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > maxBeratHari) {
                maxBeratHari = totalHari;
                idxHariMax = j;
            }
        }

        return idxHariMax;
    }

    public static void hitungPendapatan(int[][] data) {
        int totalPendapatan = 0;
        System.out.println("PENDAPATAN PER LAYANAN ");
        for (int i = 0; i < data.length; i++) {
            int berat = totalPerLayanan(data, i);
            int pendapatan = berat * hargaPerKg[i];
            totalPendapatan += pendapatan;
            System.out.println(layanan[i] + ": " + berat + " kg x Rp" + hargaPerKg[i] + " = Rp" + pendapatan);
        }
        System.out.println("Total pendapatan selama 6 hari: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] data = new int[layanan.length][namaHari.length];

        inputData(data, sc);
        tampilTabel(data);
        tampilLayananTertinggi(data);

        int idxTersibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + namaHari[idxTersibuk]);

        hitungPendapatan(data);
        sc.close();
    }
}