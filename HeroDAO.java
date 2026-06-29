import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HeroDAO {

    // INSERT
    public void simpanPahlawan(Hero h) {

        String sql = "INSERT INTO hero (nama, level) VALUES (?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, h.getNama());
            pst.setInt(2, h.getLevel());

            pst.executeUpdate();

            System.out.println("Hero berhasil ditambahkan!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // READ
    public List<Hero> ambilSemuaHero() {

        List<Hero> daftarHero = new ArrayList<>();

        String sql = "SELECT * FROM hero";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                Hero h = new Hero();

                h.setId(rs.getInt("id"));
                h.setNama(rs.getString("nama"));
                h.setLevel(rs.getInt("level"));

                daftarHero.add(h);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return daftarHero;
    }

    // UPDATE
    public void updateLevel(int id_target, int level_baru) {

        // ? pertama = level baru
        // ? kedua = id hero yang akan diupdate
        String sql = "UPDATE hero SET level = ? WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, level_baru);
            pst.setInt(2, id_target);

            pst.executeUpdate();

            System.out.println("Level hero berhasil diupdate!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // DELETE
    public void hapusHero(int id_target) {

        // ? = id hero yang akan dihapus
        String sql = "DELETE FROM hero WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, id_target);

            pst.executeUpdate();

            System.out.println("Hero berhasil dihapus!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

}