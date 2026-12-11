package pertemuan14;

import java.util.Scanner;

public class KubusLimas26 {
    static int luasPersegi(int s) {
        return s * s;
    }

    static int volumeKubus(int s) {
        return s * s * s;
    }

    static int luasPermukaanKubus(int s) {
        return 6 * luasPersegi(s);
    }

    static double volumeLimasPersegi(int s, int t) {
        return (double) luasPersegi(s) * t / 3;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilih, s, t;

        do {
            System.out.println("\n=== MENU KUBUS DAN LIMAS ===");
            System.out.println("1. Luas Persegi");
            System.out.println("2. Volume Kubus");
            System.out.println("3. Luas Permukaan Kubus");
            System.out.println("4. Volume Limas Persegi");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilih = sc.nextInt();

            if (pilih >= 1 && pilih <= 4) {
                System.out.print("Masukkan panjang sisi: ");
                s = sc.nextInt();

                switch (pilih) {
                    case 1:
                        System.out.println("Luas Persegi: "
                                + luasPersegi(s));
                        break;

                    case 2:
                        System.out.println("Volume Kubus: "
                                + volumeKubus(s));
                        break;

                    case 3:
                        System.out.println("Luas Permukaan Kubus: "
                                + luasPermukaanKubus(s));
                        break;

                    case 4:
                        System.out.print("Masukkan tinggi limas: ");
                        t = sc.nextInt();

                        System.out.println("Volume Limas: "
                                + volumeLimasPersegi(s, t));
                        break;
                }
            } else if (pilih != 0) {
                System.out.println("Menu tidak tersedia!");
            }

        } while (pilih != 0);

        System.out.println("Program selesai.");
        sc.close();
    }    
}
