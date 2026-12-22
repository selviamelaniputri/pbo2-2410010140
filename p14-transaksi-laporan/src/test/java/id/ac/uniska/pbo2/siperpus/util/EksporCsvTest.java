package id.ac.uniska.pbo2.siperpus.util;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class EksporCsvTest {

    @TempDir
    Path tempDir;

    @Test
    void escapeBiasaDanNull() {
        assertEquals("", EksporCsv.escape(null));
        assertEquals("Java", EksporCsv.escape("Java"));
    }

    @Test
    void escapeKomaDanKutip() {
        assertEquals("\"Buku, Lama\"", EksporCsv.escape("Buku, Lama"));
        assertEquals("\"Judul \"\"Baru\"\"\"", EksporCsv.escape("Judul \"Baru\""));
    }

    @Test
    void tulisDanBacaKembali() throws IOException {
        Path file = tempDir.resolve("laporan.csv");
        List<String> header = List.of("Kode", "Judul", "Denda");
        List<List<String>> data = List.of(
                List.of("BD-001", "Basis Data, Edisi 2", "0"),
                List.of("PBO-001", "Java \"Modern\"", "5000")
        );

        EksporCsv.tulis(file, header, data);
        List<String> isi = Files.readAllLines(file, StandardCharsets.UTF_8);

        assertEquals(3, isi.size());
        assertEquals("Kode,Judul,Denda", isi.get(0));
        assertEquals("BD-001,\"Basis Data, Edisi 2\",0", isi.get(1));
        assertEquals("PBO-001,\"Java \"\"Modern\"\"\",5000", isi.get(2));
    }
}
