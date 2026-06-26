package Controller;

import Model.CrudRepository;
import Model.DataBaseConnection;
import Model.Kurir;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class KurirController implements CrudRepository<Kurir> {

    @Override
    public boolean insert(Kurir data) {
        String sql = "INSERT INTO kurir (nama_kurir, no_hp, wilayah, status_kurir) VALUES (?, ?, ?, ?)";
        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, data.getNamaKurir());
            ps.setString(2, data.getNoHp());
            ps.setString(3, data.getWilayah());
            ps.setString(4, data.getStatusKurir());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(Kurir data) {
        String sql = "UPDATE kurir SET nama_kurir=?, no_hp=?, wilayah=?, status_kurir=? WHERE id=?";
        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, data.getNamaKurir());
            ps.setString(2, data.getNoHp());
            ps.setString(3, data.getWilayah());
            ps.setString(4, data.getStatusKurir());
            ps.setInt(5, data.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM kurir WHERE id=?";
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
    public List<Kurir> getAll() {
        List<Kurir> list = new ArrayList<>();
        String sql = "SELECT * FROM kurir ORDER BY id DESC";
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
    public List<Kurir> search(String keyword) {
        List<Kurir> list = new ArrayList<>();
        String sql = "SELECT * FROM kurir WHERE nama_kurir LIKE ? OR no_hp LIKE ? OR wilayah LIKE ? OR status_kurir LIKE ? ORDER BY id DESC";
        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            String key = "%" + keyword + "%";
            ps.setString(1, key);
            ps.setString(2, key);
            ps.setString(3, key);
            ps.setString(4, key);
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

    public Kurir getById(int id) {
        if (id <= 0) return null;
        String sql = "SELECT * FROM kurir WHERE id=?";
        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSet(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    private Kurir mapResultSet(ResultSet rs) throws SQLException {
        return new Kurir(
                rs.getInt("id"),
                rs.getString("nama_kurir"),
                rs.getString("no_hp"),
                rs.getString("wilayah"),
                rs.getString("status_kurir")
        );
    }
}
