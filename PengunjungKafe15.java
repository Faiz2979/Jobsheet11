package Jobsheet11;

public class PengunjungKafe15 {
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Daftar Pengunjung Kafe:");
        System.out.println("Nomor Meja: " + nomorMeja);
        for (int i = 0; i < namaPengunjung.length; i++) {
            System.out.println("- " + namaPengunjung[i]);
        }
    }

    static int hitungTotalBelanja(int... harga){
        int total = 0;
        for(int hargaItem : harga){
            System.out.println("Harga Item: " + hargaItem);
            total += hargaItem;
        }
        return total;
    }
    public static void main(String[] args) {
        daftarPengunjung(1, "Ali", "Budi", "Citra");
        daftarPengunjung(2, "Andi");
        daftarPengunjung(3, "Doni", "Eti", "Fahmi", "Galih");

        String[] tamu = { "Ali", "Budi", "Citra" };
        daftarPengunjung(4, tamu);

        int totalBelanja = hitungTotalBelanja(15000, 20000, 22000, 12000, 10000);
        System.out.println("Total Belanja: " + totalBelanja);
    }
}
