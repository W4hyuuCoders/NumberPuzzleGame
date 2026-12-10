
package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.Pemain;

public class PemainDAO {

    public boolean simpan(Pemain pemain) {
        String sql = "INSERT INTO pemain (nama_pemain, skor_tertinggi) VALUES (?, ?)";

        try (Connection koneksi = KoneksiDB.getKoneksi();
             PreparedStatement ps = koneksi.prepareStatement(sql)) {

            ps.setString(1, pemain.getNamaPemain());
            ps.setInt(2, pemain.getSkorTertinggi());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menyimpan pemain: " + e.getMessage());
            return false;
        }
    }

    public Pemain cariBerdasarkanId(int id) {
        String sql = "SELECT * FROM pemain WHERE id_pemain = ?";

        try (Connection koneksi = KoneksiDB.getKoneksi();
             PreparedStatement ps = koneksi.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Pemain pemain = new Pemain(
                        rs.getInt("id_pemain"),
                        rs.getString("nama_pemain")
                    );

                    pemain.aturSkorTertinggi(
                        rs.getInt("skor_tertinggi")
                    );

                    return pemain;
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal mencari pemain: " + e.getMessage());
        }

        return null;
    }

    public boolean perbaruiSkor(int id, int skor) {
        String sql = "UPDATE pemain SET skor_tertinggi = ? WHERE id_pemain = ?";

        try (Connection koneksi = KoneksiDB.getKoneksi();
             PreparedStatement ps = koneksi.prepareStatement(sql)) {

            ps.setInt(1, skor);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal memperbarui skor: " + e.getMessage());
            return false;
        }
    }
}
