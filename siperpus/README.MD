# SiPerpus

Aplikasi desktop manajemen perpustakaan berbasis Java Swing, Maven, dan MySQL dengan arsitektur MVC.

## Kebutuhan
- Java 25 (JDK 25)
- Maven
- MySQL (Laragon / XAMPP)

## Persiapan Database
1. Nyalakan MySQL.
2. Buat database dan jalankan skrip `database/pbo2_perpustakaan.sql` melalui HeidiSQL atau phpMyAdmin.

## Konfigurasi
Salin file `config.example.properties` menjadi `config.properties` di folder utama proyek, lalu sesuaikan kredensial MySQL jika diperlukan.

## Menjalankan Aplikasi
- **Dari NetBeans:** buka proyek `siperpus`, lalu klik **Run (F6)**.
- **Dari file JAR:**
  1. Jalankan **Clean and Build** di NetBeans (atau `mvn package`).
  2. Salin `target/siperpus.jar` dan `config.properties` ke satu folder yang sama.
  3. Jalankan perintah:
     ```cmd
     java -jar siperpus.jar
     ```

## Akun Contoh
| Username | Kata Sandi |
|----------|------------|
| `admin` | `admin123` |
| `petugas` | `petugas123` |

## Menjalankan Pengujian
```cmd
mvn test
