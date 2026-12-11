package pertemuan14;

import java.util.Scanner;

public class HitungBalok26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.println("Masukkan panjang: ");
        p = sc.nextInt();
        System.out.println("Masukkan Lebar: ");
        l = sc.nextInt();
        System.out.println("Masukkan Tinggi: ");
        t = sc.nextInt();

        L = hitungLuas(p, l);
        System.out.println("Luas persegi panjang adalah " + L);
        vol = hitungVolume(t, p, l);
        System.out.println("Volume Balok adalah: " + vol);

        // Balok 1
        int LP1 = hitungLuasPermukaanBalok(4, 3, 5);
        int V1 = hitungVolume(5, 4, 3);

        // Balok 2
        int LP2 = hitungLuasPermukaanBalok(6, 2, 4);
        int V2 = hitungVolume(4, 6, 2);

        // Balok 3
        int LP3 = hitungLuasPermukaanBalok(5, 5, 2);
        int V3 = hitungVolume(2, 5, 5);

        System.out.println("Balok 1:");
        System.out.println("Luas Permukaan: " + LP1);
        System.out.println("Volume: " + V1);

        System.out.println("\nBalok 2:");
        System.out.println("Luas Permukaan: " + LP2);
        System.out.println("Volume: " + V2);

        System.out.println("\nBalok 3:");
        System.out.println("Luas Permukaan: " + LP3);
        System.out.println("Volume: " + V3);

        sc.close();
    }
    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }
    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }
    static int hitungLuasPermukaanBalok(int p, int l, int t) {
    int luasPermukaan = 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    return luasPermukaan;
    }
}
