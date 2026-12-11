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

        L = p* l;
        System.out.println("Luas persegi panjang adalah " + L);
        vol = p* l* t;
        System.out.println("Volume Balok adalah: " + vol);

        sc.close();
    }

}
