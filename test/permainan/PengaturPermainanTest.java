
package permainan;

import model.PapanPuzzle;
import model.Skor;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PengaturPermainanTest {

    @Test
    void tesKondisiAwalPapan() {
        PapanPuzzle papan = new PapanPuzzle();
        Skor skor = new Skor();

        PengaturPermainan permainan =
                new PengaturPermainan(papan, skor);

        assertTrue(permainan.periksaKemenangan());
    }

    @Test
    public void tesPindahkanAngkaBerdekatan() {
        PapanPuzzle papan = new PapanPuzzle();
        Skor skor = new Skor();
        PengaturPermainan pengatur = new PengaturPermainan(papan, skor);

        assertTrue(pengatur.pindahkan(2, 3));

        assertTrue(papan.getElemen(2, 3).adalahKosong());
        assertEquals(12, papan.getElemen(3, 3).getNilai());
    }

    @Test
    void tesJumlahLangkahBertambah() {
        PapanPuzzle papan = new PapanPuzzle();
        Skor skor = new Skor();

        PengaturPermainan permainan =
                new PengaturPermainan(papan, skor);

        permainan.pindahkan(2, 3);

        assertEquals(1, skor.getJumlahLangkah());
    }

    @Test
    void tesPindahkanAngkaTidakBerdekatan() {
        PapanPuzzle papan = new PapanPuzzle();
        Skor skor = new Skor();

        PengaturPermainan permainan =
                new PengaturPermainan(papan, skor);

        assertFalse(permainan.pindahkan(0, 0));
        assertEquals(0, skor.getJumlahLangkah());
    }

    @Test
    void tesPosisiDiLuarPapan() {
        PapanPuzzle papan = new PapanPuzzle();
        Skor skor = new Skor();

        PengaturPermainan permainan =
                new PengaturPermainan(papan, skor);

        assertFalse(permainan.pindahkan(4, 0));
        assertFalse(permainan.pindahkan(-1, 0));
        assertEquals(0, skor.getJumlahLangkah());
    }

    @Test
    void tesPapanMenangSetelahGerakan() {
        PapanPuzzle papan = new PapanPuzzle();
        Skor skor = new Skor();

        PengaturPermainan permainan =
                new PengaturPermainan(papan, skor);

        assertTrue(permainan.pindahkan(2, 3));
        assertTrue(permainan.pindahkan(3, 3));

        assertTrue(permainan.periksaKemenangan());
    }

    @Test
    void tesPapanBelumMenang() {
        PapanPuzzle papan = new PapanPuzzle();
        Skor skor = new Skor();

        PengaturPermainan permainan =
                new PengaturPermainan(papan, skor);

        permainan.pindahkan(2, 3);

        assertFalse(permainan.periksaKemenangan());
    }

    @Test
    void tesGerakanTidakValidTidakMenambahLangkah() {
        PapanPuzzle papan = new PapanPuzzle();
        Skor skor = new Skor();

        PengaturPermainan permainan =
                new PengaturPermainan(papan, skor);

        permainan.pindahkan(0, 0);
        permainan.pindahkan(1, 1);

        assertEquals(0, skor.getJumlahLangkah());
    }
}
