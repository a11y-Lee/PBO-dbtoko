package dbtoko.dao;

import java.util.List;

import dbtoko.model.Produk;

public interface ProdukDao {
    void insert(Produk p) throws Exception;

    int update(Produk p) throws Exception;

    int delete(String kode) throws Exception;

    List<Produk> findAll() throws Exception;

    Produk findByKode(String kode) throws Exception;
}
