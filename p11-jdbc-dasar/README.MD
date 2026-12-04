# Praktikum PBO 2 - Pertemuan 11: Akses Database dengan JDBC

## 1. Screenshot Keluaran CrudAnggotaKonsol
![Keluaran CrudAnggotaKonsol](output-crudanggota.png)

**Mengapa anggota 2410010001 tidak bisa dihapus?**
Anggota tersebut masih memiliki data di tabel `peminjaman`. Kolom `peminjaman.anggota_id` adalah foreign key (`fk_peminjaman_anggota`) yang merujuk ke `anggota.id`, sehingga MySQL menolak penghapusan untuk menjaga integritas data.

## 2. Jawaban Eksperimen Praktikum 6
1. **Stop MySQL, lalu jalankan UjiKoneksi.**
   Muncul pesan `Koneksi gagal: Communications link failure` karena aplikasi tidak bisa terhubung ke server.
2. **Ganti nama `config.properties` menjadi `config.txt`.**
   Terjadi `IllegalStateException` (file tidak ditemukan) dari method `bacaKonfigurasi()` di kelas `KoneksiDatabase`.
3. **Ubah kode `PBO-101` menjadi `PBO-001`.**
   INSERT ditolak (`Duplicate entry`) karena kode `PBO-001` sudah ada. Constraint yang bekerja adalah `UNIQUE` pada kolom `kode`.
4. **Hapus baris `ps.setString` di method `cariJudul`.**
   Muncul `SQLException: No value specified for parameter 1` karena tanda `?` belum diberi nilai.

## 3. Deklarasi Penggunaan AI
Dalam pengerjaan tugas ini, saya menggunakan dua alat AI: ChatGPT untuk memeriksa kode program, dan Claude untuk memperbaiki kalimat serta pembuatan isi readme.
