package Controller;

import Model.Barang;
import Model.CrudRepository;
import Model.DataBaseConnection;
import Model.Kurir;
import Model.Pembayaran;
import Model.Pengiriman;
import Model.PengirimanExpress;
import Model.PengirimanReguler;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PembayaranController implements CrudRepository<Pembayaran> {

    @Override
    public boolean insert(Pembayaran data) {
        String sql = "INSERT INTO pembayaran (pengiriman_id, tanggal_pembayaran, metode_pembayaran, total_bayar, status_pembayaran, keterangan) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, data.getPengirimanId());
            ps.setString(2, data.getTanggalPembayaran());
            ps.setString(3, data.getMetodePembayaran());
            ps.setDouble(4, data.getTotalBayar());
            ps.setString(5, data.getStatusPembayaran());
            ps.setString(6, data.getKeterangan());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(Pembayaran data) {
        String sql = "UPDATE pembayaran SET pengiriman_id=?, tanggal_pembayaran=?, metode_pembayaran=?, total_bayar=?, status_pembayaran=?, keterangan=? WHERE id=?";
        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, data.getPengirimanId());
            ps.setString(2, data.getTanggalPembayaran());
            ps.setString(3, data.getMetodePembayaran());
            ps.setDouble(4, data.getTotalBayar());
            ps.setString(5, data.getStatusPembayaran());
            ps.setString(6, data.getKeterangan());
            ps.setInt(7, data.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM pembayaran WHERE id=?";
        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Pembayaran> getAll() {
        List<Pembayaran> list = new ArrayList<>();
        String sql = selectQuery() + " ORDER BY b.id DESC";
        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<Pembayaran> search(String keyword) {
        List<Pembayaran> list = new ArrayList<>();
        String sql = selectQuery() + " WHERE p.no_resi LIKE ? OR b.metode_pembayaran LIKE ? OR b.status_pembayaran LIKE ? OR b.keterangan LIKE ? ORDER BY b.id DESC";
        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            String key = "%" + keyword + "%";
            for (int i = 1; i <= 4; i++) ps.setString(i, key);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapResultSet(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    private String selectQuery() {
        return "SELECT b.*, p.no_resi, p.nama_pengirim, p.nama_penerima, p.alamat_tujuan, p.nama_barang, p.berat_kg, p.jarak_km, p.tanggal_kirim, p.jenis_pengiriman, p.estimasi_hari, p.status_pengiriman, p.kurir_id, "
                + "k.nama_kurir, k.no_hp, k.wilayah, k.status_kurir "
                + "FROM pembayaran b "
                + "JOIN pengiriman p ON b.pengiriman_id = p.id "
                + "LEFT JOIN kurir k ON p.kurir_id = k.id";
    }

    private Pembayaran mapResultSet(ResultSet rs) throws SQLException {
        String jenis = rs.getString("jenis_pengiriman");
        Pengiriman p = "Express".equalsIgnoreCase(jenis) ? new PengirimanExpress() : new PengirimanReguler();
        p.setId(rs.getInt("pengiriman_id"));
        p.setNoResi(rs.getString("no_resi"));
        p.setNamaPengirim(rs.getString("nama_pengirim"));
        p.setNamaPenerima(rs.getString("nama_penerima"));
        p.setAlamatTujuan(rs.getString("alamat_tujuan"));
        p.setBarang(new Barang(rs.getString("nama_barang"), rs.getDouble("berat_kg")));
        p.setJarakKm(rs.getInt("jarak_km"));
        p.setTanggalKirim(rs.getString("tanggal_kirim"));
        p.setEstimasiHari(rs.getInt("estimasi_hari"));
        p.setStatusPengiriman(rs.getString("status_pengiriman"));

        int kurirId = rs.getInt("kurir_id");
        if (!rs.wasNull()) {
            p.setKurir(new Kurir(
                    kurirId,
                    rs.getString("nama_kurir"),
                    rs.getString("no_hp"),
                    rs.getString("wilayah"),
                    rs.getString("status_kurir")
            ));
        }

        Pembayaran b = new Pembayaran();
        b.setId(rs.getInt("id"));
        b.setPengiriman(p);
        b.setTanggalPembayaran(rs.getString("tanggal_pembayaran"));
        b.setMetodePembayaran(rs.getString("metode_pembayaran"));
        b.setTotalBayar(rs.getDouble("total_bayar"));
        b.setStatusPembayaran(rs.getString("status_pembayaran"));
        b.setKeterangan(rs.getString("keterangan"));
        return b;
    }
}
