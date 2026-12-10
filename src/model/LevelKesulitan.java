
package model;

/**
 * Mengatur tingkat kesulitan permainan puzzle.
 */
public class LevelKesulitan {

    private String namaLevel;
    private int jumlahAngkaAcak;
    private int batasWaktuDetik;

    public LevelKesulitan(
            String namaLevel,
            int jumlahAngkaAcak,
            int batasWaktuDetik) {

        if (jumlahAngkaAcak < 1 || batasWaktuDetik < 1) {
            throw new IllegalArgumentException(
                "Pengaturan level harus lebih dari nol."
            );
        }

        this.namaLevel = namaLevel;
        this.jumlahAngkaAcak = jumlahAngkaAcak;
        this.batasWaktuDetik = batasWaktuDetik;
    }

    public String getNamaLevel() {
        return namaLevel;
    }

    public int getJumlahAngkaAcak() {
        return jumlahAngkaAcak;
    }

    public int getBatasWaktuDetik() {
        return batasWaktuDetik;
    }

    public static LevelKesulitan mudah() {
        return new LevelKesulitan("Mudah", 50, 600);
    }

    public static LevelKesulitan sedang() {
        return new LevelKesulitan("Sedang", 150, 480);
    }

    public static LevelKesulitan sulit() {
        return new LevelKesulitan("Sulit", 300, 360);
    }
}
