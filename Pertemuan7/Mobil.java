package Pertemuan7;

public class Mobil implements Aset {
    private String merk;
    private int cc;

    public void setMerk(String merk) {
        this.merk = merk;
    }

    public void setCc(int cc) {
        this.cc = cc;
    }

    @Override
    public long nilaiAset() {
        return 30000000;
    }

    @Override
    public String toString() {
        return "\nMerk Mobil: " + merk + ", Mesin: " + cc + "cc" + ", Nilai: Rp" + nilaiAset() + .00;
    }
}
