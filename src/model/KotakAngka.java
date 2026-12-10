
package model;

/**
 * Merepresentasikan kotak yang berisi angka pada puzzle.
 */
public class KotakAngka extends ElemenPapan {

    private int nilai;

    public KotakAngka(int baris, int kolom, int nilai) {
        super(baris, kolom);

        if (nilai < 1 || nilai > 15) {
            throw new IllegalArgumentException(
                "Nilai kotak harus antara 1 sampai 15."
            );
        }

        this.nilai = nilai;
    }

    @Override
    public int getNilai() {
        return nilai;
    }

    @Override
    public boolean adalahKosong() {
        return false;
    }
}
