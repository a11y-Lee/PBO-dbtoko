package dbtoko.util;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestSelect {
    public static void main(String[] args) {
        String sql = "SELECT kode, nama, harga FROM produk";

        try (Connection con = KoneksiDB.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                String kode = rs.getString("kode");
                String nama = rs.getString("nama");
                double harga = rs.getDouble("harga");
                System.out.println(kode + " | " + nama + " | " + harga);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}