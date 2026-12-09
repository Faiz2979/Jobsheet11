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

        int totalKeseluruhan = 0;
        String lanjut;

        do {
            System.out.print("Masukkan nomor menu (1-6): ");
            int pilihanMenu = sc.nextInt();

            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
            } else {
                System.out.print("Masukkan jumlah item yang ingin dipesan: ");
                int banyakItem = sc.nextInt();
                totalKeseluruhan += hitungTotalHarga15(pilihanMenu, banyakItem);
            }

            System.out.print("Pesan menu lain? (y/n): ");
            lanjut = sc.next();
        } while (lanjut.equalsIgnoreCase("y"));

        System.out.print("Masukkan kode promo: ");
        String kodePromo = sc.next();

        int besarDiskon = hitungDiskon(totalKeseluruhan, kodePromo, isMember);
        int totalBayar = totalKeseluruhan - besarDiskon;

        System.out.println("Total harga: Rp" + totalKeseluruhan);
        System.out.println("Besar diskon: Rp" + besarDiskon);
        System.out.println("Total yang harus dibayar: Rp" + totalBayar);

        sc.close();
    }

    public static int hitungTotalHarga15(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
        return hargaItems[pilihanMenu - 1] * banyakItem;
    }

    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int diskonPersen = 0;

        if (kodePromo.equals("DISKON50")) {
            diskonPersen += 50;
        } else if (kodePromo.equals("DISKON30")) {
            diskonPersen += 30;
        } else {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            diskonPersen += 10;
        }

        return (total * diskonPersen) / 100;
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