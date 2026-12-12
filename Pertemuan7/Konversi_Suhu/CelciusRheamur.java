package Pertemuan7.Konversi_Suhu;

public class CelciusRheamur implements KonversiSatuan {
    String asal, tujuan;

    public CelciusRheamur() {
        this.asal = "Celcius";
        this.tujuan = "Rheamur";
    }

    @Override
    public float konversi(float input) {
        return (4f / 5f) * input;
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
