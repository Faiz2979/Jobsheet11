package Jobsheet11;

import java.util.Scanner;

public class Kafe15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan nama pelanggan: ");
        String namaPelanggan = sc.nextLine();
        System.out.print("Apakah pelanggan adalah member? (true/false): ");
        boolean isMember = sc.nextBoolean();
        System.out.print("Masukkan jam kunjungan (1-24): ");
        int jamKunjung = sc.nextInt();
        Menu(namaPelanggan, isMember, jamKunjung);

        sc.close();
    }

    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {

        System.out.println("Selamat Datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, Anda mendapatkan diskon 10% untuk setiap pembelian.");
        }

        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }

        System.out.println("Menu Resto Kafe");
        System.out.println("1. Kopi Hitam - Rp15.000");
        System.out.println("2. Cappuccino - Rp20.000");
        System.out.println("3. Latte - Rp22.000");
        System.out.println("4. TehTarik - Rp12.000");
        System.out.println("5. Roti Bakar - Rp10.000");
        System.out.println("6. Mie Goreng - Rp18.000");
        System.out.println("Silahkan Pilih Menu yang Anda Inginkan (1-6):");
    }
}
