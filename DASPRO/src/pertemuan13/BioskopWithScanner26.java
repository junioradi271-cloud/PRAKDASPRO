package pertemuan13;

import java.util.Scanner;

public class BioskopWithScanner26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int baris, kolom, menu;
        String Nama, Pilihan;
        String[][] penonton = new String[4][2];

        while (true) {
           System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu: ");
            menu = sc.nextInt();
            sc.nextLine();

            if (menu == 1) {
                do {
                    System.out.print("Masukkan nama: ");
                    Nama = sc.nextLine();

                    do {
                        System.out.print("Masukkan baris: ");
                        baris = sc.nextInt();

                        System.out.print("Masukkan kolom: ");
                        kolom = sc.nextInt();

                        if (baris < 1 || baris > 4 ||
                            kolom < 1 || kolom > 2) {
                            System.out.println("Nomor baris atau kolom tidak tersedia!");
                            System.out.println("Silakan masukkan kembali.");
                        }
                        else if (penonton[baris-1][kolom-1] != null) {
                            System.out.println("Kursi sudah terisi penonton lain!");
                            System.out.println("Silakan pilih kursi lainnya.");
                        }

                    } while (baris < 1 || baris > 4 ||
                             kolom < 1 || kolom > 2 ||
                             penonton[baris-1][kolom-1] != null);

                    sc.nextLine();

                    penonton[baris-1][kolom-1] = Nama;

                    System.out.println("Data penonton berhasil disimpan!");

                    System.out.print("Input penonton lainnya? (Y/N): ");
                    Pilihan = sc.nextLine();

                } while (Pilihan.equalsIgnoreCase("Y"));

            } else if (menu == 2) {
                System.out.println("\nDaftar Penonton:");

                for (int i = 0; i < penonton.length; i++) {
                    for (int j = 0; j < penonton[i].length; j++) {

                        if (penonton[i][j] == null) {
                            System.out.print("***\t");
                        } else {
                            System.out.print(penonton[i][j] + "\t");
                        }

                    }
                    System.out.println();
                }

            } else if (menu == 3) {
                System.out.println("Terima kasih!");
                break;

            } else {
                System.out.println("Menu tidak tersedia!");
            }
        }
    }
    
}
