
package model;

/**
 * Mengelola perhitungan skor permainan.
 */
public class Skor {

    private int jumlahLangkah;
    private int waktuDetik;
    private int nilaiAkhir;

    public Skor() {
        jumlahLangkah = 0;
        waktuDetik = 0;
        nilaiAkhir = 0;
    }

    public void tambahLangkah() {
        jumlahLangkah++;
    }

    public void aturWaktu(int waktuDetik) {
        if (waktuDetik < 0) {
            throw new IllegalArgumentException(
                "Waktu tidak boleh negatif."
            );
        }

        this.waktuDetik = waktuDetik;
    }

    public void hitungSkor() {
        nilaiAkhir = Math.max(
            0,
            10000 - (jumlahLangkah * 10) - (waktuDetik * 2)
        );
    }

    public int getJumlahLangkah() {
        return jumlahLangkah;
    }

    public int getWaktuDetik() {
        return waktuDetik;
    }

    public int getNilaiAkhir() {
        return nilaiAkhir;
    }
    
/**
 * Memulihkan data skor dari penyimpanan.
 */
public void muatData(int jumlahLangkah, int waktuDetik,
                     int nilaiAkhir) {

    if (jumlahLangkah < 0 || waktuDetik < 0
            || nilaiAkhir < 0) {
        throw new IllegalArgumentException(
            "Data skor tidak valid."
        );
    }

    this.jumlahLangkah = jumlahLangkah;
    this.waktuDetik = waktuDetik;
    this.nilaiAkhir = nilaiAkhir;
}

}
