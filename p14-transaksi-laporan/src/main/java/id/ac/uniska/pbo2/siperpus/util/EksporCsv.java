package id.ac.uniska.pbo2.siperpus.util;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/** Utilitas untuk menulis data tabel ke file CSV (UTF-8, dipisah koma). */
public final class EksporCsv {

    private EksporCsv() {
        // kelas utilitas
    }

    /** Menulis header dan baris data ke file tujuan. */
    public static void tulis(Path tujuan, List<String> header, List<List<String>> baris)
            throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(tujuan, StandardCharsets.UTF_8)) {
            writer.write(gabungBaris(header));
            writer.newLine();
            for (List<String> satuBaris : baris) {
                writer.write(gabungBaris(satuBaris));
                writer.newLine();
            }
        }
    }

    /** Menggabungkan satu baris sel menjadi teks CSV. */
    public static String gabungBaris(List<String> sel) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < sel.size(); i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(escape(sel.get(i)));
        }
        return sb.toString();
    }

    /**
     * Mengamankan nilai sel sesuai standar CSV:
     * jika mengandung koma, tanda kutip ganda, atau baris baru,
     * nilai diapit kutip ganda dan kutip di dalamnya digandakan.
     */
    public static String escape(String nilai) {
        if (nilai == null) {
            return "";
        }
        boolean perluKutip = nilai.contains(",")
                || nilai.contains("\"")
                || nilai.contains("\n")
                || nilai.contains("\r");
        if (!perluKutip) {
            return nilai;
        }
        return "\"" + nilai.replace("\"", "\"\"") + "\"";
    }
}
