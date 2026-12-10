
package model;

/**
 * Merepresentasikan kotak kosong pada papan puzzle.
 */
public class KotakKosong extends ElemenPapan {

    public KotakKosong(int baris, int kolom) {
        super(baris, kolom);
    }

    @Override
    public int getNilai() {
        return 0;
    }

    @Override
    public boolean adalahKosong() {
        return true;
    }
}
