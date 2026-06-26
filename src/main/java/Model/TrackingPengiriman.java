package Model;

public class TrackingPengiriman {
    private int id;
    private Pengiriman pengiriman; // Asosiasi: Tracking berhubungan dengan satu Pengiriman.
    private String tanggalUpdate;
    private String lokasi;
    private String status;
    private String keterangan;

    public TrackingPengiriman() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Pengiriman getPengiriman() {
        return pengiriman;
    }

    public void setPengiriman(Pengiriman pengiriman) {
        this.pengiriman = pengiriman;
    }

    public int getPengirimanId() {
        if (pengiriman == null) return 0;
        return pengiriman.getId();
    }

    public String getNoResi() {
        if (pengiriman == null) return "";
        return pengiriman.getNoResi();
    }

    public String getTanggalUpdate() {
        return tanggalUpdate;
    }

    public void setTanggalUpdate(String tanggalUpdate) {
        this.tanggalUpdate = tanggalUpdate;
    }

    public String getLokasi() {
        return lokasi;
    }

    public void setLokasi(String lokasi) {
        this.lokasi = lokasi;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }
}
