package Jobsheet11;

import java.util.Scanner;

public class RekapLaundryDinamis15 {
    public static void inputData(int[][] data, String[] layanan, int jumlahHari, Scanner sc) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("Input berat cucian untuk layanan " + layanan[i] + ":");
            for (int j = 0; j < jumlahHari; j++) {
                System.out.print("  Hari ke-" + (j + 1) + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    public static void tampilTabel(int[][] data, String[] layanan, int[] hargaPerKg, int jumlahHari) {
        System.out.println("\n=== REKAP BERAT CUCIAN (KG) ===");
        System.out.printf("%-15s %-12s", "Layanan", "Harga/kg");
        for (int j = 0; j < jumlahHari; j++) {
            System.out.printf("%-12s", "Hari ke-" + (j + 1));
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s Rp%-10d", layanan[i], hargaPerKg[i]);
            for (int j = 0; j < jumlahHari; j++) {
                System.out.printf("%-12d", data[i][j]);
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

    public static void tampilLayananTertinggi(int[][] data, String[] layanan) {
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

    public static int hariTersibuk(int[][] data, int jumlahHari) {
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

    public static void hitungPendapatan(int[][] data, String[] layanan, int[] hargaPerKg, int jumlahHari) {
        int totalPendapatan = 0;
        System.out.println("\n=== PENDAPATAN PER LAYANAN ===");
        for (int i = 0; i < data.length; i++) {
            int berat = totalPerLayanan(data, i);
            int pendapatan = berat * hargaPerKg[i];
            totalPendapatan += pendapatan;
            System.out.println(layanan[i] + ": " + berat + " kg x Rp" + hargaPerKg[i] + " = Rp" + pendapatan);
        }
        System.out.println("Total pendapatan selama " + jumlahHari + " hari: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = sc.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = sc.nextInt();
        sc.nextLine();

        String[] layanan = new String[jumlahLayanan];
        int[] hargaPerKg = new int[jumlahLayanan];
        int[][] data = new int[jumlahLayanan][jumlahHari];

        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.print("Masukkan nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine();
            System.out.print("Masukkan harga per kg untuk " + layanan[i] + ": ");
            hargaPerKg[i] = sc.nextInt();
            sc.nextLine();
        }

        inputData(data, layanan, jumlahHari, sc);
        tampilTabel(data, layanan, hargaPerKg, jumlahHari);
        tampilLayananTertinggi(data, layanan);

        int idxTersibuk = hariTersibuk(data, jumlahHari);
        System.out.println("Hari tersibuk: Hari ke-" + (idxTersibuk + 1));

        hitungPendapatan(data, layanan, hargaPerKg, jumlahHari);
        sc.close();
    }
}