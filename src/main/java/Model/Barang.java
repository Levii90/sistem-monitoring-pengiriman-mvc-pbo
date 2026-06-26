package Model;

public class Barang {
    private String namaBarang;
    private double beratKg;

    public Barang() {}

    public Barang(String namaBarang, double beratKg) {
        this.namaBarang = namaBarang;
        this.beratKg = beratKg;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public void setNamaBarang(String namaBarang) {
        this.namaBarang = namaBarang;
    }

    public double getBeratKg() {
        return beratKg;
    }

    public void setBeratKg(double beratKg) {
        this.beratKg = beratKg;
    }
}
