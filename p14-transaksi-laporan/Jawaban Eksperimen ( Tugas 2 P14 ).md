**Jawaban Eksperimen ( Tugas 2 P14 )**



1\. Pada halaman Laporan, isi 01/09/2026 sampai 30/09/2026 dan pilih status Terlambat. Mengapa hasilnya

dapat berbeda jika dicoba pada hari lain?

= `LaporanDaoJdbc` aman dari SQL Injection karena nilai yang dimasukkan pengguna, seperti tanggal dan acuan, dikirim sebagai parameter terpisah menggunakan `PreparedStatement`. Sementara itu, kondisi status dibuat secara statis menggunakan `StringBuilder`.



2\. Klik Ekspor CSV, lalu buka file di Excel. Apakah kolom Denda dapat dijumlahkan dengan rumus SUM?

= Denda di `laporan\_peminjaman.csv` ditulis dalam bentuk angka biasa agar bisa dihitung dan diurutkan di Excel atau Google Sheets. Format Rupiah hanya digunakan pada tampilan tabel aplikasi melalui `RupiahRenderer`.



3\. Klik Cetak dan pilih Microsoft Print to PDF. Periksa judul dan nomor halaman pada file PDF.

= `EksporCsv` menangani karakter khusus pada file CSV melalui method `escape()`. Jika ada nilai kosong, akan diubah menjadi teks kosong. Sementara itu, teks yang mengandung koma, tanda kutip, atau baris baru akan disesuaikan agar data tetap rapi saat dibuka.

