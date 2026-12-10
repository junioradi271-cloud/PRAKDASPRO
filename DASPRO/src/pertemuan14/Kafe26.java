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
        int totalBayar = 0;
        do {
        System.out.println("\nMasukkan nomor menu yang ingin anda pesan: ");
        int pilihanMenu = rear.nextInt();

        if (pilihanMenu == 0) {
            break;
        }
        if (pilihanMenu < 1 || pilihanMenu > 6) {
            System.out.println("Menu tidak tersedia");
            continue;
        }
        System.out.println("Masukkan jumlah item yang ingin dipesan: ");
        int banyakItem = rear.nextInt();

        int subtotal = hitungTotalHarga26(pilihanMenu, banyakItem);
        totalBayar += subtotal;

        System.out.println("Subtotal: Rp " + subtotal);
    } while (true);
    System.out.println("Total Harga seluruh pesanan: Rp " + totalBayar);

    System.out.println("Apakah pelanggan member? (y/n): ");
    char status = rear.next().charAt(0);

    rear.nextLine();
    System.out.println("Masukkan kode promo: ");
    String kodePromo = rear.nextLine();

    boolean isMember = (status == 'y' || status == 'Y');

    int diskon = hitungDiskon(totalBayar, kodePromo, isMember);

    int totalAkhir = totalBayar - diskon;

    System.out.println("Total Harga: Rp " + totalBayar);
    System.out.println("Besar diskon: Rp " + diskon);
    System.out.println("Total Bayar: Rp " + totalAkhir);
    }
    public static int hitungTotalHarga26(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }
    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int persenDiskon = 0;

        if (kodePromo.equalsIgnoreCase("DISKON50")) {
            persenDiskon = 50;
        }else if (kodePromo.equalsIgnoreCase("DISKON30")) {
            persenDiskon = 30;
        }else {
            System.out.println("Kode Promo Invalid");
        }

        if (isMember) {
            persenDiskon += 10;
        }

        int nominalDiskon = total * persenDiskon / 100;

        return nominalDiskon;
    }
}
