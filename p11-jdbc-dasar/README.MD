# Praktikum PBO 2 - Pertemuan 11: Akses Database dengan JDBC

## 1. Screenshot Keluaran CrudAnggotaKonsol
![Keluaran CrudAnggotaKonsol](output-crudanggota.png)

**Mengapa anggota 2410010001 tidak bisa dihapus?**
Anggota tersebut masih memiliki data di tabel `peminjaman`. Kolom `peminjaman.anggota_id` adalah foreign key (`fk_peminjaman_anggota`) yang merujuk ke `anggota.id`, sehingga MySQL menolak penghapusan untuk menjaga integritas data.

## 2. Jawaban Eksperimen Praktikum 6
**1. Klik Stop di Laragon, lalu jalankan UjiKoneksi. Pesan apa yang muncul?**

Muncul pesan `Koneksi gagal: Communications link failure` karena server MySQL dimatikan, sehingga aplikasi tidak bisa terhubung. Error ini `SQLException` yang ditangkap `catch`, jadi program tidak crash.

**2. Ganti nama config.properties menjadi config.txt, lalu jalankan UjiKoneksi. Exception apa yang terjadi dan dari method mana?**

Terjadi `java.lang.IllegalStateException: File config.properties tidak ditemukan` dari method `bacaKonfigurasi()` di kelas `KoneksiDatabase` (dipanggil oleh `buka()`, lalu `main()`). Program berhenti karena `catch` di `UjiKoneksi` hanya menangkap `SQLException`.

**3. Di CrudBukuKonsol, ubah kode PBO-101 menjadi PBO-001. Mengapa INSERT ditolak? Constraint apa yang bekerja?**

INSERT ditolak dengan `SQLIntegrityConstraintViolationException: Duplicate entry 'PBO-001' for key 'buku.kode'` karena kode `PBO-001` sudah dipakai buku Core Java Fundamentals. Constraint yang bekerja adalah `UNIQUE` pada kolom `kode`.

**4. Di method cariJudul, apa yang terjadi jika baris `ps.setString(1, "%" + kata + "%")` dihapus?**

Muncul `java.sql.SQLException: No value specified for parameter 1` dari method `cariJudul()`, karena tanda `?` pada query belum diberi nilai sehingga query tidak bisa dijalankan.

## 3. Deklarasi Penggunaan AI
Dalam pengerjaan tugas ini, saya menggunakan dua alat AI: ChatGPT untuk memeriksa kode program, dan Claude untuk memperbaiki kalimat serta pembuatan isi readme.
