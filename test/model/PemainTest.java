
package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PemainTest {

    @Test
    void tesDataAwalPemain() {
        Pemain pemain = new Pemain(1, "Wahyu");

        assertEquals(1, pemain.getIdPemain());
        assertEquals("Wahyu", pemain.getNamaPemain());
        assertEquals(0, pemain.getSkorTertinggi());
    }

    @Test
    void tesUbahNamaPemain() {
        Pemain pemain = new Pemain(1, "Wahyu");

        pemain.setNamaPemain("Andi");

        assertEquals("Andi", pemain.getNamaPemain());
    }

    @Test
    void tesPerbaruiSkorTertinggi() {
        Pemain pemain = new Pemain(1, "Wahyu");

        pemain.perbaruiSkorTertinggi(5000);

        assertEquals(5000, pemain.getSkorTertinggi());
    }

    @Test
    void tesSkorLebihTinggi() {
        Pemain pemain = new Pemain(1, "Wahyu");

        pemain.perbaruiSkorTertinggi(5000);
        pemain.perbaruiSkorTertinggi(8000);

        assertEquals(8000, pemain.getSkorTertinggi());
    }

    @Test
    void tesSkorLebihRendahTidakMengubahRekor() {
        Pemain pemain = new Pemain(1, "Wahyu");

        pemain.perbaruiSkorTertinggi(8000);
        pemain.perbaruiSkorTertinggi(3000);

        assertEquals(8000, pemain.getSkorTertinggi());
    }

    @Test
    void tesSkorSamaTidakMengubahRekor() {
        Pemain pemain = new Pemain(1, "Wahyu");

        pemain.perbaruiSkorTertinggi(5000);
        pemain.perbaruiSkorTertinggi(5000);

        assertEquals(5000, pemain.getSkorTertinggi());
    }

    @Test
    void tesAturSkorTertinggi() {
        Pemain pemain = new Pemain(1, "Wahyu");

        pemain.aturSkorTertinggi(9000);

        assertEquals(9000, pemain.getSkorTertinggi());
    }

    @Test
    void tesSkorTertinggiTidakBolehNegatif() {
        Pemain pemain = new Pemain(1, "Wahyu");

        assertThrows(
            IllegalArgumentException.class,
            () -> pemain.aturSkorTertinggi(-100)
        );
    }
}
