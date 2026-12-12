package Pertemuan5;

public class Person {

    private String nama;
    private String gender;

    //fungsi
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    @Override
    public String toString() {
        return "\nNama: " + nama + "\nGender: " + gender;
    }

}
