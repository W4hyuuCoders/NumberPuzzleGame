
package permainan;

import model.PapanPuzzle;
import model.ElemenPapan;
import model.Skor;

/**
 * Mengatur logika utama permainan puzzle.
 */
public class PengaturPermainan {

    private PapanPuzzle papan;
    private Skor skor;

    public PengaturPermainan(PapanPuzzle papan, Skor skor) {
        this.papan = papan;
        this.skor = skor;
    }

    /**
     * Memindahkan angka ke kotak kosong jika bersebelahan.
     */
    public boolean pindahkan(int baris, int kolom) {

        if (baris < 0 || baris >= papan.getUkuran()
                || kolom < 0 || kolom >= papan.getUkuran()) {
            return false;
        }

        int barisKosong = -1;
        int kolomKosong = -1;

        for (int b = 0; b < papan.getUkuran(); b++) {
            for (int k = 0; k < papan.getUkuran(); k++) {
                if (papan.getElemen(b, k).adalahKosong()) {
                    barisKosong = b;
                    kolomKosong = k;
                    break;
                }
            }

            if (barisKosong != -1) {
                break;
            }
        }

        int jarak = Math.abs(baris - barisKosong)
                + Math.abs(kolom - kolomKosong);

        if (jarak != 1) {
            return false;
        }

        int posisiAngka = baris * papan.getUkuran() + kolom;
        int posisiKosong = barisKosong * papan.getUkuran()
                + kolomKosong;

        papan.tukarElemen(posisiAngka, posisiKosong);

        skor.tambahLangkah();

        return true;
    }

    /**
     * Memeriksa apakah puzzle sudah tersusun benar.
     */
    public boolean periksaKemenangan() {

        int nilaiBenar = 1;

        for (int b = 0; b < papan.getUkuran(); b++) {
            for (int k = 0; k < papan.getUkuran(); k++) {

                ElemenPapan elemen = papan.getElemen(b, k);

                if (b == papan.getUkuran() - 1
                        && k == papan.getUkuran() - 1) {
                    return elemen.adalahKosong();
                }

                if (elemen.getNilai() != nilaiBenar) {
                    return false;
                }

                nilaiBenar++;
            }
        }

        return true;
    }
}
