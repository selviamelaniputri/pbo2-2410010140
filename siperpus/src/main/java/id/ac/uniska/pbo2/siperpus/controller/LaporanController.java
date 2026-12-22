package id.ac.uniska.pbo2.siperpus.controller;

import id.ac.uniska.pbo2.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.siperpus.dao.LaporanDao;
import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.model.RekapBuku;
import id.ac.uniska.pbo2.siperpus.model.StatusPeminjaman;
import id.ac.uniska.pbo2.siperpus.util.EksporCsv;
import id.ac.uniska.pbo2.siperpus.util.Format;
import id.ac.uniska.pbo2.siperpus.view.PanelLaporan;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

/** Menghubungkan PanelLaporan dengan LaporanDao dan utilitas EksporCsv. */
public class LaporanController {

    private final LaporanDao dao;
    private final PanelLaporan view;

    private List<BarisLaporan> dataPeminjaman = List.of();
    private List<RekapBuku> dataRekap = List.of();
    private LocalDate acuanTerakhir = LocalDate.now();

    public LaporanController(LaporanDao dao, PanelLaporan view) {
        this.dao = dao;
        this.view = view;

        LocalDate hariIni = LocalDate.now();
        view.setRentang(Format.tanggal(hariIni.withDayOfMonth(1)), Format.tanggal(hariIni));

        view.getTampilkanButton().addActionListener(e -> jalankan(this::muatLaporan));
        view.getEksporButton().addActionListener(e -> jalankan(this::eksporCsv));
    }

    public void segarkan() {
        jalankan(this::muatLaporan);
    }

    private void jalankan(Runnable aksi) {
        try {
            aksi.run();
        } catch (DataAksesException e) {
            String detail = e.getCause() == null ? "" : "\n\nDetail: " + e.getCause().getMessage();
            view.tampilkanKesalahan(e.getMessage() + detail);
        }
    }

    private void muatLaporan() {
        LocalDate dari = bacaTanggal(view.getDari(), "Tanggal awal");
        LocalDate sampai = bacaTanggal(view.getSampai(), "Tanggal akhir");
        if (dari == null || sampai == null) {
            return;
        }
        if (dari.isAfter(sampai)) {
            view.tampilkanPeringatan("Tanggal awal tidak boleh lebih besar dari tanggal akhir.");
            return;
        }

        StatusPeminjaman status = view.getStatusTerpilih();
        acuanTerakhir = LocalDate.now();

        dataPeminjaman = dao.peminjaman(dari, sampai, status, acuanTerakhir);
        dataRekap = dao.rekapBuku(dari, sampai);

        view.tampilkanPeminjaman(dataPeminjaman, acuanTerakhir);
        view.tampilkanRekap(dataRekap);
    }

    private void eksporCsv() {
        if (view.isTabPeminjamanAktif()) {
            eksporPeminjaman();
        } else {
            eksporRekap();
        }
    }

    private void eksporPeminjaman() {
        if (dataPeminjaman.isEmpty()) {
            view.tampilkanPeringatan("Tidak ada data peminjaman untuk diekspor.");
            return;
        }
        File file = view.pilihFileCsv("laporan_peminjaman.csv");
        if (file == null) {
            return;
        }
        List<String> header = List.of(
                "No", "NPM", "Nama", "Kode Buku", "Judul Buku",
                "Tgl Pinjam", "Jatuh Tempo", "Tgl Kembali", "Denda", "Status"
        );
        List<List<String>> baris = dataPeminjaman.stream()
                .map(b -> List.of(
                        String.valueOf(b.idPeminjaman()),
                        b.npm(),
                        b.namaAnggota(),
                        b.kodeBuku(),
                        b.judulBuku(),
                        Format.tanggal(b.tanggalPinjam()),
                        Format.tanggal(b.jatuhTempo()),
                        Format.tanggal(b.tanggalKembali()),
                        String.valueOf(b.denda()),
                        b.status(acuanTerakhir)
                ))
                .toList();

        simpanKeFile(file, header, baris);
    }

    private void eksporRekap() {
        if (dataRekap.isEmpty()) {
            view.tampilkanPeringatan("Tidak ada data rekap buku untuk diekspor.");
            return;
        }
        File file = view.pilihFileCsv("rekap_buku.csv");
        if (file == null) {
            return;
        }
        List<String> header = List.of("Kode Buku", "Judul Buku", "Jumlah Pinjam", "Total Denda");
        List<List<String>> baris = dataRekap.stream()
                .map(r -> List.of(
                        r.kode(),
                        r.judul(),
                        String.valueOf(r.jumlahPinjam()),
                        String.valueOf(r.totalDenda())
                ))
                .toList();

        simpanKeFile(file, header, baris);
    }

    private void simpanKeFile(File file, List<String> header, List<List<String>> baris) {
        try {
            EksporCsv.tulis(file.toPath(), header, baris);
            view.tampilkanInfo("Berhasil mengekspor " + baris.size() + " baris ke " + file.getName());
        } catch (IOException e) {
            view.tampilkanKesalahan("Gagal menyimpan file CSV: " + e.getMessage());
        }
    }

    private LocalDate bacaTanggal(String teks, String namaIsian) {
        try {
            return Format.parseTanggal(teks);
        } catch (DateTimeParseException e) {
            view.tampilkanPeringatan(namaIsian + " harus berformat dd/mm/yyyy, contoh 01/12/2026.");
            return null;
        }
    }
}
