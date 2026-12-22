# p14-transaksi-laporan (SiPerpus)

Aplikasi desktop Sistem Informasi Perpustakaan (**SiPerpus**) berbasis Java Swing, JDBC (MySQL), FlatLaf, dan Maven untuk Praktikum PBO 2 Pertemuan 14. Proyek ini mencakup manajemen data master (`Buku`, `Anggota`), transaksi (`Peminjaman` & pengembalian), laporan (`Laporan` & ekspor CSV), serta pengujian unit dengan JUnit.

## Jawaban Eksperimen

### Praktikum 6

1. **Di `LaporanDaoJdbc.peminjamanAktif`, ganti `IS NULL` menjadi `= NULL`. Apa yang tampil di halaman Peminjaman? Kembalikan seperti semula**

   Stok buku bisa langsung berubah saat kita pindah dari tab Peminjaman ke tab Buku. Hal ini karena di `JendelaUtama.java` terdapat listener `halamanTabStateChanged` yang mendeteksi ketika tab berganti. Saat tab berpindah, sistem otomatis menjalankan method `bukuController::segarkan` yang sudah didaftarkan di `AplikasiSiPerpus.java`. Method tersebut berfungsi mengambil data terbaru dari MySQL, kemudian memperbarui tampilan tabel buku. Jadi, perubahan stok bisa langsung terlihat tanpa harus membuka ulang aplikasi.

2. **Pinjamkan buku kepada anggota yang sama sampai empat kali. Pesan apa yang muncul, dan kelas mana yang menghasilkannya?**

   `PeminjamanDaoJdbc` hanya bertugas mengelola data di database, sedangkan aturan bisnis seperti cek stok, batas pinjam, dan perhitungan denda diatur di `PeminjamanService.java`. Pemisahan ini membuat kode lebih rapi dan mudah diuji tanpa harus menjalankan MySQL.

3. **Kembalikan buku dengan tanggal kembali setelah jatuh tempo. Buka tab Buku, lalu jelaskan mengapa stok langsung berubah tanpa menekan tombol apa pun**

   Jika pengguna memasukkan tanggal yang tidak valid, seperti `31/02/2026`, sistem akan menolaknya melalui `Format.parseTanggal()`. Kesalahan tersebut ditangkap oleh `bacaTanggal()` di controller dan ditampilkan sebagai pesan peringatan, sehingga aplikasi tetap berjalan dan data yang salah tidak tersimpan ke database.

### Tugas 2

1. **Pada halaman Laporan, isi `01/09/2026` sampai `30/09/2026` dan pilih status `Terlambat`. Mengapa hasilnya dapat berbeda jika dicoba pada hari lain?**

   `LaporanDaoJdbc` aman dari SQL Injection karena nilai yang dimasukkan pengguna, seperti tanggal dan acuan, dikirim sebagai parameter terpisah menggunakan `PreparedStatement`. Sementara itu, kondisi status dibuat secara statis menggunakan `StringBuilder`.

2. **Klik Ekspor CSV, lalu buka file di Excel. Apakah kolom Denda dapat dijumlahkan dengan rumus `SUM`?**

   Denda di `laporan_peminjaman.csv` ditulis dalam bentuk angka biasa agar bisa dihitung dan diurutkan di Excel atau Google Sheets. Format Rupiah hanya digunakan pada tampilan tabel aplikasi melalui `RupiahRenderer`.

3. **Klik Cetak dan pilih Microsoft Print to PDF. Periksa judul dan nomor halaman pada file PDF.**

   `EksporCsv` menangani karakter khusus pada file CSV melalui method `escape()`. Jika ada nilai kosong, akan diubah menjadi teks kosong. Sementara itu, teks yang mengandung koma, tanda kutip, atau baris baru akan disesuaikan agar data tetap rapi saat dibuka.

---

## Test Results

Pengujian unit dijalankan dengan Maven (`mvn test` / menu **Test** di NetBeans) dan menghasilkan **43 test lulus** (`Failures: 0, Errors: 0, Skipped: 0`).

![Test Results](test%20result.png)

![Hasil Test](hasil%20test.png)

---

## Deklarasi Penggunaan AI

Dalam pengerjaan tugas ini, saya menggunakan dua alat AI: Gemini untuk memeriksa kode program dan menjelaskan langkah-langkah, dan Claude untuk memperbaiki kalimat serta pembuatan isi readme
