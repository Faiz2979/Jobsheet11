package Jobsheet11;

import java.util.Scanner;

public class BankSampah15 {
    public static double[] inputSetoran(int n, Scanner sc) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }

    public static void tampilSetoran(double[] setoran) {
        System.out.println("DATA SETORAN NASABAH:");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + ": " + setoran[i] + " kg");
        }
    }

    public static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double s : setoran) {
            total += s;
        }
        return total;
    }

    public static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    public static int nasabahTerbanyak(double[] setoran) {
        int idxMax = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxMax]) {
                idxMax = i;
            }
        }
        return idxMax;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double hargaPerKg = 3000;

        System.out.print("Masukkan jumlah nasabah (N): ");
        int n = sc.nextInt();

        double[] setoran = inputSetoran(n, sc);
        tampilSetoran(setoran);

        System.out.println("SALDO SETIAP NASABAH: ");
        for (int i = 0; i < setoran.length; i++) {
            double saldo = hitungSaldo(setoran[i], hargaPerKg);
            System.out.println("Nasabah ke-" + (i + 1) + " - Saldo: Rp" + saldo);
        }

        double total = totalSetoran(setoran);
        int idxTerbanyak = nasabahTerbanyak(setoran);

        System.out.println("\nTotal berat setoran seluruh nasabah: " + total + " kg");
        System.out.println("Setoran terbesar: Nasabah ke-" + (idxTerbanyak + 1) + " (" + setoran[idxTerbanyak] + " kg)");

        sc.close();
    }
}