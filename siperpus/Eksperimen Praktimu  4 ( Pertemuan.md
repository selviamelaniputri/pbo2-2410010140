**Eksperimen Praktikum  4 ( Pertemuan 15 )**



1\. Masukkan kata sandi yang salah tiga kali. Apa yang terjadi pada aplikasi?

= Percobaan ke-1: Login ditolak dan muncul pesan merah "Username atau kata sandi salah. Sisa percobaan: 2." di bawah form login.

Percobaan ke-2: Login ditolak kembali dan pesan berubah menjadi "Username atau kata sandi salah. Sisa percobaan: 1."

Percobaan ke-3: Muncul kotak dialog error (Tidak Dapat Masuk) dengan pesan "Login gagal 3 kali. Aplikasi ditutup." Setelah tombol OK diklik, aplikasi langsung menutup secara otomatis (System.exit(0)) sehingga jendela utama tidak dibuka



2\. Ketik username admin dengan spasi di awal dan akhir. Apakah login berhasil? Bagian kode mana yang

menanganinya?

= login berhasil masuk ke jendela utama dengan judul SiPerpus, petugas: Administrator, Bagian kode yang menanganinya adalah method login(...) pada kelas AutentikasiService.java

kode : 

Pengguna pengguna = dao.cariDenganHash(username.trim(), hash(kataSandi));



3\. Pindahkan config.properties dari folder JAR, lalu jalankan aplikasi dan coba login. Pesan apa yang

muncul?

= muncul pesan : Database tidak dapat dihubungi. Pastikan MySQL aktif.



Detail: File config.properties tidak ditemukan. Salin config.example.properties menjadi config.properties



setelah itu login tidak bisa masuk



4\. Di HeidiSQL, jalankan SELECT SHA2('admin123', 256). Bandingkan hasilnya dengan isi kolom

password\_hash untuk admin.

= hasilnya berupa deretan 64 karakter heksadesimal yang sama persis dengan isi kolom password\_hash milik akun admin di tabel pbo2\_perpustakaan.pengguna. Hal ini menunjukkan bahwa aplikasi tidak menyimpan kata sandi dalam bentuk teks asli (plain text), melainkan nilai hash satu arah menggunakan algoritma SHA-256. Di Java, method AutentikasiService.hash(...) menghasilkan nilai hash SHA-256 yang identik dengan fungsi bawaan MySQL SHA2(..., 256), sehingga saat proses login aplikasi cukup mencocokkan hash dari input pengguna dengan password\_hash yang tersimpan di database.

