# Tugas 12 - Integrasi GUI dan Database dengan DAO (`p12-dao-jdbc-siperpus`)

## Eksperimen Praktikum 6

**1. Tambahkan satu buku, tutup aplikasi, lalu jalankan lagi. Bandingkan dengan perilaku aplikasi Pertemuan 10.**

Setelah aplikasi dibuka lagi, buku yang tadi ditambahkan masih ada di tabel. Beda dengan Pertemuan 10 yang bukunya hilang dan balik lagi ke 5 buku contoh. Ini karena sekarang data disimpan di tabel buku di MySQL lewat BukuDaoJdbc, sedangkan di Pertemuan 10 data cuma ada di List dalam memori (BukuDaoMemori) jadi ikut hilang waktu aplikasi ditutup.

**2. Pilih buku PBO-001 lalu klik Hapus. Mengapa penghapusan ditolak, dan dari mana pesan tersebut berasal?**

Ditolak karena PBO-001 sudah punya riwayat di tabel peminjaman (foreign key fk_peminjaman_buku), jadi MySQL nggak mengizinkan bukunya dihapus dan melempar SQLIntegrityConstraintViolationException. Pesannya berasal dari BukuDaoJdbc.hapus(), exception tadi ditangkap lalu dibungkus jadi DataAksesException dengan pesan "Buku tidak dapat dihapus karena sudah memiliki riwayat peminjaman." Setelah itu pesannya ditangkap jalankan() di BukuController dan ditampilkan lewat view.tampilkanKesalahan() beserta detail aslinya dari MySQL.

**3. Klik Stop di Laragon, lalu klik tombol Cari. Pesan apa yang muncul? Jalankan kembali MySQL setelahnya.**

Muncul pesan "Data buku gagal dibaca." dengan detail "Communications link failure", artinya aplikasi nggak bisa terhubung ke MySQL. Aplikasinya tidak crash dan tetap bisa dipakai. Ini karena SQLException dibungkus jadi DataAksesException di method query() pada BukuDaoJdbc, lalu ditangkap di satu tempat saja, yaitu jalankan() di BukuController, dan diubah jadi pesan yang gampang dipahami pengguna.

**4. Di HeidiSQL, jalankan `UPDATE buku SET judul = 'Pro Git Edisi 2' WHERE kode = 'GIT-001'`, lalu klik Cari di aplikasi. Mengapa tabel langsung berubah?**

Karena aplikasi nggak menyimpan salinan data sendiri. Setiap klik Cari, controller memanggil muatData() dan DAO menjalankan SELECT baru ke MySQL, lalu hasil terbarunya ditampilkan di tabel. Jadi sumber datanya cuma satu, yaitu database, dan perubahan dari HeidiSQL langsung kelihatan.

**5. Ganti kembali `new BukuDaoJdbc()` menjadi `BukuDaoMemori.denganContoh()`. Apakah aplikasi masih berjalan saat MySQL mati?**

Masih jalan, dan tabelnya menampilkan 5 buku contoh walaupun MySQL mati. Karena BukuDaoMemori cuma memakai List di memori dan tidak memanggil Database sama sekali. Yang diubah juga cuma satu baris di AplikasiBuku, sedangkan BukuController dan view tidak perlu diubah karena keduanya hanya bergantung pada interface BukuDao. Konsekuensinya, data tidak tersimpan ke MySQL dan hilang saat aplikasi ditutup.

---

## Deklarasi Penggunaan AI

Dalam pengerjaan tugas ini, saya menggunakan dua alat AI: ChatGPT untuk memeriksa kode program, dan Claude untuk memperbaiki kalimat serta pembuatan isi readme.
