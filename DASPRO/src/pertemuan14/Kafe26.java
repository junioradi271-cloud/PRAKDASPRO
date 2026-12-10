package pertemuan14;

import java.util.Scanner;

public class Kafe26 {
     public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "! ");

        if (isMember) {
            System.out.println("Anda adalah memeber, dapatkan diskon 10% untuk setiap pembelian!");


        }
        System.out.println(" ===== MENU RESTO KAFE ===== ");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappucino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Silahakan pilih menu yang anda inginkan.");
    }
    public static void main(String[] args) {
        Scanner rear = new Scanner(System.in);
        Menu("Andi", true);

        System.out.println("\nMasukkan nomor menu yang ingin anda pesan: ");
        int pilihanMenu = rear.nextInt();
        System.out.println("Masukkan jumlah item yang ingin dipesan: ");
        int banyakItem = rear.nextInt();

        int totalBayar = hitungTotalHarga26(pilihanMenu, banyakItem);

        System.out.println("total harga untuk pesanan Anda: Rp" + totalBayar);

    }
    public static int hitungTotalHarga26(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }
}
