
package model;

/**
 * Menyimpan data profil pemain Number Puzzle Game.
 */
public class Pemain {

    private int idPemain;
    private String namaPemain;
    private int skorTertinggi;

    public Pemain(int idPemain, String namaPemain) {
        this.idPemain = idPemain;
        this.namaPemain = namaPemain;
        this.skorTertinggi = 0;
    }

    public int getIdPemain() {
        return idPemain;
    }

    public String getNamaPemain() {
        return namaPemain;
    }

    public void setNamaPemain(String namaPemain) {
        this.namaPemain = namaPemain;
    }

    public int getSkorTertinggi() {
        return skorTertinggi;
    }

    public void perbaruiSkorTertinggi(int skor) {
        if (skor > skorTertinggi) {
            skorTertinggi = skor;
        }
    }
}
