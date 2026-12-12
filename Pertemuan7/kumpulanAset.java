package Pertemuan7;

public class kumpulanAset {
    static void main(String[] args) {
        Rumah r1 = new Rumah();
        r1.setLantai(3);
        r1.setLuas(500);

        Mobil m1 = new Mobil();
        m1.setMerk("Ferari");
        m1.setCc(6500);
        Aset[] daftarAset = {r1, m1};

        long totalKekayaan = 0;

        System.out.println("==Daftar Aset Milik pak Ahmad==");
        for (Aset a : daftarAset) {
            System.out.println(a.toString());
            totalKekayaan += a.nilaiAset();
        }

        System.out.println("========================================");
        System.out.println("TOTAL KEKAYAAN ASET : Rp" + totalKekayaan);
    }
}
