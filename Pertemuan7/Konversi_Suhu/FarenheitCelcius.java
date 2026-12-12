package Pertemuan7.Konversi_Suhu;


public class FarenheitCelcius implements KonversiSatuan {
    String asal, tujuan;

    public FarenheitCelcius() {
        this.asal = "Fahrenheit";
        this.tujuan = "Celcius";
    }

    @Override
    public float konversi(float input) {
        return (input - 32) * 5f / 9f;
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