package pertemuan14;

public class PengunjungKafe26 {
    static void daftarPengunjung(int nomorMeja, String... NamaPengunjung) {
        System.out.println("Nomor Meja: " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung: ");
       
        for (String nama : NamaPengunjung) {
            System.out.println("- " + nama);
        }       
    
    }
    public static void main(String[] args) {
        daftarPengunjung(5, "Ali", "Budi", "Citra");

        System.out.println("Total 1 Barang: " + hitungTotalBelanja(10000));
        System.out.println("Total 3 Barang: " + hitungTotalBelanja(10000, 15000, 20000));
        System.out.println("Total 5 Barang: " + hitungTotalBelanja(10000, 15000, 20000, 5000, 8000));
    }
    static int hitungTotalBelanja(int... harga) {
        int total = 0;

        for (int h : harga) {
            total+=h;
        }
        return total;
    }
}
