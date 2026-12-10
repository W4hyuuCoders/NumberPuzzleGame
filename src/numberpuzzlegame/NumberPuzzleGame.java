
package numberpuzzlegame;

import javax.swing.*;
import java.awt.*;
import model.PapanPuzzle;
import model.Skor;
import permainan.PengaturPermainan;
import model.LevelKesulitan;

public class NumberPuzzleGame {

    private static JButton[] tombol = new JButton[16];
    private static JLabel labelLangkah;
    private static PapanPuzzle papan;
    private static Skor skor;
    private static PengaturPermainan pengatur;
    private static LevelKesulitan levelAktif;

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

            JLabel judul = new JLabel(
                    "NUMBER PUZZLE GAME",
                    SwingConstants.CENTER
            );
            judul.setFont(new Font("Arial", Font.BOLD, 24));
            jendela.add(judul, BorderLayout.NORTH);

            JPanel panelPapan = new JPanel(new GridLayout(4, 4, 5, 5));
            panelPapan.setBorder(
                    BorderFactory.createEmptyBorder(15, 15, 15, 15)
            );

            for (int i = 0; i < 16; i++) {

                final int posisi = i;

                tombol[i] = new JButton();
                tombol[i].setFont(new Font("Arial", Font.BOLD, 28));

                tombol[i].addActionListener(e -> {

                    int baris = posisi / 4;
                    int kolom = posisi % 4;

                    if (pengatur.pindahkan(baris, kolom)) {
                        perbaruiPapan();

                        if (pengatur.periksaKemenangan()) {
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
            JPanel panelTombol = new JPanel();
            JComboBox<String> pilihanLevel = new JComboBox<>(
        new String[]{"Mudah", "Sedang", "Sulit"}
);

            pilihanLevel.addActionListener(e -> {
                String pilihan = (String) pilihanLevel.getSelectedItem();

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
            
            tombolUlang.addActionListener(e -> {
            papan = new PapanPuzzle();

            papan.acakPapan(levelAktif.getJumlahAngkaAcak());

            skor = new Skor();
            pengatur = new PengaturPermainan(papan, skor);

            perbaruiPapan();
        });
            tombolAcak.addActionListener(e -> {
            papan.acakPapan(levelAktif.getJumlahAngkaAcak());

            skor = new Skor();
            pengatur = new PengaturPermainan(papan, skor);

            perbaruiPapan();
        });
                    panelTombol.add(tombolAcak);
            panelTombol.add(tombolUlang);

            jendela.add(panelTombol, BorderLayout.SOUTH);

            labelLangkah = new JLabel("Jumlah langkah: 0");
            panelTombol.add(pilihanLevel);
            panelTombol.add(tombolAcak);
            panelTombol.add(tombolUlang);
            panelTombol.add(labelLangkah);

            jendela.add(panelTombol, BorderLayout.SOUTH);
            perbaruiPapan();

            jendela.setVisible(true);
        });
    }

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
