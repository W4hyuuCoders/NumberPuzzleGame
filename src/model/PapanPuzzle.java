
package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Mengelola susunan elemen pada papan permainan 15-puzzle.
 */
public class PapanPuzzle implements DapatDisimpan {

    private final int ukuran = 4;
    private List<ElemenPapan> elemen;

    public PapanPuzzle() {
        elemen = new ArrayList<>();
        inisialisasi();
    }

    private void inisialisasi() {
        elemen.clear();

        int nilai = 1;

        for (int baris = 0; baris < ukuran; baris++) {
            for (int kolom = 0; kolom < ukuran; kolom++) {

                if (nilai <= 15) {
                    elemen.add(
                        new KotakAngka(baris, kolom, nilai)
                    );
                    nilai++;
                } else {
                    elemen.add(
                        new KotakKosong(baris, kolom)
                    );
                }
            }
        }
    }

    public int getUkuran() {
        return ukuran;
    }

    public List<ElemenPapan> getElemen() {
        return Collections.unmodifiableList(elemen);
    }

    public ElemenPapan getElemen(int baris, int kolom) {
        if (baris < 0 || baris >= ukuran
                || kolom < 0 || kolom >= ukuran) {
            throw new IndexOutOfBoundsException(
                "Posisi berada di luar papan."
            );
        }

        return elemen.get(baris * ukuran + kolom);
    }
    @Override
    public String buatDataSimpan() {
    StringBuilder data = new StringBuilder();

    for (ElemenPapan item : elemen) {
        data.append(item.getNilai()).append(",");
    }

    return data.toString();
    }
    
/**
 * Memulihkan susunan papan dari data simpanan.
 */
public void muatDataSimpan(String data) {
    String[] nilai = data.split(",");

    if (nilai.length != 16) {
        throw new IllegalArgumentException(
            "Data papan tidak valid."
        );
    }

    List<ElemenPapan> papanBaru = new ArrayList<>();
    boolean[] sudahAda = new boolean[16];

    for (int i = 0; i < nilai.length; i++) {
        int angka = Integer.parseInt(nilai[i]);

        if (angka < 0 || angka > 15 || sudahAda[angka]) {
            throw new IllegalArgumentException(
                "Susunan angka papan tidak valid."
            );
        }

        sudahAda[angka] = true;

        int baris = i / ukuran;
        int kolom = i % ukuran;

        if (angka == 0) {
            papanBaru.add(new KotakKosong(baris, kolom));
        } else {
            papanBaru.add(
                new KotakAngka(baris, kolom, angka)
            );
        }
    }

    elemen.clear();
    elemen.addAll(papanBaru);
}

    
/**
 * Mengacak papan melalui gerakan legal.
 */
    public void acakPapan(int jumlahGerakan) {
    if (jumlahGerakan < 1) {
        throw new IllegalArgumentException(
            "Jumlah gerakan harus lebih dari nol."
        );
    }

    inisialisasi();

    Random random = new Random();

    for (int i = 0; i < jumlahGerakan; i++) {
        int posisiKosong = -1;

        for (int j = 0; j < elemen.size(); j++) {
            if (elemen.get(j).adalahKosong()) {
                posisiKosong = j;
                break;
            }
        }

        int barisKosong = posisiKosong / ukuran;
        int kolomKosong = posisiKosong % ukuran;

        int[][] arah = {
            {-1, 0}, {1, 0}, {0, -1}, {0, 1}
        };

        List<Integer> kandidat = new ArrayList<>();

        for (int[] langkah : arah) {
            int barisBaru = barisKosong + langkah[0];
            int kolomBaru = kolomKosong + langkah[1];

            if (barisBaru >= 0 && barisBaru < ukuran
                    && kolomBaru >= 0 && kolomBaru < ukuran) {
                kandidat.add(barisBaru * ukuran + kolomBaru);
            }
        }

        int posisiTujuan = kandidat.get(
            random.nextInt(kandidat.size())
        );

        Collections.swap(elemen, posisiKosong, posisiTujuan);

        for (int j = 0; j < elemen.size(); j++) {
            int baris = j / ukuran;
            int kolom = j % ukuran;
            elemen.get(j).aturPosisi(baris, kolom);
        }
    }
    }

/**
 * Menukar posisi dua elemen pada papan.
 */
    public void tukarElemen(int posisi1, int posisi2) {
    Collections.swap(elemen, posisi1, posisi2);

    for (int i = 0; i < elemen.size(); i++) {
        elemen.get(i).aturPosisi(i / ukuran, i % ukuran);
    }
}   

}
