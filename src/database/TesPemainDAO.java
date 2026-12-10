
package database;

import model.Pemain;

public class TesPemainDAO {

    public static void main(String[] args) {

        PemainDAO dao = new PemainDAO();

        // Menguji pembaruan skor tertinggi
        boolean berhasil = dao.perbaruiSkor(1, 500);

        if (berhasil) {
            System.out.println("Skor berhasil diperbarui!");

            // Memeriksa hasil pembaruan
            Pemain pemain = dao.cariBerdasarkanId(1);

            if (pemain != null) {
                System.out.println("Nama: " + pemain.getNamaPemain());
                System.out.println("Skor tertinggi: " + pemain.getSkorTertinggi());
            }

        } else {
            System.out.println("Gagal memperbarui skor!");
        }
    }
}
