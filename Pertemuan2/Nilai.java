package Pertemuan2;

public class Nilai {
    public static void main(String[] args) {
        String nama = "Ali";
        float nilai = 90.70f; //ubah nilai

        //Operator ternary
        //Jika nilai >= 60 maka LULUS
        //Jika nilai <= 60 maka GAGAL
        String keterangan = (nilai >= 60) ? "LULUS" : "GAGAL";

        //if multi kondisi -> AND disebut &&
        //jika nilai >= 85 dan <= 100 Maka grade A
        //jika nilai >= 75 dan <= 85 Maka grade A
        //jika nilai >= 60 dan <= 75 Maka grade A
        //jika nilai >= 30 dan <=60 Maka grade A
        //Selain itu grade E
        char grade;
        if (nilai >= 85 && nilai <= 100) {
            grade = 'A';
        } else if (nilai >= 75 && nilai <= 85) {
            grade = 'B';
        } else if (nilai >= 60 && nilai <= 75) {
            grade = 'C';
        } else if (nilai >= 30 && nilai <= 60) {
            grade = 'D';
        } else {
            grade = 'E';
        }
        //Switch case
        String predikat;
        switch (grade) {
            case 'A':
                predikat = "Memuaskan";
                break;
            case 'B':
                predikat = "Baik";
                break;
            case 'C':
                predikat = "Cukup";
                break;
            case 'D':
                predikat = "Lumayan";
                break;
            case 'E':
                predikat = "Jelek";
                break;
            default:
                predikat = "";
        }
        //Menampilkan Nilai, Keterangan, Grade, dan Predikat
        System.out.print("Nama: " + nama);
        System.out.print("\nNilai: " + nilai);
        System.out.print("\nKeterangan: " + keterangan);
        System.out.print("\nGrade: " + grade);
        System.out.print("\nPredikat: " + predikat);
    }
}
