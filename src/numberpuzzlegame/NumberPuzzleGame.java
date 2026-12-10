
package numberpuzzlegame;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

import model.PapanPuzzle;
import model.Skor;
import model.LevelKesulitan;
import model.PengelolaSimpanan;
import permainan.PengaturPermainan;

public class NumberPuzzleGame {

    private static JButton[] tombol = new JButton[16];

    private static JLabel labelLangkah;
    private static JLabel labelWaktu;

    private static JComboBox<String> pilihanLevel;

    private static PapanPuzzle papan;
    private static Skor skor;
    private static PengaturPermainan pengatur;
    private static LevelKesulitan levelAktif;

    private static Timer timer;
    private static int sisaWaktu;

    private static boolean permainanBerakhir = false;

    private static PengelolaSimpanan pengelolaSimpanan =
            new PengelolaSimpanan();

    private static final String FILE_SIMPANAN =
            "simpan_permainan.txt";

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            levelAktif = LevelKesulitan.mudah();

            papan = new PapanPuzzle();
            skor = new Skor();
            pengatur = new PengaturPermainan(papan, skor);

            papan.acakPapan(
                    levelAktif.getJumlahAngkaAcak()
            );

            JFrame jendela = new JFrame("Number Puzzle Game");

            jendela.setSize(500, 550);
            jendela.setDefaultCloseOperation(
                    JFrame.EXIT_ON_CLOSE
            );
            jendela.setLocationRelativeTo(null);
            jendela.setLayout(
                    new BorderLayout(10, 10)
            );

            // JUDUL DAN TIMER
            JLabel judul = new JLabel(
                    "NUMBER PUZZLE GAME",
                    SwingConstants.CENTER
            );

            judul.setFont(
                    new Font("Arial", Font.BOLD, 24)
            );

            labelWaktu = new JLabel(
                    "Waktu: 00:00",
                    SwingConstants.CENTER
            );

            labelWaktu.setFont(
                    new Font("Arial", Font.BOLD, 18)
            );

            JPanel panelAtas = new JPanel(
                    new GridLayout(2, 1)
            );

            panelAtas.add(judul);
            panelAtas.add(labelWaktu);

            jendela.add(
                    panelAtas,
                    BorderLayout.NORTH
            );

            // PAPAN PUZZLE
            JPanel panelPapan = new JPanel(
                    new GridLayout(4, 4, 5, 5)
            );

            panelPapan.setBorder(
                    BorderFactory.createEmptyBorder(
                            15, 15, 15, 15
                    )
            );

            for (int i = 0; i < 16; i++) {

                final int posisi = i;

                tombol[i] = new JButton();

                tombol[i].setFont(
                        new Font("Arial", Font.BOLD, 28)
                );

                tombol[i].addActionListener(e -> {

                    if (permainanBerakhir) {
                        return;
                    }

                    int baris = posisi / 4;
                    int kolom = posisi % 4;

                    if (pengatur.pindahkan(baris, kolom)) {

                        perbaruiPapan();

                        if (pengatur.periksaKemenangan()) {

                            permainanBerakhir = true;

                            if (timer != null) {
                                timer.stop();
                            }

                            JOptionPane.showMessageDialog(
                                    jendela,
                                    "Selamat! Puzzle berhasil diselesaikan!"
                            );
                        }
                    }
                });

                panelPapan.add(tombol[i]);
            }

            jendela.add(
                    panelPapan,
                    BorderLayout.CENTER
            );

            // PANEL TOMBOL
            JPanel panelTombol = new JPanel();

            pilihanLevel = new JComboBox<>(
                    new String[]{
                        "Mudah",
                        "Sedang",
                        "Sulit"
                    }
            );

            pilihanLevel.addActionListener(e -> {

                String pilihan =
                        (String) pilihanLevel.getSelectedItem();

                switch (pilihan) {

                    case "Mudah":
                        levelAktif = LevelKesulitan.mudah();
                        break;

                    case "Sedang":
                        levelAktif = LevelKesulitan.sedang();
                        break;

                    case "Sulit":
                        levelAktif = LevelKesulitan.sulit();
                        break;
                }
            });

