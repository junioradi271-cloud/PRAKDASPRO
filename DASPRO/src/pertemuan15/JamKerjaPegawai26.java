package pertemuan15;

import java.util.Scanner;

public class JamKerjaPegawai26 {

    static int cariJamTerbanyak(int[] jam) {
        int maks = jam[0];
        for (int i = 1; i < jam.length; i++) {
            if (jam[i] > maks) {
                maks = jam[i];
            }
        }
        return maks;
    }

    static String tentukanStatusLembur(int total) {
        if (total > 40) {
            return "LEMBUR";
        }
        return "TIDAK LEMBUR";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.print("Jumlah pegawai: ");
        n = sc.nextInt();
        sc.nextLine();

        String[] nama = new String[n];
        int[][] jam = new int[n][5];
        int[] totalHari = new int[5];

        for (int i = 0; i < n; i++) {
            System.out.print("Nama pegawai ke-" + (i + 1) + ": ");
            nama[i] = sc.nextLine();
            for (int j = 0; j < 5; j++) {
                System.out.print("Jam kerja hari " + (j + 1) + ": ");
                jam[i][j] = sc.nextInt();
                while (jam[i][j] < 0 || jam[i][j] > 12) {
                    System.out.println("Jam tidak valid, ulangi!");
                    System.out.print("Jam kerja hari " + (j + 1) + ": ");
                    jam[i][j] = sc.nextInt();
                }
            }
            sc.nextLine();
        }

        System.out.println("\n=== Rekap Per Pegawai ===");
        for (int i = 0; i < n; i++) {
            int totalPegawai = 0;
            for (int j = 0; j < 5; j++) {
                totalPegawai = totalPegawai + jam[i][j];
                totalHari[j] = totalHari[j] + jam[i][j];
            }
            int terbanyak = cariJamTerbanyak(jam[i]);
            String status = tentukanStatusLembur(totalPegawai);
            System.out.println(nama[i] + " | Jam terbanyak: " + terbanyak
                    + " | Total: " + totalPegawai + " | " + status);
        }

        System.out.println("\n=== Total Jam Per Hari ===");
        int hariTertinggi = 0;
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari " + (j + 1) + ": " + totalHari[j]);
            if (totalHari[j] > totalHari[hariTertinggi]) {
                hariTertinggi = j;
            }
        }
        System.out.println("Hari dengan total tertinggi: hari " + (hariTertinggi + 1));
    }

}
