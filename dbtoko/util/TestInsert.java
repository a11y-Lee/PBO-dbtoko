package dbtoko.util;

import java.sql.Connection;
import java.sql.Statement;

public class TestInsert {
    public static void main(String[] args) {
        String sql = "INSERT INTO produk (kode, nama, idjenis, kondisi, harga, stok) " +
                "VALUES ('lp1', 'Laptop', 1, 'baru', 8000000, 2)";

        try (Connection con = KoneksiDB.getConnection();
             Statement st = con.createStatement()) {

            st.executeUpdate(sql);
            System.out.println("Data tersimpan");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}