            JButton tombolAcak = new JButton("Acak");

            JButton tombolUlang =
                    new JButton("Mulai Ulang");

            JButton tombolSimpan =
                    new JButton("Simpan");

            JButton tombolMuat =
                    new JButton("Muat");

            // AKSI TOMBOL ACAK
            tombolAcak.addActionListener(e -> {

                permainanBerakhir = false;

                papan.acakPapan(
                        levelAktif.getJumlahAngkaAcak()
                );

                skor = new Skor();

                pengatur = new PengaturPermainan(
                        papan,
                        skor
                );

                mulaiTimer();
                perbaruiPapan();
            });

            // AKSI TOMBOL MULAI ULANG
            tombolUlang.addActionListener(e -> {

                permainanBerakhir = false;

                papan = new PapanPuzzle();

                papan.acakPapan(
                        levelAktif.getJumlahAngkaAcak()
                );

                skor = new Skor();

                pengatur = new PengaturPermainan(
                        papan,
                        skor
                );

                mulaiTimer();
                perbaruiPapan();
            });

            // AKSI TOMBOL SIMPAN
            tombolSimpan.addActionListener(e -> {

                if (!permainanBerakhir) {
                    simpanPermainan();
                } else {
                    JOptionPane.showMessageDialog(
                            jendela,
                            "Permainan sudah berakhir."
                    );
                }
            });

            // AKSI TOMBOL MUAT
            tombolMuat.addActionListener(e -> {
                muatPermainan();
            });

            labelLangkah = new JLabel(
                    "Jumlah langkah: 0"
            );

            panelTombol.add(pilihanLevel);
            panelTombol.add(tombolAcak);
            panelTombol.add(tombolUlang);
            panelTombol.add(tombolSimpan);
            panelTombol.add(tombolMuat);
            panelTombol.add(labelLangkah);

            jendela.add(
                    panelTombol,
                    BorderLayout.SOUTH
            );

            // MULAI PERMAINAN
            perbaruiPapan();
            mulaiTimer();

