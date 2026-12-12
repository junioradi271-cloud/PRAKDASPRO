package pertemuan15;

import java.util.Scanner;

public class RecapNilaiMahasiswa26 {

    static double bacaNilai(Scanner sc, String label) {
        double nilai;
        System.out.print(label + " (0-100): ");
        nilai = sc.nextDouble();
        while (nilai < 0 || nilai > 100) {
            System.out.println("Nilai tidak valid, ulangi!");
            System.out.print(label + " (0-100): ");
            nilai = sc.nextDouble();
        }
        return nilai;
    }

    static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
    }

    static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        }
        return "TIDAK LULUS";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jumlahMhs = 0, jumlahLulus = 0, jumlahTidakLulus = 0;
        String lagi;

        do {
            System.out.print("Nama mahasiswa: ");
            String nama = sc.nextLine();

            double kuis = bacaNilai(sc, "Nilai Kuis");
            double uts = bacaNilai(sc, "Nilai UTS");
            double uas = bacaNilai(sc, "Nilai UAS");

            double totalTugas = 0;
            for (int i = 1; i <= 5; i++) {
                totalTugas = totalTugas + bacaNilai(sc, "Nilai Tugas " + i);
            }
            double rataTugas = totalTugas / 5;
            sc.nextLine();

            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            System.out.println(nama + " | NA: " + na + " | " + status);

            jumlahMhs++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.print("Tambah mahasiswa? (y/t): ");
            lagi = sc.nextLine();
        } while (lagi.trim().equalsIgnoreCase("y"));

        System.out.println("\nJumlah mahasiswa  : " + jumlahMhs);
        System.out.println("Jumlah lulus      : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);
    }
   
}
