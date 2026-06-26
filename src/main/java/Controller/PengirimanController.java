package Controller;

import Model.Barang;
import Model.CrudRepository;
import Model.DataBaseConnection;
import Model.Kurir;
import Model.Pengiriman;
import Model.PengirimanExpress;
import Model.PengirimanReguler;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PengirimanController implements CrudRepository<Pengiriman> {

    @Override
    public boolean insert(Pengiriman data) {
        String sql = "INSERT INTO pengiriman "
                + "(no_resi, nama_pengirim, nama_penerima, alamat_tujuan, nama_barang, berat_kg, jarak_km, tanggal_kirim, jenis_pengiriman, estimasi_hari, status_pengiriman, kurir_id) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            fillStatement(ps, data, false);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(Pengiriman data) {
        String sql = "UPDATE pengiriman SET no_resi=?, nama_pengirim=?, nama_penerima=?, alamat_tujuan=?, nama_barang=?, berat_kg=?, jarak_km=?, tanggal_kirim=?, jenis_pengiriman=?, estimasi_hari=?, status_pengiriman=?, kurir_id=? WHERE id=?";
        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            fillStatement(ps, data, true);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private void fillStatement(PreparedStatement ps, Pengiriman data, boolean includeId) throws SQLException {
        ps.setString(1, data.getNoResi());
        ps.setString(2, data.getNamaPengirim());
        ps.setString(3, data.getNamaPenerima());
        ps.setString(4, data.getAlamatTujuan());
        ps.setString(5, data.getBarang().getNamaBarang());
        ps.setDouble(6, data.getBarang().getBeratKg());
        ps.setInt(7, data.getJarakKm());
        ps.setString(8, data.getTanggalKirim());
        ps.setString(9, data.getJenisPengiriman());
        ps.setInt(10, data.getEstimasiHari());
        ps.setString(11, data.getStatusPengiriman());
        if (data.getKurir() == null || data.getKurir().getId() == 0) {
            ps.setNull(12, java.sql.Types.INTEGER);
        } else {
            ps.setInt(12, data.getKurir().getId());
        }
        if (includeId) {
            ps.setInt(13, data.getId());
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM pengiriman WHERE id=?";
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
    public List<Pengiriman> getAll() {
        List<Pengiriman> list = new ArrayList<>();
        String sql = selectQuery() + " ORDER BY p.id DESC";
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
    public List<Pengiriman> search(String keyword) {
        List<Pengiriman> list = new ArrayList<>();
        String sql = selectQuery() + " WHERE p.no_resi LIKE ? OR p.nama_pengirim LIKE ? OR p.nama_penerima LIKE ? OR p.status_pengiriman LIKE ? OR k.nama_kurir LIKE ? ORDER BY p.id DESC";
        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            String key = "%" + keyword + "%";
            for (int i = 1; i <= 5; i++) ps.setString(i, key);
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

    public Pengiriman getById(int id) {
        String sql = selectQuery() + " WHERE p.id=?";
        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapResultSet(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    private String selectQuery() {
        return "SELECT p.*, k.nama_kurir, k.no_hp, k.wilayah, k.status_kurir "
                + "FROM pengiriman p LEFT JOIN kurir k ON p.kurir_id = k.id";
    }

    private Pengiriman mapResultSet(ResultSet rs) throws SQLException {
        String jenis = rs.getString("jenis_pengiriman");
        Pengiriman p = "Express".equalsIgnoreCase(jenis) ? new PengirimanExpress() : new PengirimanReguler();
        p.setId(rs.getInt("id"));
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
            Kurir k = new Kurir(
                    kurirId,
                    rs.getString("nama_kurir"),
                    rs.getString("no_hp"),
                    rs.getString("wilayah"),
                    rs.getString("status_kurir")
            );
            p.setKurir(k);
        }
        return p;
    }
}
