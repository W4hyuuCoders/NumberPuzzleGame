
package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PapanPuzzleTest {

    @Test
    void tesUkuranPapan() {
        PapanPuzzle papan = new PapanPuzzle();

        assertEquals(4, papan.getUkuran());
    }

    @Test
    void tesJumlahElemenPapan() {
        PapanPuzzle papan = new PapanPuzzle();

        assertEquals(16, papan.getElemen().size());
    }

    @Test
    void tesSusunanAwalPapan() {
        PapanPuzzle papan = new PapanPuzzle();

        assertEquals(1, papan.getElemen(0, 0).getNilai());
        assertEquals(15, papan.getElemen(3, 2).getNilai());
        assertTrue(papan.getElemen(3, 3).adalahKosong());
    }

    @Test
    void tesKotakDiLuarPapan() {
        PapanPuzzle papan = new PapanPuzzle();

        assertThrows(
            IndexOutOfBoundsException.class,
            () -> papan.getElemen(4, 0)
        );
    }

    @Test
    void tesSimpanDanMuatPapan() {
        PapanPuzzle papan = new PapanPuzzle();

        String data = papan.buatDataSimpan();

        PapanPuzzle papanBaru = new PapanPuzzle();
        papanBaru.acakPapan(10);
        papanBaru.muatDataSimpan(data);

        assertEquals(data, papanBaru.buatDataSimpan());
    }

    @Test
    void tesDataSimpanTidakValid() {
        PapanPuzzle papan = new PapanPuzzle();

        assertThrows(
            IllegalArgumentException.class,
            () -> papan.muatDataSimpan("1,2,3")
        );
    }

    @Test
    void tesAcakPapan() {
        PapanPuzzle papan = new PapanPuzzle();

        papan.acakPapan(50);

        assertEquals(16, papan.getElemen().size());

        long jumlahKosong = papan.getElemen()
            .stream()
            .filter(ElemenPapan::adalahKosong)
            .count();

        assertEquals(1, jumlahKosong);
    }

    @Test
    void tesAcakDenganJumlahTidakValid() {
        PapanPuzzle papan = new PapanPuzzle();

        assertThrows(
            IllegalArgumentException.class,
            () -> papan.acakPapan(0)
        );
    }
}
