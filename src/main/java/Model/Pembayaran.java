package Model;

public class Pembayaran {
    private int id;
    private Pengiriman pengiriman; // Asosiasi: Pembayaran terhubung dengan satu Pengiriman.
    private String tanggalPembayaran;
    private String metodePembayaran;
    private double totalBayar;
    private String statusPembayaran;
    private String keterangan;

    public Pembayaran() {}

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

    public String getTanggalPembayaran() {
        return tanggalPembayaran;
    }

    public void setTanggalPembayaran(String tanggalPembayaran) {
        this.tanggalPembayaran = tanggalPembayaran;
    }

    public String getMetodePembayaran() {
        return metodePembayaran;
    }

    public void setMetodePembayaran(String metodePembayaran) {
        this.metodePembayaran = metodePembayaran;
    }

    public double getTotalBayar() {
        return totalBayar;
    }

    public void setTotalBayar(double totalBayar) {
        this.totalBayar = totalBayar;
    }

    public String getStatusPembayaran() {
        return statusPembayaran;
    }

    public void setStatusPembayaran(String statusPembayaran) {
        this.statusPembayaran = statusPembayaran;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }
}
