package Model;

public class PengirimanExpress extends Pengiriman {
    @Override
    public int hitungEstimasi(int jarakKm) {
        int estimasi = jarakKm / 500;
        return Math.max(1, estimasi);
    }

    @Override
    public String getJenisPengiriman() {
        return "Express";
    }
}
