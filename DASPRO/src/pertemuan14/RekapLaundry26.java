package pertemuan14;

import java.util.Scanner;

public class RekapLaundry26 {
    static String[] namaLayanan = {
        "Cuci Kering",
        "Cuci Setrika",
        "Setrika Saja",
        "Express"
    };

    static int[] harga = {6000, 8000, 5000, 12000};

    static String[] hari = {
        "Senin", "Selasa", "Rabu",
        "Kamis", "Jumat", "Sabtu"
    };

    static int[][] inputData(Scanner sc) {
        int[][] data = new int[4][6];

        System.out.println("=== INPUT DATA LAUNDRY ===");

        for (int i = 0; i < data.length; i++) {
            System.out.println("\nLayanan: " + namaLayanan[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.print(hari[j] + ": ");
                data[i][j] = sc.nextInt();
            }
        }

        return data;
    }

    static void tampilData(int[][] data) {
        System.out.println("\n=== REKAP BERAT CUCIAN ===");

        System.out.printf("%-18s", "Layanan");

        for (String h : hari) {
            System.out.printf("%10s", h);
        }

        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-18s", namaLayanan[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%10d", data[i][j]);
            }

            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;

        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }

        return total;
    }

    static void layananTerbanyak(int[][] data) {
        int terbesar = 0;

        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i)
                    > totalPerLayanan(data, terbesar)) {
                terbesar = i;
            }
        }

        System.out.println("\n=== LAYANAN TERBANYAK ===");
        System.out.println("Nama layanan: " + namaLayanan[terbesar]);
        System.out.println("Total berat: "
                + totalPerLayanan(data, terbesar) + " kg");
    }

    static int hariTersibuk(int[][] data) {
        int hariTerbesar = 0;

        for (int j = 1; j < data[0].length; j++) {
            int totalHari = 0;
            int totalTerbesar = 0;

            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
                totalTerbesar += data[i][hariTerbesar];
            }

            if (totalHari > totalTerbesar) {
                hariTerbesar = j;
            }
        }

        return hariTerbesar;
    }

    static void tampilPendapatan(int[][] data) {
        double totalPendapatan = 0;

        System.out.println("\n=== PENDAPATAN LAUNDRY ===");

        for (int i = 0; i < data.length; i++) {
            int totalBerat = totalPerLayanan(data, i);

            double pendapatan = totalBerat * harga[i];

            totalPendapatan += pendapatan;

            System.out.println(namaLayanan[i]
                    + ": Rp" + pendapatan);
        }

        System.out.println("--------------------------");
        System.out.println("Total pendapatan: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] data = inputData(sc);

        tampilData(data);

        System.out.println("\n=== TOTAL PER LAYANAN ===");

        for (int i = 0; i < data.length; i++) {
            System.out.println(namaLayanan[i] + ": "
                    + totalPerLayanan(data, i) + " kg");
        }

        layananTerbanyak(data);

        int sibuk = hariTersibuk(data);

        System.out.println("\nHari tersibuk: " + hari[sibuk]);

        tampilPendapatan(data);

        sc.close();
    }
}
