# Tugas 10 - Class Diagram dan MVC (`p10-mvc-siperpus`)

## Eksperimen Praktikum 6

**1. Di `AplikasiBuku`, ganti `BukuDaoMemori.denganContoh()` menjadi `new BukuDaoMemori()`. Apa yang tampil saat aplikasi dibuka, dan kelas mana saja yang perlu diubah?**

Saat aplikasi dijalankan tabel buku tampil kosong dan status di bagian bawah bertuliskan "Menampilkan 0 buku". Kelas yang perlu diubah hanya satu, yaitu AplikasiBuku, tanpa perlu mengubah kelas tampilan maupun controllernya.

**2. Tambahkan buku berkode `PBO-001`. Perhatikan isi dialog yang muncul kembali setelah pesan kesalahan.**

Setelah pesan error ditutup, dialog Tambah Buku kebuka lagi dalam kondisi kosong melompong, jadi mau nggak mau harus ngetik ulang datanya dari awal. Ini karena waktu dialog dipanggil ulang, data ketikan sebelumnya belum ikut dikirim balik ke dialognya.

**3. Coba pindahkan pemanggilan `dao.hapus` ke dalam `PanelBuku`. Kelas apa yang sekarang harus diimpor oleh `PanelBuku`, dan mengapa hal ini melanggar pola MVC?**

PanelBuku jadi harus mengimpor BukuDao dan BukuDaoMemori jika objeknya dibuat di situ. ini melanggar MVC karena bagian View seharusnya cuma mengurus tampilan, bukan mengakses atau menghapus data langsung.

**4. Tambahkan method `List<Buku> stokHabis();` pada interface `BukuDao`. Kelas mana yang langsung gagal dikompilasi, dan mengapa?**

Kelas yang langsung gagal dikompilasi adalah BukuDaoMemori. alasannya karena kelas tersebut mengimplementasikan BukuDao, sehingga wajib menyediakan isi untuk setiap method yang ada di dalam interface tersebut.

**5. Di tab Design `PanelBuku`, tambahkan tombol `Cetak` ke `tombolPanel` tanpa membuat event. Kelas mana yang perlu diubah agar tombol itu melakukan sesuatu, dan mengapa bukan `PanelBuku`?**

Kelas yang perlu diubah adalah BukuController untuk memasang event listener dan logika cetaknya sementara PanelBuku cukup menambahkan getter tombolnya saja. Logika aksi tidak ditaruh di PanelBuku karena dalam pola MVC, penanganan aksi pengguna dan alur program adalah tanggung jawab Controller, bukan View.

---

## Deklarasi Penggunaan AI

Dalam pengerjaan tugas ini, saya menggunakan dua alat AI: ChatGPT untuk memeriksa kode program, dan Claude untuk memperbaiki kalimat serta pembuatan isi readme.