            jendela.setVisible(true);
        });
    }

    // TIMER PERMAINAN
    private static void mulaiTimer() {

        if (timer != null) {
            timer.stop();
        }

        permainanBerakhir = false;

        sisaWaktu =
                levelAktif.getBatasWaktuDetik();

        perbaruiLabelWaktu();

        timer = new Timer(1000, e -> {

            if (permainanBerakhir) {
                timer.stop();
                return;
            }

            sisaWaktu--;

            skor.aturWaktu(
                    levelAktif.getBatasWaktuDetik()
                    - sisaWaktu
            );

            perbaruiLabelWaktu();

            if (sisaWaktu <= 0) {

                timer.stop();

                permainanBerakhir = true;

                JOptionPane.showMessageDialog(
                        null,
                        "Waktu habis! Silakan mulai ulang permainan."
                );
            }
        });

        timer.start();
    }

    // TIMER DARI SISA WAKTU YANG DIMUAT
    private static void mulaiTimerDenganSisaWaktu() {

        if (timer != null) {
            timer.stop();
        }

        if (sisaWaktu <= 0) {

            permainanBerakhir = true;

            JOptionPane.showMessageDialog(
                    null,
                    "Waktu permainan sudah habis."
            );

            return;
        }

        permainanBerakhir = false;

        perbaruiLabelWaktu();

        timer = new Timer(1000, e -> {

            if (permainanBerakhir) {
                timer.stop();
                return;
            }

            sisaWaktu--;

            skor.aturWaktu(
                    levelAktif.getBatasWaktuDetik()
                    - sisaWaktu
            );

            perbaruiLabelWaktu();

            if (sisaWaktu <= 0) {

                timer.stop();

                permainanBerakhir = true;

                JOptionPane.showMessageDialog(
                        null,
                        "Waktu habis! Silakan mulai ulang permainan."
                );
            }
        });

        timer.start();
    }

    // MEMPERBARUI TAMPILAN WAKTU
    private static void perbaruiLabelWaktu() {

        int menit = sisaWaktu / 60;
        int detik = sisaWaktu % 60;

        labelWaktu.setText(
                String.format(
                        "Waktu: %02d:%02d",
                        menit,
                        detik
                )
        );
    }

    // MEMPERBARUI PAPAN PUZZLE
    private static void perbaruiPapan() {

        for (int i = 0; i < 16; i++) {

            int baris = i / 4;
            int kolom = i % 4;

            int nilai = papan.getElemen(
                    baris,
                    kolom
            ).getNilai();

            if (nilai == 0) {
                tombol[i].setText("");
            } else {
                tombol[i].setText(
                        String.valueOf(nilai)
                );
            }
        }

        labelLangkah.setText(
                "Jumlah langkah: "
                + skor.getJumlahLangkah()
        );
    }

    // MENYIMPAN PERMAINAN
    private static void simpanPermainan() {

        try {

            skor.aturWaktu(
                    levelAktif.getBatasWaktuDetik()
                    - sisaWaktu
            );

            String data =
                    levelAktif.getNamaLevel() + ";"
                    + sisaWaktu + ";"
                    + skor.getJumlahLangkah() + ";"
                    + skor.getWaktuDetik() + ";"
                    + papan.buatDataSimpan();

            pengelolaSimpanan.simpan(
                    data,
                    FILE_SIMPANAN
            );

            JOptionPane.showMessageDialog(
                    null,
                    "Permainan berhasil disimpan!"
            );

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Gagal menyimpan permainan: "
                    + e.getMessage()
            );
        }
    }

    // MEMUAT PERMAINAN
    private static void muatPermainan() {

        try {

            String data =
                    pengelolaSimpanan.muat(FILE_SIMPANAN);

            String[] bagian = data.split(";", 5);

            if (bagian.length != 5) {
                throw new IllegalArgumentException(
                        "Format data simpanan tidak valid."
                );
            }

            LevelKesulitan levelBaru;

            switch (bagian[0]) {

                case "Mudah":
                    levelBaru = LevelKesulitan.mudah();
                    break;

                case "Sedang":
                    levelBaru = LevelKesulitan.sedang();
                    break;

                case "Sulit":
                    levelBaru = LevelKesulitan.sulit();
                    break;

                default:
                    throw new IllegalArgumentException(
                            "Level permainan tidak dikenal."
                    );
            }

            int waktuBaru =
                    Integer.parseInt(bagian[1]);

            int langkahBaru =
                    Integer.parseInt(bagian[2]);

            int waktuBermain =
                    Integer.parseInt(bagian[3]);

            if (waktuBaru < 0
                    || waktuBaru > levelBaru.getBatasWaktuDetik()) {

                throw new IllegalArgumentException(
                        "Sisa waktu tidak valid."
                );
            }

            if (waktuBermain < 0) {
                throw new IllegalArgumentException(
                        "Waktu bermain tidak valid."
                );
            }

            // MEMBUAT PAPAN BARU DARI DATA SIMPANAN
            PapanPuzzle papanBaru = new PapanPuzzle();

            papanBaru.muatDataSimpan(bagian[4]);

            // MEMULIHKAN SKOR
            Skor skorBaru = new Skor();

            skorBaru.muatData(
                    langkahBaru,
                    waktuBermain,
                    0
            );

            // MENGHENTIKAN TIMER LAMA
            if (timer != null) {
                timer.stop();
            }

            // MENGGANTI DATA PERMAINAN
            levelAktif = levelBaru;

            papan = papanBaru;

            skor = skorBaru;

            pengatur = new PengaturPermainan(
                    papan,
                    skor
            );

            sisaWaktu = waktuBaru;

            permainanBerakhir = false;

            // MEMPERBARUI LEVEL PADA COMBO BOX
            pilihanLevel.setSelectedItem(
                    levelAktif.getNamaLevel()
            );

            // MEMPERBARUI TAMPILAN
            perbaruiPapan();

            perbaruiLabelWaktu();

            // MELANJUTKAN TIMER
            mulaiTimerDenganSisaWaktu();

            JOptionPane.showMessageDialog(
                    null,
                    "Permainan berhasil dimuat!"
            );

        } catch (IOException | IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Gagal memuat permainan: "
                    + e.getMessage()
            );
        }
    }
}
