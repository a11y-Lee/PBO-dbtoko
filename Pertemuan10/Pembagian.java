package Pertemuan10;

public class Pembagian {
    public static void main(String[] args) {
        try {
            int angka = 20;
            int hasil = angka / 0;

            System.out.println("Hasil: " + hasil);
        } catch (Exception e) {
            System.out.println("Tidak bisa membagi dengan 0");
        }

        try {
            int[] detailNilai = new int[5];
            detailNilai[7] = 100;

            System.out.println("Isi array berhasil");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Memori array melewati batas");

            System.out.println("Pesan sistem: " + e.getMessage());
        } finally {
            System.out.println("Semua blok tercetak");
        }
    }

}
