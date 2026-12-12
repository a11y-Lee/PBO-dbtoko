package dbtoko.app;

import dbtoko.dao.*;
import dbtoko.model.Produk;

public class Main {
    public static void main(String[] args) throws Exception {
        ProdukDao dao = new ProdukDaoImpl();
        dao.insert(new Produk("kp1", "Kipas Angin", 1, "baru", 750000, 4));
        for (Produk p : dao.findAll()) {
            System.out.println(p.getKode() + " | "
                    + p.getNama() + " | " + p.getHarga());
        }
        Produk x = dao.findByKode("kp1");
        if (x != null) {
            System.out.println("Ketemu: " + x.getNama());
        }
    }
}
