package Pertemuan4;

//CLASS / BLUE PRINT
public class Mahasiswi {
    //Member 1
    //Variabel / Atribut / Data Mahasiswi
    //Public: Bisa diakses dari class lain
    //Protectived: Bisa diakses dari package yang sama / class turunannya
    //
    //Private: hanya bisa diakses di dalam  class mahasiswi / class itu sendiri

    public String nama;
    public int umur;
    public int nim;
    public String alamat;
    private double nilai;

    //Member 2 - Constructor
    public Mahasiswi(String nama, int umur, int nim, String alamat, double nilai) {
        this.nama = nama;
        this.umur = umur;
        this.nim = nim;
        this.alamat = alamat;
        this.nilai = nilai;
    }

    //Method (function dala class) untuk mencetak data mahasiswi
    public void tampilData() {
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur + " Tahun");
        System.out.println("Nim: " + nim);
        System.out.println("Alamat: " + alamat);
        System.out.println("Nilai: " + nilai);
        System.out.println(); //Jarak Enter
    }

    public double getNilai() {
        return nilai;
    }
}
