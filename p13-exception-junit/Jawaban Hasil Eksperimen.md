**Jawaban Hasil Eksperimen**



1. **Ubah DENDA\_PER\_HARI menjadi 2000**
= saat diubah menjadi 2000 ada 3 test yang gagal karena hasilnya jadi 6000 padahal seharusnya 3000 yang tampil. di hitungdendasesuaihariterlambat juga gagal karena keterlambatan 1 hari dan 5 hari. jadi semuanya gagal karena denda yang dihitung jadi dua kali lipas dari aturan 1000/hari

2. **Pada hitungDenda, ganti Math.max(0, hariTerlambat) \* DENDA\_PER\_HARI menjadi hariTerlambat \* DENDA\_PER\_HARI
=** hanya ada 1 test yang gagagl di kasus pengembalian 2 hari lebih awal. pesan error menunjukkan bahwa tanpa math max pengembalian sebelum jatuh tempo malah akan menghasilkan denda minus

3. **Pada kembalikan, jadikan pemeriksaan sudahKembali() sebagai komentar
=** saat dijadikan komentar test nya gagal dengan pesan kalua aturan peminjamanexception diharapkan muncul tapi ga ada exception yang dilempar, jadi system membolehkan pengembalian dilakukan 2x di transaksi yang sama dan ini akan membuat stok buku bertambah 2x

4. **Hapus anotasi @BeforeEach pada PeminjamanServiceTest**

&#x20;  **=** saat anotasi nya dihapus ada 8 test yang error karena nullpointerexception. itu karena method siapkandata tidak dijalankan sebelum tiap test hingga    service,bukudao,buku, dan anggota bernilai null. hanya 4 kasus di hitungdendasesuaihariterlambat yang tetap lulus karena hitungdenda nya bersifat static dan tidak butuh objek dari siapkandata.

