package pertemuan15;
import java.util.Scanner;

public class KecepatanInternet26 {

    static double hitungRataRata(int[] hasil, int gagal) {
        int berhasil = hasil.length - gagal;
        if (berhasil == 0) {
            return 0;
        }
        int jumlah = 0;
        for (int i = 0; i < hasil.length; i++) {
            jumlah = jumlah + hasil[i];
        }
        return (double) jumlah / berhasil;
    }

    static String tentukanStatus(double rata) {
        if (rata >= 20) {
            return "LAYAK";
        }
        return "TIDAK LAYAK";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] hasil = new int[5];
        int gagal = 0;
        double rata;
        String status;

        for (int i = 0; i < 5; i++) {
            System.out.print("Hasil uji ke-" + (i + 1) + " (Mbps): ");
            hasil[i] = sc.nextInt();
            if (hasil[i] == 0) {
                gagal++;
            }
        }

        rata = hitungRataRata(hasil, gagal);
        status = tentukanStatus(rata);

        System.out.println("Jumlah uji gagal : " + gagal);
        System.out.println("Rata-rata        : " + rata);
        System.out.println("Status           : " + status);
    }

}
