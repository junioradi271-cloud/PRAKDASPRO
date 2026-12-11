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
    }
}
