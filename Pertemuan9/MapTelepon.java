package Pertemuan9;

import java.util.Map;
import java.util.HashMap;

public class MapTelepon {

    public static void main(String[] args) {
        //membuat obek map untuksimpan nama & no.telepon
        Map<String, String> telp = new HashMap<>();

        //put() = tambah key(nama) dan Value(no.telepon)
        telp.put("Budi", "081234567890");
        telp.put("Dewi", "081234567890");
        telp.put("Ani", "081234567890");

        //get() = ambil no.telepon berdasarkan nama (key)
        System.out.println("no.tlp Budi: " + telp.get("Budi"));

        //tampilkan judul daftar no.telepon
        System.out.println("Daftar Telepon Siswa NF: ");

        //keySet() = ambil semua key/nama yang tersimpan di map
        for (String nama : telp.keySet()) {
            String no = telp.get(nama);
            System.out.println("Siswa " + nama + "no.telepon: " + no);
        }
    }
}
