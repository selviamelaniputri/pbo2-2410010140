**Jawaban Ekperimen ( Praktikum 6 P14 )**



1\. Di LaporanDaoJdbc.peminjamanAktif, ganti IS NULL menjadi = NULL. Apa yang tampil di halaman

Peminjaman? Kembalikan seperti semula

= Stok buku bisa langsung berubah saat kita pindah dari tab Peminjaman ke tab Buku. Hal ini karena di JendelaUtama.java terdapat listener halamanTabStateChanged yang mendeteksi ketika tab berganti. Saat tab berpindah, sistem otomatis menjalankan method bukuController::segarkan yang sudah didaftarkan di AplikasiSiPerpus.java. Method tersebut berfungsi mengambil data terbaru dari MySQL, kemudian memperbarui tampilan tabel buku. Jadi, perubahan stok bisa langsung terlihat tanpa harus membuka ulang aplikasi.



2\. Pinjamkan buku kepada anggota yang sama sampai empat kali. Pesan apa yang muncul, dan kelas mana yang

menghasilkannya?

= `PeminjamanDaoJdbc` hanya bertugas mengelola data di database, sedangkan aturan bisnis seperti cek stok, batas pinjam, dan perhitungan denda diatur di `PeminjamanService.java`. Pemisahan ini membuat kode lebih rapi dan mudah diuji tanpa harus menjalankan MySQL.



3\. Kembalikan buku dengan tanggal kembali setelah jatuh tempo. Buka tab Buku, lalu jelaskan mengapa stok

langsung berubah tanpa menekan tombol apa pun

= Jika pengguna memasukkan tanggal yang tidak valid, seperti `31/02/2026`, sistem akan menolaknya melalui `Format.parseTanggal()`. Kesalahan tersebut ditangkap oleh `bacaTanggal()` di controller dan ditampilkan sebagai pesan peringatan, sehingga aplikasi tetap berjalan dan data yang salah tidak tersimpan ke databas

