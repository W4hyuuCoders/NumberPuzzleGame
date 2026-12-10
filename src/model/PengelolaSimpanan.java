
package model;

import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

/**
 * Mengelola penyimpanan dan pembacaan data permainan.
 */
public class PengelolaSimpanan {

    public void simpan(String data, String namaFile)
            throws IOException {

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(namaFile))) {

            writer.write(data);
        }
    }

    public String muat(String namaFile)
            throws IOException {

        StringBuilder data = new StringBuilder();

        try (BufferedReader reader =
                new BufferedReader(new FileReader(namaFile))) {

            String baris;

            while ((baris = reader.readLine()) != null) {
                data.append(baris);
            }
        }

        return data.toString();
    }
}
