package Pertemuan6;

public class KumpulanBentuk {
    public static void main(String[] args) {
        Bentuk2D b1 = new Lingkaran(8);
        Bentuk2D b2 = new Lingkaran(5);
        Bentuk2D ar_bentuk[] = {b1, b2};
        for (Bentuk2D b2d : ar_bentuk) {
            System.out.println(b2d + " -> Luasnya: " + b2d.luasBidang()); // Ditambahkan spasi/pemisah
        }
    }
}