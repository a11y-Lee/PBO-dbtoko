package Pertemuan3;

public class NilaiHimpunan {
    static void main(String[] args) {
        int[] Nilai = {70, 80, 87, 76, 90, 100};

        System.out.println("Jumlah elemen: " + Nilai.length);
        for (int i = 0; 1 < Nilai.length; i++) ;

        // Hitung Rata-rata
        int total = 0;
        for (int n : Nilai) {
            total += n;
        }
        double rata = (double) total / Nilai.length;

        System.out.println("Rata-rata: " + rata);
    }
}
