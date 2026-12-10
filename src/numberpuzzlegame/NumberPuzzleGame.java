
package numberpuzzlegame;

import javax.swing.*;
import java.awt.*;
import model.PapanPuzzle;
import model.Skor;
import model.LevelKesulitan;
import permainan.PengaturPermainan;

public class NumberPuzzleGame {

    private static JButton[] tombol = new JButton[16];
    private static JLabel labelLangkah;
    private static JLabel labelWaktu;

    private static PapanPuzzle papan;
    private static Skor skor;
    private static PengaturPermainan pengatur;
    private static LevelKesulitan levelAktif;

    private static Timer timer;
    private static int sisaWaktu;
    private static boolean permainanBerakhir = false;

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            levelAktif = LevelKesulitan.mudah();

            papan = new PapanPuzzle();
            skor = new Skor();
            pengatur = new PengaturPermainan(papan, skor);

            papan.acakPapan(levelAktif.getJumlahAngkaAcak());

            JFrame jendela = new JFrame("Number Puzzle Game");
            jendela.setSize(500, 550);
            jendela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            jendela.setLocationRelativeTo(null);
            jendela.setLayout(new BorderLayout(10, 10));

            // JUDUL DAN TIMER
            JLabel judul = new JLabel(
                    "NUMBER PUZZLE GAME",
                    SwingConstants.CENTER
            );
            judul.setFont(new Font("Arial", Font.BOLD, 24));

            labelWaktu = new JLabel(
                    "Waktu: 00:00",
                    SwingConstants.CENTER
            );
            labelWaktu.setFont(new Font("Arial", Font.BOLD, 18));

            JPanel panelAtas = new JPanel(new GridLayout(2, 1));
            panelAtas.add(judul);
            panelAtas.add(labelWaktu);

            jendela.add(panelAtas, BorderLayout.NORTH);

            // PAPAN PUZZLE
            JPanel panelPapan = new JPanel(
                    new GridLayout(4, 4, 5, 5)
            );

            panelPapan.setBorder(
                    BorderFactory.createEmptyBorder(15, 15, 15, 15)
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

            jendela.add(panelPapan, BorderLayout.CENTER);

            // PANEL TOMBOL
            JPanel panelTombol = new JPanel();

            JComboBox<String> pilihanLevel = new JComboBox<>(
                    new String[]{"Mudah", "Sedang", "Sulit"}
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
            JButton tombolUlang = new JButton("Mulai Ulang");

            tombolAcak.addActionListener(e -> {
                permainanBerakhir = false;
                papan.acakPapan(
                        levelAktif.getJumlahAngkaAcak()
                );

                skor = new Skor();
                pengatur = new PengaturPermainan(papan, skor);

                mulaiTimer();
                perbaruiPapan();
            });

            tombolUlang.addActionListener(e -> {
                permainanBerakhir = false;
                papan = new PapanPuzzle();

                papan.acakPapan(
                        levelAktif.getJumlahAngkaAcak()
                );

                skor = new Skor();
                pengatur = new PengaturPermainan(papan, skor);

                mulaiTimer();
                perbaruiPapan();
            });

            labelLangkah = new JLabel("Jumlah langkah: 0");

            panelTombol.add(pilihanLevel);
            panelTombol.add(tombolAcak);
            panelTombol.add(tombolUlang);
            panelTombol.add(labelLangkah);

            jendela.add(panelTombol, BorderLayout.SOUTH);

            // MULAI PERMAINAN
            perbaruiPapan();
            mulaiTimer();

            jendela.setVisible(true);
        });
    }

    // TIMER PERMAINAN
    private static void mulaiTimer() {

    // Hentikan timer sebelumnya jika tersedia
    if (timer != null) {
        timer.stop();
    }

    permainanBerakhir = false;

    sisaWaktu = levelAktif.getBatasWaktuDetik();

    perbaruiLabelWaktu();

    timer = new Timer(1000, e -> {

        if (permainanBerakhir) {
            timer.stop();
            return;
        }

        sisaWaktu--;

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
                String.format("Waktu: %02d:%02d", menit, detik)
        );
    }

    // MEMPERBARUI PAPAN PUZZLE
    private static void perbaruiPapan() {

        for (int i = 0; i < 16; i++) {

            int baris = i / 4;
            int kolom = i % 4;

            int nilai = papan.getElemen(baris, kolom).getNilai();

            if (nilai == 0) {
                tombol[i].setText("");
            } else {
                tombol[i].setText(String.valueOf(nilai));
            }
        }

        labelLangkah.setText(
                "Jumlah langkah: " + skor.getJumlahLangkah()
        );
    }
}
