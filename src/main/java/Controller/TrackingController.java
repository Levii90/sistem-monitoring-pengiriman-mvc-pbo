package Controller;

import Model.Barang;
import Model.CrudRepository;
import Model.DataBaseConnection;
import Model.Kurir;
import Model.Pengiriman;
import Model.PengirimanExpress;
import Model.PengirimanReguler;
import Model.TrackingPengiriman;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TrackingController implements CrudRepository<TrackingPengiriman> {

    @Override
    public boolean insert(TrackingPengiriman data) {
        String sql = "INSERT INTO tracking_pengiriman (pengiriman_id, tanggal_update, lokasi, status, keterangan) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, data.getPengirimanId());
            ps.setString(2, data.getTanggalUpdate());
            ps.setString(3, data.getLokasi());
            ps.setString(4, data.getStatus());
            ps.setString(5, data.getKeterangan());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(TrackingPengiriman data) {
        String sql = "UPDATE tracking_pengiriman SET pengiriman_id=?, tanggal_update=?, lokasi=?, status=?, keterangan=? WHERE id=?";
        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, data.getPengirimanId());
            ps.setString(2, data.getTanggalUpdate());
            ps.setString(3, data.getLokasi());
            ps.setString(4, data.getStatus());
            ps.setString(5, data.getKeterangan());
            ps.setInt(6, data.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM tracking_pengiriman WHERE id=?";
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
    public List<TrackingPengiriman> getAll() {
        List<TrackingPengiriman> list = new ArrayList<>();
        String sql = selectQuery() + " ORDER BY t.id DESC";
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
    public List<TrackingPengiriman> search(String keyword) {
        List<TrackingPengiriman> list = new ArrayList<>();
        String sql = selectQuery() + " WHERE p.no_resi LIKE ? OR t.lokasi LIKE ? OR t.status LIKE ? OR t.keterangan LIKE ? ORDER BY t.id DESC";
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
        return "SELECT t.*, p.no_resi, p.nama_pengirim, p.nama_penerima, p.alamat_tujuan, p.nama_barang, p.berat_kg, p.jarak_km, p.tanggal_kirim, p.jenis_pengiriman, p.estimasi_hari, p.status_pengiriman, p.kurir_id, "
                + "k.nama_kurir, k.no_hp, k.wilayah, k.status_kurir "
                + "FROM tracking_pengiriman t "
                + "JOIN pengiriman p ON t.pengiriman_id = p.id "
                + "LEFT JOIN kurir k ON p.kurir_id = k.id";
    }

    private TrackingPengiriman mapResultSet(ResultSet rs) throws SQLException {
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

        TrackingPengiriman t = new TrackingPengiriman();
        t.setId(rs.getInt("id"));
        t.setPengiriman(p);
        t.setTanggalUpdate(rs.getString("tanggal_update"));
        t.setLokasi(rs.getString("lokasi"));
        t.setStatus(rs.getString("status"));
        t.setKeterangan(rs.getString("keterangan"));
        return t;
    }
}
