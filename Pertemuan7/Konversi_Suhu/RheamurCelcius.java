package Pertemuan7.Konversi_Suhu;

public class RheamurCelcius implements KonversiSatuan {
    String asal, tujuan;

    public RheamurCelcius() {
        this.asal = "Rheamur";
        this.tujuan = "Celcius";
    }

    @Override
    public float konversi(float input) {
        return (5f / 4f) * input;
    }

    @Override
    public String satuanInput() {
        return this.asal;
    }

    @Override
    public String satuanOutput() {
        return this.tujuan;
    }
}