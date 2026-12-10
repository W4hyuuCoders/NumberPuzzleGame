
package model;

/**
 * Mengelola satu sesi permainan Number Puzzle Game.
 */
public class SesiPermainan implements DapatDisimpan {

    private Pemain pemain;
    private PapanPuzzle papan;
    private LevelKesulitan level;
    private Skor skor;
    private boolean sedangBerjalan;
    private boolean selesai;

    public SesiPermainan(Pemain pemain, LevelKesulitan level) {
        this.pemain = pemain;
        this.level = level;
        this.papan = new PapanPuzzle();
        this.skor = new Skor();
        this.sedangBerjalan = false;
        this.selesai = false;
    }

    public void mulai() {
        sedangBerjalan = true;
        selesai = false;
    }

    public void akhiri() {
        sedangBerjalan = false;
        selesai = true;

        skor.hitungSkor();
        pemain.perbaruiSkorTertinggi(skor.getNilaiAkhir());
    }

    public Pemain getPemain() {
        return pemain;
    }

    public PapanPuzzle getPapan() {
        return papan;
    }

    public LevelKesulitan getLevel() {
        return level;
    }

    public Skor getSkor() {
        return skor;
    }

    public boolean isSedangBerjalan() {
        return sedangBerjalan;
    }

    public boolean isSelesai() {
        return selesai;
    }
    
    @Override
    public String buatDataSimpan() {
    return pemain.getIdPemain() + ";"
            + pemain.getNamaPemain() + ";"
            + level.getNamaLevel() + ";"
            + skor.getJumlahLangkah() + ";"
            + skor.getWaktuDetik() + ";"
            + papan.buatDataSimpan();
    }

}

