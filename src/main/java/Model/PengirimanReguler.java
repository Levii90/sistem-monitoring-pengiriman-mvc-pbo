package Model;

public class PengirimanReguler extends Pengiriman {
    @Override
    public int hitungEstimasi(int jarakKm) {
        return super.hitungEstimasi(jarakKm);
    }

    @Override
    public String getJenisPengiriman() {
        return "Reguler";
    }
}
