package Pertemuan4;

public class ObjMahasiswi {
    //OBJECT
    public static void main(String[] args) {
        //Mahasiswi 1
        Mahasiswi mhs1 = new Mahasiswi("Cathrine", 19, 001, "Citayeum", 99.9);
        mhs1.tampilData();

        //Mahasiswi 2
        Mahasiswi mhs2 = new Mahasiswi("Jemima", 17, 002, "Jakpus", 99.8);
        mhs2.tampilData();

        //Mahasiswi 2
        Mahasiswi mhs3 = new Mahasiswi("Clarissa", 16, 003, "Jaksel", 99.7);
        mhs3.tampilData();

        //Test class public dan private
        System.out.println(mhs1.nama); //public
        System.out.println(mhs1.umur); //public
        System.out.println(mhs1.nim); //public
        System.out.println(mhs1.alamat); //public
        System.out.println(mhs1.getNilai()); //private
        System.out.println(); //Jarak enter
    }
}
