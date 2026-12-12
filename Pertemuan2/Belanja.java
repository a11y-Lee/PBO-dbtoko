package Pertemuan2;

public class Belanja {
    public static void main(String[] args) {

        // ============ Deklarasi dan Inisialisasi Variabel ============ \\
        String pelanggan = "Ali";
        double TotalBelanja = 150000;
        String keterangan;

        // Struktur kendali if-else
        //Jika total belanja lebih dari 100.000
        //Maka Pelanggan Mendapatkan Hadiah
        //Selain itu tidak dapat

        if (TotalBelanja > 100000) {
            keterangan = "Selamat Anda Mendapat Hadiah";
        } else {
            keterangan = "Terimakasih sudah Berbelanja";
        }
        //Menampilkan Nama Pelanggan, Total Belanja dan Keterangan
        System.out.print("Nama Pelanggan: " + pelanggan);
        System.out.print("\nTotal Belanja: Rp." + TotalBelanja + " Rupiah");
        System.out.print("\nKeterangan: " + keterangan);
    }
}
