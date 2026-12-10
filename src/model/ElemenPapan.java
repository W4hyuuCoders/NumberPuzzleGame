
package model;

/**
 * Abstract class dasar untuk setiap elemen pada papan puzzle.
 */
public abstract class ElemenPapan {

    protected int baris;
    protected int kolom;

    public ElemenPapan(int baris, int kolom) {
        this.baris = baris;
        this.kolom = kolom;
    }

    public int getBaris() {
        return baris;
    }

    public int getKolom() {
        return kolom;
    }

    public void aturPosisi(int baris, int kolom) {
        this.baris = baris;
        this.kolom = kolom;
    }

    public abstract int getNilai();

    public abstract boolean adalahKosong();
}
