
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

    // PENGATUR PERPINDAHAN HALAMAN
    private static CardLayout pengaturTampilan;
    private static JPanel panelUtama;

    private static final String HALAMAN_COVER = "COVER";
    private static final String HALAMAN_LEVEL = "LEVEL";
    private static final String HALAMAN_GAME = "GAME";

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
            jendela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            jendela.setLocationRelativeTo(null);

            // PENGATUR HALAMAN
            pengaturTampilan = new CardLayout();
            panelUtama = new JPanel(pengaturTampilan);

            JPanel panelGame = new JPanel(
                    new BorderLayout(10, 10)
            );

            panelGame.setBackground(WARNA_BACKGROUND);

            // =====================================
            // HALAMAN COVER
            // =====================================

            JPanel panelCover = new JPanel(null);

            panelCover.setBackground(WARNA_BACKGROUND);
            panelCover.setPreferredSize(new Dimension(650, 650));

            ImageIcon gambarAsli = new ImageIcon(
                    NumberPuzzleGame.class.getResource(
                            "numberpuzzle_cover.png"
                    )
            );

            Image gambarCover = gambarAsli.getImage()
                    .getScaledInstance(
                            650,
                            650,
                            Image.SCALE_SMOOTH
                    );

            JLabel labelCover = new JLabel(
                    new ImageIcon(gambarCover)
            );

            labelCover.setBounds(0, 0, 650, 650);
            panelCover.add(labelCover);

            labelCover.setCursor(
                    new Cursor(Cursor.HAND_CURSOR)
            );

            labelCover.addMouseListener(
                    new java.awt.event.MouseAdapter() {

                @Override
                public void mouseClicked(
                        java.awt.event.MouseEvent e) {

                    int x = e.getX();
                    int y = e.getY();

                    if (x >= 210 && x <= 440
                            && y >= 385 && y <= 490) {

                        pengaturTampilan.show(
                                panelUtama,
                                HALAMAN_LEVEL
                        );
                    }
                }
            });

            // =====================================
            // HALAMAN PILIH LEVEL
            // =====================================

            JPanel panelLevel = new JPanel(
                    new GridLayout(6, 1, 10, 10)
            );

            panelLevel.setBackground(WARNA_BACKGROUND);

            panelLevel.setBorder(
                    BorderFactory.createEmptyBorder(
                            100, 80, 100, 80
                    )
            );

            JLabel judulLevel = new JLabel(
                    "PILIH LEVEL PERMAINAN",
                    SwingConstants.CENTER
            );

            judulLevel.setFont(
                    new Font("Arial", Font.BOLD, 25)
            );

            judulLevel.setForeground(WARNA_TEKST);

            JRadioButton levelMudah =
                    new JRadioButton("MUDAH");

            JRadioButton levelSedang =
                    new JRadioButton("SEDANG");

            JRadioButton levelSulit =
                    new JRadioButton("SULIT");

            levelMudah.setSelected(true);

            ButtonGroup grupLevel = new ButtonGroup();

            grupLevel.add(levelMudah);
            grupLevel.add(levelSedang);
            grupLevel.add(levelSulit);

            // DESAIN PILIHAN LEVEL
            JRadioButton[] daftarLevel = {
                levelMudah,
                levelSedang,
                levelSulit
            };

            for (JRadioButton pilihan : daftarLevel) {

                pilihan.setFont(
                        new Font("Arial", Font.BOLD, 18)
                );

                pilihan.setForeground(WARNA_TEKST);
                pilihan.setBackground(WARNA_PANEL);
                pilihan.setFocusPainted(false);

                pilihan.setHorizontalAlignment(
                        SwingConstants.CENTER
                );

                pilihan.setHorizontalTextPosition(
                        SwingConstants.CENTER
                );

                pilihan.setBorder(
                        BorderFactory.createEmptyBorder(
                                8, 10, 8, 10
                        )
                );

                pilihan.setPreferredSize(
                        new Dimension(220, 48)
                );

                pilihan.setOpaque(true);

                // EFEK WARNA SAAT LEVEL DIPILIH
                pilihan.addActionListener(e -> {

                    levelMudah.setBackground(WARNA_PANEL);
                    levelSedang.setBackground(WARNA_PANEL);
                    levelSulit.setBackground(WARNA_PANEL);

                    if (levelMudah.isSelected()) {

                        levelMudah.setBackground(
                                new Color(22, 163, 74)
                        );

                    } else if (levelSedang.isSelected()) {

                        levelSedang.setBackground(
                                WARNA_BIRU
                        );

                    } else if (levelSulit.isSelected()) {

                        levelSulit.setBackground(
                                new Color(220, 38, 38)
                        );
                    }
                });
            }

            // WARNA AWAL LEVEL MUDAH
            levelMudah.setBackground(
                    new Color(22, 163, 74)
            );

            // TOMBOL MULAI
            JButton tombolMulai =
                    new JButton("MULAI PERMAINAN");

            tombolMulai.setFont(
                    new Font("Arial", Font.BOLD, 18)
            );

            tombolMulai.setForeground(WARNA_TEKST);
            tombolMulai.setBackground(WARNA_UNGU);
            tombolMulai.setFocusPainted(false);

            // MASUKKAN KOMPONEN KE HALAMAN LEVEL
            panelLevel.add(judulLevel);
            panelLevel.add(levelMudah);
            panelLevel.add(levelSedang);
            panelLevel.add(levelSulit);
            panelLevel.add(tombolMulai);

            // MASUKKAN HALAMAN KE PANEL UTAMA
            panelUtama.add(panelCover, HALAMAN_COVER);
            panelUtama.add(panelLevel, HALAMAN_LEVEL);
            panelUtama.add(panelGame, HALAMAN_GAME);

            jendela.add(panelUtama);

            // =====================================
            // BAGIAN ATAS HALAMAN GAME
            // =====================================

            JLabel judul = new JLabel(
                    "NUMBER PUZZLE GAME",
                    SwingConstants.CENTER
            );

            judul.setFont(
                    new Font("Arial", Font.BOLD, 28)
            );

            judul.setForeground(WARNA_TEKST);

            judul.setBorder(
                    BorderFactory.createEmptyBorder(
                            20, 10, 10, 10
                    )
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

            panelGame.add(
                    panelAtas,
                    BorderLayout.NORTH
            );

            // =====================================
            // PAPAN PUZZLE
            // =====================================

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

            panelGame.add(
                    panelPapan,
                    BorderLayout.CENTER
            );

            // =====================================
            // PANEL TOMBOL
            // =====================================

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

            pilihanLevel.setFont(
                    new Font("Arial", Font.BOLD, 14)
            );

            pilihanLevel.setForeground(WARNA_TEKST);
            pilihanLevel.setBackground(WARNA_PANEL);

            pilihanLevel.setBorder(
                    BorderFactory.createEmptyBorder(
                            5, 5, 5, 5
                    )
            );

            pilihanLevel.addActionListener(e -> {

                String pilihan =
                        (String) pilihanLevel.getSelectedItem();

                if (pilihan == null) {
                    return;
                }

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

            JButton tombolAcak =
                    new JButton("Acak");

            JButton tombolUlang =
                    new JButton("Mulai Ulang");

            JButton tombolSimpan =
                    new JButton("Simpan");

            JButton tombolMuat =
                    new JButton("Muat");

            JButton tombolKembali =
                    new JButton("KEMBALI");

            // DESAIN TOMBOL
            JButton[] daftarTombol = {
                tombolAcak,
                tombolUlang,
                tombolSimpan,
                tombolMuat,
                tombolKembali
            };

            for (JButton tombolDesain : daftarTombol) {

                tombolDesain.setFont(
                        new Font("Arial", Font.BOLD, 14)
                );

                tombolDesain.setForeground(WARNA_TEKST);
                tombolDesain.setBackground(WARNA_BIRU);
                tombolDesain.setFocusPainted(false);
                tombolDesain.setBorderPainted(false);
                tombolDesain.setOpaque(true);
            }

            // =====================================
            // AKSI TOMBOL ACAK
            // =====================================

            tombolAcak.addActionListener(e -> {

                if (timer != null) {
                    timer.stop();
                }

                permainanBerakhir = false;

                papan.acakPapan(
                        levelAktif.getJumlahAngkaAcak()
                );

                skor = new Skor();

                pengatur = new PengaturPermainan(
                        papan,
                        skor
                );

                // TIMER DIATUR ULANG SEBELUM PAPAN DIPERBARUI
                mulaiTimer();
                perbaruiPapan();
            });

            // =====================================
            // AKSI TOMBOL MULAI ULANG
            // =====================================

            tombolUlang.addActionListener(e -> {

                if (timer != null) {
                    timer.stop();
                }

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

                // TIMER DIATUR ULANG SEBELUM PAPAN DIPERBARUI
                mulaiTimer();
                perbaruiPapan();
            });

            // =====================================
            // AKSI TOMBOL SIMPAN
            // =====================================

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

            // =====================================
            // AKSI TOMBOL MUAT
            // =====================================

            tombolMuat.addActionListener(e -> {
                muatPermainan();
            });

            // =====================================
            // AKSI TOMBOL KEMBALI
            // =====================================

            tombolKembali.addActionListener(e -> {

                // HENTIKAN TIMER PERMAINAN
                if (timer != null) {
                    timer.stop();
                    timer = null;
                }

                // TANDAI PERMAINAN SEBAGAI TIDAK AKTIF
                permainanBerakhir = true;

                // KEMBALI KE HALAMAN PILIH LEVEL
                pengaturTampilan.show(
                        panelUtama,
                        HALAMAN_LEVEL
                );
            });

            // =====================================
            // LABEL LANGKAH DAN SKOR
            // =====================================

            labelLangkah = new JLabel(
                    "Jumlah langkah: 0"
            );

            labelSkor = new JLabel(
                    "Skor: 10000"
            );

            labelSkor.setFont(
                    new Font("Arial", Font.BOLD, 16)
            );

            labelSkor.setForeground(WARNA_BIRU);

            labelLangkah.setFont(
                    new Font("Arial", Font.BOLD, 16)
            );

            labelLangkah.setForeground(WARNA_TEKST);

            // PANEL AKSI
            JPanel panelAksi = new JPanel(
                    new GridLayout(1, 5, 8, 0)
            );

            panelAksi.setBackground(WARNA_PANEL);

            panelAksi.add(tombolAcak);
            panelAksi.add(tombolUlang);
            panelAksi.add(tombolSimpan);
            panelAksi.add(tombolMuat);
            panelAksi.add(tombolKembali);

            // PANEL INFORMASI
            JPanel panelInformasi = new JPanel(
                    new FlowLayout(
                            FlowLayout.CENTER,
                            20,
                            5
                    )
            );

            panelInformasi.setBackground(WARNA_PANEL);

            panelInformasi.add(labelLangkah);
            panelInformasi.add(labelSkor);

            // SUSUN PANEL
            panelTombol.add(
                    panelInformasi,
                    BorderLayout.NORTH
            );

            panelTombol.add(
                    panelAksi,
                    BorderLayout.SOUTH
            );

            panelGame.add(
                    panelTombol,
                    BorderLayout.SOUTH
            );

            // =====================================
            // AKSI TOMBOL MULAI PERMAINAN
            // =====================================

            tombolMulai.addActionListener(e -> {

                // MENENTUKAN LEVEL YANG DIPILIH
                if (levelMudah.isSelected()) {

                    levelAktif = LevelKesulitan.mudah();

                } else if (levelSedang.isSelected()) {

                    levelAktif = LevelKesulitan.sedang();

                } else if (levelSulit.isSelected()) {

                    levelAktif = LevelKesulitan.sulit();
                }

                // HENTIKAN TIMER LAMA
                if (timer != null) {
                    timer.stop();
                }

                // RESET STATUS PERMAINAN
                permainanBerakhir = false;

                // MEMBUAT PAPAN BARU
                papan = new PapanPuzzle();

                papan.acakPapan(
                        levelAktif.getJumlahAngkaAcak()
                );

                // MEMBUAT SKOR BARU
                skor = new Skor();

                // MEMBUAT PENGATUR PERMAINAN BARU
                pengatur = new PengaturPermainan(
                        papan,
                        skor
                );

                // MEMPERBARUI COMBO BOX LEVEL
                pilihanLevel.setSelectedItem(
                        levelAktif.getNamaLevel()
                );

                // PENTING:
                // MULAI TIMER TERLEBIH DAHULU AGAR SISA WAKTU
                // DIATUR ULANG SESUAI LEVEL YANG DIPILIH.
                mulaiTimer();

                // BARU MEMPERBARUI PAPAN
                perbaruiPapan();

                // MASUK KE HALAMAN GAME
                pengaturTampilan.show(
                        panelUtama,
                        HALAMAN_GAME
                );
            });

            // TAMPILKAN HALAMAN COVER
            pengaturTampilan.show(
                    panelUtama,
                    HALAMAN_COVER
            );

            jendela.setVisible(true);
        });
    }

    // =====================================
    // MENGHITUNG WAKTU BERMAIN
    // =====================================

    private static int hitungWaktuBermain() {

        int waktuBermain =
                levelAktif.getBatasWaktuDetik() - sisaWaktu;

        return Math.max(
                0,
                Math.min(
                        levelAktif.getBatasWaktuDetik(),
                        waktuBermain
                )
        );
    }

    // =====================================
    // TIMER PERMAINAN BARU
    // =====================================

    private static void mulaiTimer() {

        if (timer != null) {
            timer.stop();
        }

        permainanBerakhir = false;

        // RESET WAKTU SESUAI LEVEL
        sisaWaktu = levelAktif.getBatasWaktuDetik();

        perbaruiLabelWaktu();

        timer = new Timer(1000, e -> {

            if (permainanBerakhir) {
                timer.stop();
                return;
            }

            sisaWaktu--;

            skor.aturWaktu(
                    hitungWaktuBermain()
            );

            skor.hitungSkor();

            labelSkor.setText(
                    "Skor: " + skor.getNilaiAkhir()
            );

            perbaruiLabelWaktu();

            if (sisaWaktu <= 0) {

                timer.stop();

                sisaWaktu = 0;

                permainanBerakhir = true;

                JOptionPane.showMessageDialog(
                        null,
                        "Waktu habis! Silakan mulai ulang permainan."
                );
            }
        });

        timer.start();
    }

    // =====================================
    // TIMER DARI PERMAINAN YANG DIMUAT
    // =====================================

    private static void mulaiTimerDenganSisaWaktu() {

        if (timer != null) {
            timer.stop();
        }

        if (sisaWaktu <= 0) {

            sisaWaktu = 0;
            permainanBerakhir = true;

            perbaruiLabelWaktu();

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
                    hitungWaktuBermain()
            );

            skor.hitungSkor();

            labelSkor.setText(
                    "Skor: " + skor.getNilaiAkhir()
            );

            perbaruiLabelWaktu();

            if (sisaWaktu <= 0) {

                timer.stop();

                sisaWaktu = 0;

                permainanBerakhir = true;

                JOptionPane.showMessageDialog(
                        null,
                        "Waktu habis! Silakan mulai ulang permainan."
                );
            }
        });

        timer.start();
    }

    // =====================================
    // MEMPERBARUI LABEL WAKTU
    // =====================================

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

    // =====================================
    // MEMPERBARUI PAPAN PUZZLE
    // =====================================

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
                hitungWaktuBermain()
        );

        skor.hitungSkor();

        labelSkor.setText(
                "Skor: " + skor.getNilaiAkhir()
        );
    }

    // =====================================
    // MENYIMPAN PERMAINAN
    // =====================================

    private static void simpanPermainan() {

        try {

            skor.aturWaktu(
                    hitungWaktuBermain()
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

    // =====================================
    // MEMUAT PERMAINAN
    // =====================================

    private static void muatPermainan() {

        try {

            String data = pengelolaSimpanan.muat(
                    FILE_SIMPANAN
            );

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
                timer = null;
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
