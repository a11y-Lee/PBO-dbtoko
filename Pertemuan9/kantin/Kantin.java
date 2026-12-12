package Pertemuan9.kantin;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Kantin {
    public static void main(String[] args) {
        // 1. Membuat ArrayList untuk menyimpan daftar objek Menu
        List<Menu> daftarMenu = new ArrayList<>();

        // 2. Mengisi data 3 menu utama (sesuai modul slide 8)
        Menu m1 = new Menu();
        m1.setKode("M01");
        m1.setNama("Nasi Goreng");
        m1.setHarga(15000);

        Menu m2 = new Menu();
        m2.setKode("M02");
        m2.setNama("Mie Ayam");
        m2.setHarga(13000);

        Menu m3 = new Menu();
        m3.setKode("M03");
        m3.setNama("Es Teh");
        m3.setHarga(5000);

        daftarMenu.add(m1);
        daftarMenu.add(m2);
        daftarMenu.add(m3);

        // Tambahan 2 Menu Baru (Latihan di Rumah - Slide 18)
        Menu m4 = new Menu("M04", "Ayam Geprek", 18000);
        Menu m5 = new Menu("M05", "Kopi Hitam", 6000);
        Menu m6 = new Menu("M06", "Nasgor Goreng", 12000);
        daftarMenu.add(m4);
        daftarMenu.add(m5);
        daftarMenu.add(m6);

        // 3. Membacakan Daftar Menu (Slide 9)
        System.out.println("=== Daftar Menu ===");
        for (Menu m : daftarMenu) {
            System.out.println(m);
        }
        System.out.println("Jumlah menu: " + daftarMenu.size());
        System.out.println();

        // 4. Membuat HashMap untuk stok (Slide 12)
        Map<String, Integer> stok = new HashMap<>();
        stok.put("Nasi Goreng", 12);
        stok.put("Mie Ayam", 8);
        stok.put("Es Teh", 30);
        stok.put("Ayam Geprek", 5);  // Stok latihan
        stok.put("Kopi Hitam", 15); // Stok latihan
        stok.put("Nasgor Goreng", 9); // Stok latihan


        // 5. Mencari satu & membaca semua stok (Slide 13)
        System.out.println("=== Stok ===");
        System.out.println("Stok Mie Ayam : " + stok.get("Mie Ayam"));
        for (String nama : stok.keySet()) {
            System.out.println(nama + " tersisa " + stok.get(nama));
        }
        System.out.println();

        // 6. Memakai keduanya sekaligus: List + Map (Slide 15)
        System.out.println("=== Menu beserta stoknya ===");
        for (Menu m : daftarMenu) {
            System.out.println(m.getNama() + " - Rp" + m.getHarga()
                    + " - sisa " + stok.get(m.getNama()));
        }
        System.out.println();

        // ============================================================
        // LATIHAN DI RUMAH (Slide 18)
        // ============================================================

        // a. Cetak total harga seluruh menu
        int totalHarga = 0;
        for (Menu m : daftarMenu) {
            totalHarga += m.getHarga();
        }
        System.out.println("Total harga seluruh menu : Rp" + totalHarga);

        // b. Cetak menu yang stoknya di bawah 10
        System.out.println("\n=== Menu yang stoknya tipis (di bawah 10) ===");
        for (Menu m : daftarMenu) {
            Integer sisaStok = stok.get(m.getNama());
            if (sisaStok != null && sisaStok < 10) {
                System.out.println("- " + m.getNama() + " (Sisa: " + sisaStok + ")");
            }
        }
    }
}