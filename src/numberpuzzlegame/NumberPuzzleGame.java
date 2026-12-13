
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
        // TEMA WARNA NUMBER PUZZLE GAME
    private static final Color WARNA_BACKGROUND =
            new Color(15, 23, 42);

    private static final Color WARNA_PANEL =
            new Color(30, 41, 59);

    private static final Color WARNA_UNGU =
            new Color(124, 58, 237);

    private static final Color WARNA_BIRU =
            new Color(59, 130, 246);

    private static final Color WARNA_TEKST =
            new Color(241, 245, 249);

    private static final Color WARNA_KOSONG =
            new Color(51, 65, 85);

    private static JButton[] tombol = new JButton[16];

    private static JLabel labelLangkah;
    private static JLabel labelWaktu;
    private static JLabel labelSkor;
    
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

            jendela.setSize(650, 700);
            jendela.getContentPane().setBackground(WARNA_BACKGROUND);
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
        new Font("Arial", Font.BOLD, 28)
            );
            judul.setForeground(WARNA_TEKST);
            judul.setBorder(
                    BorderFactory.createEmptyBorder(20, 10, 10, 10)
            );

            labelWaktu = new JLabel(
                    "Waktu: 00:00",
                    SwingConstants.CENTER
            );

            labelWaktu.setFont(
        new Font("Arial", Font.BOLD, 20)
            );
            labelWaktu.setForeground(WARNA_BIRU);

            JPanel panelAtas = new JPanel(
                    new GridLayout(2, 1)
            );

            panelAtas.setBackground(WARNA_BACKGROUND);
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

            panelPapan.setBackground(WARNA_BACKGROUND);
            panelPapan.setBorder(
                    BorderFactory.createEmptyBorder(
                            15, 15, 15, 15
                    )
            );

            for (int i = 0; i < 16; i++) {

                final int posisi = i;

                tombol[i] = new JButton();

                tombol[i].setFont(
                        new Font("Arial", Font.BOLD, 30)
                );

                tombol[i].setForeground(WARNA_TEKST);
                tombol[i].setBackground(WARNA_UNGU);
                tombol[i].setFocusPainted(false);
                tombol[i].setBorderPainted(false);
                tombol[i].setOpaque(true);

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
            JPanel panelTombol = new JPanel(
        new BorderLayout(5, 5)
        );

        panelTombol.setBackground(WARNA_PANEL);
            pilihanLevel = new JComboBox<>(
                    new String[]{
                        "Mudah",
                        "Sedang",
                        "Sulit"
                    }
            );
            // DESAIN PILIHAN LEVEL
                pilihanLevel.setFont(
                        new Font("Arial", Font.BOLD, 14)
                );

                pilihanLevel.setForeground(WARNA_TEKST);
                pilihanLevel.setBackground(WARNA_PANEL);
                pilihanLevel.setBorder(
                        BorderFactory.createEmptyBorder(5, 5, 5, 5)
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

                    // Mengatur ulang waktu sesuai level yang dipilih
                    mulaiTimer();
                });
            JButton tombolAcak = new JButton("Acak");

            JButton tombolUlang =
                    new JButton("Mulai Ulang");

            JButton tombolSimpan =
                    new JButton("Simpan");

            JButton tombolMuat =
                    new JButton("Muat");
            // DESAIN TOMBOL MODERN
            JButton[] daftarTombol = {
                tombolAcak,
                tombolUlang,
                tombolSimpan,
                tombolMuat
            };

            for (JButton tombol : daftarTombol) {
                tombol.setFont(new Font("Arial", Font.BOLD, 14));
                tombol.setForeground(WARNA_TEKST);
                tombol.setBackground(WARNA_BIRU);
                tombol.setFocusPainted(false);
                tombol.setBorderPainted(false);
                tombol.setOpaque(true);
            }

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
            labelSkor = new JLabel("Skor: 10000");

        labelSkor.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        labelSkor.setForeground(WARNA_BIRU);
            labelLangkah.setFont(
        new Font("Arial", Font.BOLD, 16)
            );
            labelLangkah.setForeground(WARNA_TEKST);
            // PANEL TOMBOL
            JPanel panelAksi = new JPanel(
            new GridLayout(1, 5, 5, 0)
        );

            panelAksi.setBackground(WARNA_PANEL);

            panelAksi.add(pilihanLevel);
            panelAksi.add(tombolAcak);
            panelAksi.add(tombolUlang);
            panelAksi.add(tombolSimpan);
            panelAksi.add(tombolMuat);

            // PANEL INFORMASI
            JPanel panelInformasi = new JPanel(
                    new FlowLayout(FlowLayout.CENTER, 20, 5)
            );

            panelInformasi.setBackground(WARNA_PANEL);

            panelInformasi.add(labelLangkah);
            panelInformasi.add(labelSkor);

            // SUSUN PANEL
            panelTombol.add(panelInformasi, BorderLayout.NORTH);
            panelTombol.add(panelAksi, BorderLayout.SOUTH);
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

        skor.hitungSkor();

        labelSkor.setText(
                "Skor: " + skor.getNilaiAkhir()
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
                tombol[i].setBackground(WARNA_KOSONG);
            } else {
                tombol[i].setText(
                        String.valueOf(nilai)
                );
                tombol[i].setBackground(WARNA_UNGU);
            }
        }

        labelLangkah.setText(
                "Jumlah langkah: "
                + skor.getJumlahLangkah()
        );
        skor.aturWaktu(
        levelAktif.getBatasWaktuDetik() - sisaWaktu
        );

        skor.hitungSkor();

        labelSkor.setText(
                "Skor: " + skor.getNilaiAkhir()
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
