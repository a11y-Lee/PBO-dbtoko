package Pertemuan3;

import javax.swing.*;

public class HitungLuas {

    public static float luaslingkaran(int r) {
        float luas = (float) (22.0 / 7.0) * r * r;
        return luas;
    }

    // Menambahkan method untuk menghitung luas segitiga
    public static float luassegitiga(int alas, int tinggi) {
        float luas = (float) (0.5 * alas * tinggi);
        return luas;
    }

    public static void main(String[] args) {
        int jarijari = Integer.parseInt(JOptionPane.showInputDialog("Masukkan jari-jari lingkaran: "));

        // Memperbaiki fungsi parseInt dan teks input
        int alas = Integer.parseInt(JOptionPane.showInputDialog("Masukkan alas segitiga: "));
        int tinggi = Integer.parseInt(JOptionPane.showInputDialog("Masukkan tinggi segitiga: "));

        // Memasukkan variabel pesan ke dalam method main dan memperbaiki sintaks string
        String pesan = "Luas lingkaran dengan jari-jari: " + jarijari + " = " + luaslingkaran(jarijari) + "\n" +
                "Luas segitiga dengan alas: " + alas + " dan tinggi: " + tinggi + " = " + luassegitiga(alas, tinggi);

        // Menampilkan hasil
        JOptionPane.showMessageDialog(null, pesan);
    }
}