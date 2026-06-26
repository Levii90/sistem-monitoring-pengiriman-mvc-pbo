package Model;

public class Pengiriman {
    private int id;
    private String noResi;
    private String namaPengirim;
    private String namaPenerima;
    private String alamatTujuan;
    private Barang barang;       // Komposisi: Pengiriman memiliki Barang.
    private int jarakKm;
    private String tanggalKirim;
    private int estimasiHari;
    private String statusPengiriman;
    private Kurir kurir;         // Agregasi: Kurir tetap bisa hidup tanpa Pengiriman.

    public Pengiriman() {
        this.barang = new Barang();
    }

    public int hitungEstimasi(int jarakKm) {
        if (jarakKm <= 100) {
            return 1;
        } else if (jarakKm <= 500) {
            return 3;
        } else if (jarakKm <= 1000) {
            return 5;
        }
        return 7;
    }

    public String getJenisPengiriman() {
        return "Umum";
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNoResi() {
        return noResi;
    }

    public void setNoResi(String noResi) {
        this.noResi = noResi;
    }

    public String getNamaPengirim() {
        return namaPengirim;
    }

    public void setNamaPengirim(String namaPengirim) {
        this.namaPengirim = namaPengirim;
    }

    public String getNamaPenerima() {
        return namaPenerima;
    }

    public void setNamaPenerima(String namaPenerima) {
        this.namaPenerima = namaPenerima;
    }

    public String getAlamatTujuan() {
        return alamatTujuan;
    }

    public void setAlamatTujuan(String alamatTujuan) {
        this.alamatTujuan = alamatTujuan;
    }

    public Barang getBarang() {
        return barang;
    }

    public void setBarang(Barang barang) {
        if (barang == null) {
            this.barang = new Barang();
        } else {
            this.barang = barang;
        }
    }

    public int getJarakKm() {
        return jarakKm;
    }

    public void setJarakKm(int jarakKm) {
        this.jarakKm = jarakKm;
    }

    public String getTanggalKirim() {
        return tanggalKirim;
    }

    public void setTanggalKirim(String tanggalKirim) {
        this.tanggalKirim = tanggalKirim;
    }

    public int getEstimasiHari() {
        return estimasiHari;
    }

    public void setEstimasiHari(int estimasiHari) {
        this.estimasiHari = estimasiHari;
    }

    public String getStatusPengiriman() {
        return statusPengiriman;
    }

    public void setStatusPengiriman(String statusPengiriman) {
        this.statusPengiriman = statusPengiriman;
    }

    public Kurir getKurir() {
        return kurir;
    }

    public void setKurir(Kurir kurir) {
        this.kurir = kurir;
    }

    @Override
    public String toString() {
        if (id == 0) return "-- Pilih Pengiriman --";
        return id + " - " + noResi + " | " + namaPenerima;
    }
}
