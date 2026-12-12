package Pertemuan9.kantin;

public class Menu {
    private String kode;
    private String nama;
    private int harga;

    // Constructor kosong
    public Menu() {
    }

    // Constructor dengan parameter (opsional, untuk kemudahan pembuatan objek)
    public Menu(String kode, String nama, int harga) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
    }

    // Getter dan Setter
    public String getKode() {
        return kode;
    }

    public void setKode(String kode) {
        this.kode = kode;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public int getHarga() {
        return harga;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    // Overriding toString agar tidak mencetak alamat memori
    @Override
    public String toString() {
        return "Menu{" +
                "kode='" + kode + '\'' +
                ", nama='" + nama + '\'' +
                ", harga=" + harga +
                '}';
    }
}