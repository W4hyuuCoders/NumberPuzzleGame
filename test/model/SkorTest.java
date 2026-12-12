
package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SkorTest {

    @Test
    void tesSkorAwal() {
        Skor skor = new Skor();

        assertEquals(0, skor.getJumlahLangkah());
        assertEquals(0, skor.getWaktuDetik());
        assertEquals(0, skor.getNilaiAkhir());
    }

    @Test
    void tesTambahLangkah() {
        Skor skor = new Skor();

        skor.tambahLangkah();
        skor.tambahLangkah();

        assertEquals(2, skor.getJumlahLangkah());
    }

    @Test
    void tesAturWaktu() {
        Skor skor = new Skor();

        skor.aturWaktu(120);

        assertEquals(120, skor.getWaktuDetik());
    }

    @Test
    void tesWaktuTidakBolehNegatif() {
        Skor skor = new Skor();

        assertThrows(
            IllegalArgumentException.class,
            () -> skor.aturWaktu(-10)
        );
    }

    @Test
    void tesHitungSkor() {
        Skor skor = new Skor();

        skor.tambahLangkah();
        skor.tambahLangkah();
        skor.aturWaktu(100);

        skor.hitungSkor();

        assertEquals(9780, skor.getNilaiAkhir());
    }

    @Test
    void tesSkorTidakBolehNegatif() {
        Skor skor = new Skor();

        for (int i = 0; i < 1100; i++) {
            skor.tambahLangkah();
        }

        skor.aturWaktu(1000);
        skor.hitungSkor();

        assertEquals(0, skor.getNilaiAkhir());
    }

    @Test
    void tesMuatDataSkor() {
        Skor skor = new Skor();

        skor.muatData(10, 120, 9660);

        assertEquals(10, skor.getJumlahLangkah());
        assertEquals(120, skor.getWaktuDetik());
        assertEquals(9660, skor.getNilaiAkhir());
    }

    @Test
    void tesMuatDataTidakValid() {
        Skor skor = new Skor();

        assertThrows(
            IllegalArgumentException.class,
            () -> skor.muatData(-1, 100, 5000)
        );
    }
}
