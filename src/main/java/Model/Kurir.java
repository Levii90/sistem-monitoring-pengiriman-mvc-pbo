package Model;

public class Kurir {
    private int id;
    private String namaKurir;
    private String noHp;
    private String wilayah;
    private String statusKurir;

    public Kurir() {}

    public Kurir(int id, String namaKurir, String noHp, String wilayah, String statusKurir) {
        this.id = id;
        this.namaKurir = namaKurir;
        this.noHp = noHp;
        this.wilayah = wilayah;
        this.statusKurir = statusKurir;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNamaKurir() {
        return namaKurir;
    }

    public void setNamaKurir(String namaKurir) {
        this.namaKurir = namaKurir;
    }

    public String getNoHp() {
        return noHp;
    }

    public void setNoHp(String noHp) {
        this.noHp = noHp;
    }

    public String getWilayah() {
        return wilayah;
    }

    public void setWilayah(String wilayah) {
        this.wilayah = wilayah;
    }

    public String getStatusKurir() {
        return statusKurir;
    }

    public void setStatusKurir(String statusKurir) {
        this.statusKurir = statusKurir;
    }

    @Override
    public String toString() {
        if (id == 0) return "-- Pilih Kurir --";
        return id + " - " + namaKurir + " (" + wilayah + ")";
    }
}
