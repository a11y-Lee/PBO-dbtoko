package Pertemuan9;

import java.util.List;
import java.util.ArrayList;

public class ListMataKuliah {
    public static void main(String[] args) {

        //membuat object arraylist
        List<MataKuliah> mk = new ArrayList<>();

        //Membuat 3 objek class matkul
        MataKuliah m1 = new MataKuliah();
        MataKuliah m2 = new MataKuliah();
        MataKuliah m3 = new MataKuliah();

        //Mengisi data mata kuliah 1
        m1.setKode("001");
        m1.setNama("Bahasa Indonesia");
        m1.setSks(2);

        m1.setKode("001");
        m1.setNama("Bahasa Indonesia");
        m1.setSks(3);

        m1.setKode("001");
        m1.setNama("Bahasa Indonesia");
        m1.setSks(3);








        //cetak seluruh matkul
        for (int i = 0; i < mk.size(); i++) {
            System.out.println(mk.get(i));
        }

        //cetak seluruh matkul
        System.out.println("Jumlah Matkul: " + mk.size());
    }
}
