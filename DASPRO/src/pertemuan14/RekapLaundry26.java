package pertemuan14;

import java.util.Scanner;

public class RekapLaundry26 {
static int[][] inputData(
            Scanner sc, String[] nama, int jumlahHari) {

        int[][] data = new int[nama.length][jumlahHari];

        for (int i = 0; i < nama.length; i++) {
            System.out.println("\nLayanan: " + nama[i]);

            for (int j = 0; j < jumlahHari; j++) {
                System.out.print("Hari ke-" + (j + 1) + ": ");
                data[i][j] = sc.nextInt();
            }
        }

        return data;
    }

    static void tampilData(
            int[][] data, String[] nama) {

        System.out.println("\n=== REKAP DATA LAUNDRY ===");

        System.out.printf("%-18s", "Layanan");

        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%12s", "Hari ke-" + (j + 1));
        }

        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-18s", nama[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%12d", data[i][j]);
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

    static int hariTersibuk(int[][] data) {
        int terbesar = 0;

        for (int j = 1; j < data[0].length; j++) {
            int totalHari = 0;
            int totalTerbesar = 0;

            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
                totalTerbesar += data[i][terbesar];
            }

            if (totalHari > totalTerbesar) {
                terbesar = j;
            }
        }

        return terbesar;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = sc.nextInt();

        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = sc.nextInt();

        if (jumlahLayanan <= 0 || jumlahHari <= 0) {
            System.out.println("Jumlah harus lebih dari 0.");
            sc.close();
            return;
        }

        String[] nama = new String[jumlahLayanan];
        int[] harga = new int[jumlahLayanan];

        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.println("\nLayanan ke-" + (i + 1));

            System.out.print("Nama layanan: ");
            nama[i] = sc.next();

            System.out.print("Harga per kg: ");
            harga[i] = sc.nextInt();
        }

        int[][] data = inputData(sc, nama, jumlahHari);

        tampilData(data, nama);

        System.out.println("\n=== TOTAL BERAT PER LAYANAN ===");

        int layananTerbesar = 0;

        for (int i = 0; i < jumlahLayanan; i++) {
            int total = totalPerLayanan(data, i);

            System.out.println(nama[i] + ": " + total + " kg");

            if (total > totalPerLayanan(data, layananTerbesar)) {
                layananTerbesar = i;
            }
        }

        System.out.println("\nLayanan dengan berat tertinggi: "
                + nama[layananTerbesar]);

        System.out.println("Total berat: "
                + totalPerLayanan(data, layananTerbesar) + " kg");

        int sibuk = hariTersibuk(data);

        System.out.println("\nHari tersibuk: Hari ke-" + (sibuk + 1));

        System.out.println("\n=== PENDAPATAN LAUNDRY ===");

        double totalPendapatan = 0;

        for (int i = 0; i < jumlahLayanan; i++) {
            double pendapatan =
                    totalPerLayanan(data, i) * harga[i];

            totalPendapatan += pendapatan;

            System.out.println(nama[i] + ": Rp" + pendapatan);
        }

        System.out.println("--------------------------");
        System.out.println("Total pendapatan: Rp" + totalPendapatan);

        sc.close();
    }
}
