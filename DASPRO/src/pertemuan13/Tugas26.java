package pertemuan13;

import java.util.Scanner;

public class Tugas26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] survei = new int[10][6];

        int total;
        int jumlah = 0;
        double rataRata;

        // Input data survei
        System.out.println("=== INPUT DATA SURVEI ===");

        for (int i = 0; i < survei.length; i++) {
            System.out.println("\nResponden ke-" + (i + 1));

            for (int j = 0; j < survei[i].length; j++) {

                do {
                    System.out.print("Pertanyaan ke-" + (j + 1) + ": ");
                    survei[i][j] = sc.nextInt();

                    if (survei[i][j] < 1 || survei[i][j] > 5) {
                        System.out.println("Jawaban harus 1 sampai 5!");
                    }

                } while (survei[i][j] < 1 || survei[i][j] > 5);
            }
        }

        // Rata-rata setiap responden
        System.out.println("\n=== RATA-RATA SETIAP RESPONDEN ===");

        for (int i = 0; i < survei.length; i++) {
            total = 0;

            for (int j = 0; j < survei[i].length; j++) {
                total += survei[i][j];
            }

            rataRata = (double) total / survei[i].length;

            System.out.println("Responden ke-" + (i + 1) +
                    ": " + rataRata);
        }

        // Rata-rata setiap pertanyaan
        System.out.println("\n=== RATA-RATA SETIAP PERTANYAAN ===");

        for (int j = 0; j < survei[0].length; j++) {
            total = 0;

            for (int i = 0; i < survei.length; i++) {
                total += survei[i][j];
            }

            rataRata = (double) total / survei.length;

            System.out.println("Pertanyaan ke-" + (j + 1) +
                    ": " + rataRata);
        }

        // Rata-rata keseluruhan
        jumlah = 0;

        for (int i = 0; i < survei.length; i++) {
            for (int j = 0; j < survei[i].length; j++) {
                jumlah += survei[i][j];
            }
        }

        rataRata = (double) jumlah /
                (survei.length * survei[0].length);

        System.out.println("\n=== RATA-RATA KESELURUHAN ===");
        System.out.println("Rata-rata survei: " + rataRata);
    }
}
