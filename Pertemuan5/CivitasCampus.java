package Pertemuan5;

public class CivitasCampus {
    public static void main(String[] args) {

        Dosen d1 = new Dosen();
        Security s1 = new Security();
        Mahasiswa m1 = new Mahasiswa();

        //punya induk
        d1.setNama("Manuel");
        d1.setGender("Wanita");
        s1.setNama("Kurniawan");
        s1.setGender("Pria");
        m1.setNama("Mikaela");
        m1.setGender("Wanita");

        //punya anak
        d1.setNidn("26001");
        d1.setGelar("S1");
        s1.setShift("26001");
        s1.setSektor("S1");
        m1.setSemester("26001");
        m1.setProdi("S1");


        System.out.println("CIVITAS KAMPUS STT NF");
        System.out.println(d1.toString());
        System.out.println(s1.toString());
        System.out.println(m1.toString());


    }
}
