package Pertemuan6;

public class Lingkaran extends Bentuk2D {
    public static final double PHI = 3.14;
    double jari2;

    public Lingkaran(double jari2) {
        this.jari2 = jari2;
    }

    @Override
    public double luasBidang() {
        return PHI * this.jari2 * this.jari2; // Diperbaiki dengan operator *
    }

    @Override
    public double kelilingBidang() {
        return 2.0 * PHI * this.jari2; // Diperbaiki dengan operator *
    }

    @Override
    public String toString() {
        return namaBentuk() + " Jari-jari: " + this.jari2; // Ditambahkan spasi agar rapi
    }
}