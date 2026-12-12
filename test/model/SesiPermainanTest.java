
package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SesiPermainanTest {

    @Test
    void tesDataAwalSesi() {
        Pemain pemain = new Pemain(1, "Wahyu");
        LevelKesulitan level = LevelKesulitan.mudah();

        SesiPermainan sesi = new SesiPermainan(pemain, level);

        assertEquals(pemain, sesi.getPemain());
        assertEquals(level, sesi.getLevel());
        assertNotNull(sesi.getPapan());
        assertNotNull(sesi.getSkor());
    }

    @Test
    void tesStatusAwalSesi() {
        Pemain pemain = new Pemain(1, "Wahyu");

        SesiPermainan sesi = new SesiPermainan(
            pemain, LevelKesulitan.mudah()
        );

        assertFalse(sesi.isSedangBerjalan());
        assertFalse(sesi.isSelesai());
    }

    @Test
    void tesMulaiPermainan() {
        Pemain pemain = new Pemain(1, "Wahyu");

        SesiPermainan sesi = new SesiPermainan(
            pemain, LevelKesulitan.mudah()
        );

        sesi.mulai();

        assertTrue(sesi.isSedangBerjalan());
        assertFalse(sesi.isSelesai());
    }

    @Test
    void tesAkhiriPermainan() {
        Pemain pemain = new Pemain(1, "Wahyu");

        SesiPermainan sesi = new SesiPermainan(
            pemain, LevelKesulitan.mudah()
        );

        sesi.mulai();
        sesi.akhiri();

        assertFalse(sesi.isSedangBerjalan());
        assertTrue(sesi.isSelesai());
    }

    @Test
    void tesSkorDiperbaruiSaatPermainanBerakhir() {
        Pemain pemain = new Pemain(1, "Wahyu");

        SesiPermainan sesi = new SesiPermainan(
            pemain, LevelKesulitan.mudah()
        );

        sesi.getSkor().tambahLangkah();
        sesi.getSkor().aturWaktu(100);

        sesi.akhiri();

        assertEquals(9790, pemain.getSkorTertinggi());
    }

    @Test
    void tesPapanSesiBerisi16Elemen() {
        Pemain pemain = new Pemain(1, "Wahyu");

        SesiPermainan sesi = new SesiPermainan(
            pemain, LevelKesulitan.mudah()
        );

        assertEquals(16, sesi.getPapan().getElemen().size());
    }

    @Test
    void tesSkorAwalSesi() {
        Pemain pemain = new Pemain(1, "Wahyu");

        SesiPermainan sesi = new SesiPermainan(
            pemain, LevelKesulitan.mudah()
        );

        assertEquals(0, sesi.getSkor().getJumlahLangkah());
        assertEquals(0, sesi.getSkor().getWaktuDetik());
    }

    @Test
    void tesDataSimpanSesi() {
        Pemain pemain = new Pemain(1, "Wahyu");

        SesiPermainan sesi = new SesiPermainan(
            pemain, LevelKesulitan.mudah()
        );

        String data = sesi.buatDataSimpan();

        assertTrue(data.startsWith("1;Wahyu;"));
        assertTrue(data.contains(";0;0;"));
        assertTrue(data.endsWith(","));
    }
}
