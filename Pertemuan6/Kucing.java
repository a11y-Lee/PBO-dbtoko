package Pertemuan6;

public class Kucing extends Hewan {
    @Override
    public void bersuara() {
        System.out.println("Meooong");
    }

    @Override
    public void makan() {
        System.out.println("Kucing sedang makan ikan");
    }

    @Override
    public String toString() {
        return "Suara Kucing";
    }
}
