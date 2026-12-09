package Jobsheet11;

import java.util.Scanner;

public class HitungBalok15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int p, l, t, L, vol;

        System.out.print("Masukkan panjang: ");
        p = sc.nextInt();
        System.out.print("Masukkan lebar: ");
        l = sc.nextInt();
        System.out.print("Masukkan tinggi: ");
        t = sc.nextInt();

        L = hitungLuas(p, l);
        System.out.println("Luas adalah: " + L);

        vol = hitungVolume(t, p, l);
        System.out.println("Volume adalah: " + vol);

        int luasPermukaan = hitungLuasPermukaanBalok(p, l, t);
        System.out.println("Luas permukaan balok adalah: " + luasPermukaan);

        sc.close();
    }

    static int hitungLuas(int panjang, int lebar) {
        return panjang * lebar;
    }

    static int hitungVolume(int tinggi, int panjang, int lebar) {
        return hitungLuas(panjang, lebar) * tinggi;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }
}
