/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.dao.jdbc;

import id.ac.uniska.pbo2.siperpus.config.Database;
import id.ac.uniska.pbo2.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author ASUS TUF
 */

public class BukuDaoJdbc implements BukuDao {

    @Override
    public List<Buku> semua() {
        String sql = "SELECT id, kode, judul, penulis, tahun, stok FROM buku ORDER BY kode";
        List<Buku> hasil = new ArrayList<>();
        try (Connection conn = Database.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                hasil.add(petakan(rs));
            }
            return hasil;
        } catch (SQLException e) {
            throw new DataAksesException("Gagal membaca daftar buku dari database.", e);
        }
    }

    @Override
    public List<Buku> cari(String kataKunci) {
        String sql = """
                SELECT id, kode, judul, penulis, tahun, stok
                FROM buku
                WHERE kode LIKE ? OR judul LIKE ? OR penulis LIKE ?
                ORDER BY kode
                """;
        String pola = "%" + kataKunci + "%";
        List<Buku> hasil = new ArrayList<>();
        try (Connection conn = Database.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, pola);
            ps.setString(2, pola);
            ps.setString(3, pola);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    hasil.add(petakan(rs));
                }
            }
            return hasil;
        } catch (SQLException e) {
            throw new DataAksesException("Gagal mencari buku di database.", e);
        }
    }

    @Override
    public Buku cariId(int id) {
        String sql = "SELECT id, kode, judul, penulis, tahun, stok FROM buku WHERE id = ?";
        try (Connection conn = Database.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? petakan(rs) : null;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Gagal mencari buku berdasarkan ID.", e);
        }
    }

    @Override
    public Buku cariKode(String kode) {
        String sql = "SELECT id, kode, judul, penulis, tahun, stok FROM buku WHERE kode = ?";
        try (Connection conn = Database.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, kode);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? petakan(rs) : null;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Gagal mencari buku berdasarkan kode.", e);
        }
    }

    @Override
    public Buku tambah(Buku buku) {
        String sql = "INSERT INTO buku (kode, judul, penulis, tahun, stok) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Database.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, buku.kode());
            ps.setString(2, buku.judul());
            ps.setString(3, buku.penulis());
            ps.setInt(4, buku.tahun());
            ps.setInt(5, buku.stok());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return buku.denganId(keys.getInt(1));
                }
            }
            return buku;
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                throw new DataAksesException("Kode buku '" + buku.kode() + "' sudah terdaftar.", e);
            }
            throw new DataAksesException("Gagal menambah data buku ke database.", e);
        }
    }

    @Override
    public void ubah(Buku buku) {
        String sql = "UPDATE buku SET kode = ?, judul = ?, penulis = ?, tahun = ?, stok = ? WHERE id = ?";
        try (Connection conn = Database.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, buku.kode());
            ps.setString(2, buku.judul());
            ps.setString(3, buku.penulis());
            ps.setInt(4, buku.tahun());
            ps.setInt(5, buku.stok());
            ps.setInt(6, buku.id());
            ps.executeUpdate();
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                throw new DataAksesException("Kode buku '" + buku.kode() + "' sudah digunakan buku lain.", e);
            }
            throw new DataAksesException("Gagal mengubah data buku di database.", e);
        }
    }

    @Override
    public void hapus(int id) {
        String sql = "DELETE FROM buku WHERE id = ?";
        try (Connection conn = Database.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Gagal menghapus data buku dari database.", e);
        }
    }

    private Buku petakan(ResultSet rs) throws SQLException {
        return new Buku(
                rs.getInt("id"),
                rs.getString("kode"),
                rs.getString("judul"),
                rs.getString("penulis"),
                rs.getInt("tahun"),
                rs.getInt("stok")
        );
    }
}
