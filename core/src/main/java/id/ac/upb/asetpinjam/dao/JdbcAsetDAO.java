package id.ac.upb.asetpinjam.dao;

import id.ac.upb.asetpinjam.exception.DataAksesException;
import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Kondisi;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.StatusAset;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

/** DAO JDBC untuk tabel aset. */
public class JdbcAsetDAO implements AsetDAO {

    private final Supplier<Connection> sumberKoneksi;

    public JdbcAsetDAO(Supplier<Connection> sumberKoneksi) {
        if (sumberKoneksi == null) {
            throw new IllegalArgumentException("sumber koneksi wajib diisi");
        }
        this.sumberKoneksi = sumberKoneksi;
    }

    @Override
    public void simpan(Aset aset) {
        if (aset == null) {
            throw new IllegalArgumentException("aset wajib diisi");
        }
        String sql = "INSERT INTO aset (kode, nama, jenis, status, kondisi, kapasitas, spesifikasi, "
                + "nomor_inventaris, laboratorium, tingkat_risiko) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection koneksi = sumberKoneksi.get(); PreparedStatement pernyataan = koneksi.prepareStatement(sql)) {
            isiParameterAset(pernyataan, aset);
            pernyataan.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Gagal menyimpan aset " + aset.getKode(), e);
        }
    }

    @Override
    public Optional<Aset> cariByKode(String kode) {
        String sql = "SELECT * FROM aset WHERE kode = ?";
        try (Connection koneksi = sumberKoneksi.get(); PreparedStatement pernyataan = koneksi.prepareStatement(sql)) {
            pernyataan.setString(1, kode);
            try (ResultSet hasil = pernyataan.executeQuery()) {
                return hasil.next() ? Optional.of(bacaAset(hasil)) : Optional.empty();
            }
        } catch (SQLException | IllegalArgumentException e) {
            throw new DataAksesException("Gagal mencari aset " + kode, e);
        }
    }

    @Override
    public List<Aset> semua() {
        String sql = "SELECT * FROM aset ORDER BY kode";
        List<Aset> aset = new ArrayList<>();
        try (Connection koneksi = sumberKoneksi.get(); PreparedStatement pernyataan = koneksi.prepareStatement(sql);
                ResultSet hasil = pernyataan.executeQuery()) {
            while (hasil.next()) {
                aset.add(bacaAset(hasil));
            }
            return aset;
        } catch (SQLException | IllegalArgumentException e) {
            throw new DataAksesException("Gagal membaca daftar aset", e);
        }
    }

    @Override
    public void perbarui(Aset aset) {
        if (aset == null) {
            throw new IllegalArgumentException("aset wajib diisi");
        }
        String sql = "UPDATE aset SET nama = ?, status = ?, kondisi = ? WHERE kode = ?";
        try (Connection koneksi = sumberKoneksi.get(); PreparedStatement pernyataan = koneksi.prepareStatement(sql)) {
            pernyataan.setString(1, aset.getNama());
            pernyataan.setString(2, aset.getStatus().name());
            pernyataan.setString(3, aset.getKondisi().name());
            pernyataan.setString(4, aset.getKode());
            if (pernyataan.executeUpdate() == 0) {
                throw new DataAksesException("Aset tidak ditemukan: " + aset.getKode(), null);
            }
        } catch (SQLException e) {
            throw new DataAksesException("Gagal memperbarui aset " + aset.getKode(), e);
        }
    }

    @Override
    public boolean hapus(String kode) {
        String sql = "DELETE FROM aset WHERE kode = ?";
        try (Connection koneksi = sumberKoneksi.get(); PreparedStatement pernyataan = koneksi.prepareStatement(sql)) {
            pernyataan.setString(1, kode);
            return pernyataan.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DataAksesException("Gagal menghapus aset " + kode, e);
        }
    }

    private static Aset bacaAset(ResultSet hasil) throws SQLException {
        JenisAset jenis = JenisAset.valueOf(hasil.getString("jenis"));
        String[] atribut = switch (jenis) {
            case RUANG -> new String[] {Integer.toString(hasil.getInt("kapasitas"))};
            case LAPTOP -> new String[] {hasil.getString("spesifikasi"), hasil.getString("nomor_inventaris")};
            case ALAT_LAB -> new String[] {hasil.getString("laboratorium"), hasil.getString("tingkat_risiko")};
        };
        Aset aset = AsetFactory.buat(jenis, hasil.getString("kode"), hasil.getString("nama"), atribut);
        aset.setStatus(StatusAset.valueOf(hasil.getString("status")));
        aset.setKondisi(Kondisi.valueOf(hasil.getString("kondisi")));
        return aset;
    }

    private static void isiParameterAset(PreparedStatement pernyataan, Aset aset) throws SQLException {
        pernyataan.setString(1, aset.getKode());
        pernyataan.setString(2, aset.getNama());
        pernyataan.setString(3, aset.getJenis().name());
        pernyataan.setString(4, aset.getStatus().name());
        pernyataan.setString(5, aset.getKondisi().name());
        pernyataan.setObject(6, aset instanceof Ruang ruang ? ruang.getKapasitas() : null);
        pernyataan.setString(7, aset instanceof Laptop laptop ? laptop.getSpesifikasi() : null);
        pernyataan.setString(8, aset instanceof Laptop laptop ? laptop.getNomorInventaris() : null);
        pernyataan.setString(9, aset instanceof AlatLab alat ? alat.getLaboratorium() : null);
        pernyataan.setString(10, aset instanceof AlatLab alat ? alat.getTingkatRisiko().name() : null);
    }
}
