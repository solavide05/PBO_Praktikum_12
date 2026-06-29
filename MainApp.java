import java.util.List;

public class MainApp {

    public static void main(String[] args) {

        HeroDAO dao = new HeroDAO();

        System.out.println("===== DATA AWAL =====");

        List<Hero> daftar = dao.ambilSemuaHero();

        for (Hero h : daftar) {
            System.out.println(
                    h.getId() + " | "
                    + h.getNama() + " | Level : "
                    + h.getLevel());
        }

        System.out.println("\n=== UPDATE HERO ID 1 MENJADI LEVEL 100 ===");
        dao.updateLevel(1, 100);

        System.out.println("\n=== HAPUS HERO ID 2 ===");
        dao.hapusHero(2);

        System.out.println("\n===== DATA SETELAH UPDATE & DELETE =====");

        daftar = dao.ambilSemuaHero();

        for (Hero h : daftar) {
            System.out.println(
                    h.getId() + " | "
                    + h.getNama() + " | Level : "
                    + h.getLevel());
        }
    }
}