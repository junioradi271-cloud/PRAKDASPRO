package pertemuan14;

import java.util.Scanner;

public class BankSampah26 {
    static double[] inputSetoran(int n, Scanner sc) {
        double[] setoran = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Berat setoran nasabah ke-" + (i + 1) + ": ");
            setoran[i] = sc.nextDouble();
        }

        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("\n=== DATA SETORAN ===");

        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1)
                    + ": " + setoran[i] + " kg");
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;

        for (double berat : setoran) {
            total += berat;
        }

        return total;
    }

    static double hitungSaldo(double berat, double harga) {
        return berat * harga;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int terbesar = 0;

        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[terbesar]) {
                terbesar = i;
            }
        }

        return terbesar;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah nasabah: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Jumlah nasabah harus lebih dari 0.");
            sc.close();
            return;
        }

        double[] setoran = inputSetoran(n, sc);

        tampilSetoran(setoran);

        System.out.println("\n=== SALDO NASABAH ===");

        for (int i = 0; i < n; i++) {
            double saldo = hitungSaldo(setoran[i], 3000);

            System.out.println("Nasabah ke-" + (i + 1)
                    + ": Rp" + saldo);
        }

        System.out.println("\nTotal seluruh setoran: "
                + totalSetoran(setoran) + " kg");

        int terbesar = nasabahTerbanyak(setoran);

        System.out.println("Setoran terbesar: Nasabah ke-"
                + (terbesar + 1));

        System.out.println("Berat setoran terbesar: "
                + setoran[terbesar] + " kg");

        sc.close();
    }
}
