# Pertemuan 13: Exception Handling dan Unit Test

## Hasil Pengujian (Test Results)

Semua 33 unit test berhasil lulus tanpa mengubah file test yang disediakan.

![Test Results](Screenshot%20(2434).png)

![Output Test](Screenshot%20(2435).png)

## Catatan Hasil Eksperimen Praktikum 6

1. **Ubah `DENDA_PER_HARI` menjadi `2000`**  
   Saat diubah menjadi 2000, ada 3 test yang gagal karena hasilnya menjadi 6000 padahal seharusnya 3000 yang tampil. Di `hitungDendaSesuaiHariTerlambat` juga gagal pada kasus keterlambatan 1 hari dan 5 hari. Jadi semuanya gagal karena denda yang dihitung menjadi dua kali lipat dari aturan 1000/hari.

2. **Pada `hitungDenda`, ganti `Math.max(0, hariTerlambat) * DENDA_PER_HARI` menjadi `hariTerlambat * DENDA_PER_HARI`**  
   Hanya ada 1 test yang gagal pada kasus pengembalian 2 hari lebih awal. Pesan error menunjukkan bahwa tanpa `Math.max`, pengembalian sebelum jatuh tempo malah akan menghasilkan denda minus.

3. **Pada `kembalikan`, jadikan pemeriksaan `sudahKembali()` sebagai komentar**  
   Saat dijadikan komentar, test gagal dengan pesan bahwa `AturanPeminjamanException` diharapkan muncul tetapi tidak ada exception yang dilempar. Jadi sistem membolehkan pengembalian dilakukan 2 kali pada transaksi yang sama dan ini akan membuat stok buku bertambah 2 kali.

4. **Hapus anotasi `@BeforeEach` pada `PeminjamanServiceTest`**  
   Saat anotasi dihapus, ada 8 test yang error karena `NullPointerException`. Itu karena method `siapkanData()` tidak dijalankan sebelum tiap test sehingga `service`, `bukuDao`, `buku`, dan `anggota` bernilai `null`. Hanya 4 kasus di `hitungDendaSesuaiHariTerlambat` yang tetap lulus karena `hitungDenda` bersifat `static` dan tidak membutuhkan objek dari `siapkanData()`.

*(Catatan asli juga tersedia pada file [`Jawaban Hasil Eksperimen.md`](Jawaban%20Hasil%20Eksperimen.md).)*

## Deklarasi Penggunaan AI

Dalam pengerjaan tugas ini, saya menggunakan dua alat AI: ChatGPT untuk memeriksa kode program, dan Claude untuk memperbaiki kalimat serta pembuatan isi readme
