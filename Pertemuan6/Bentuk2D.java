package Pertemuan6;

public abstract class Bentuk2D { // Tambahkan 'abstract'
    public String namaBentuk() {
        return getClass().getSimpleName();
    }

    public abstract double luasBidang();

    public abstract double kelilingBidang();
}