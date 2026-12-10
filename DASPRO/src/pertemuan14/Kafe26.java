package pertemuan14;

import java.util.Scanner;

public class Kafe26 {
     public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "! ");

        if (isMember) {
            System.out.println("Anda adalah memeber, dapatkan diskon 10% untuk setiap pembelian!");
        }
        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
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

        System.out.print("Masukkan nama pelanggan: ");
        String nama = rear.nextLine();

        System.out.print("Apakah Member? (y/n) ");
        char Status = rear.next().charAt(0);

        boolean member = (Status == 'y' || Status == 'Y');

        System.out.print("Masukkan Jam Kunjung: ");
        int jam = rear.nextInt();

        Menu(nama, member, jam);
    }
}
