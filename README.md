# Tugas Praktik 3 - Manajemen Restoran (Java)

- Nama : Farhan Brillan Widyakirana
- NIM : 055239476
- UT Daerah : 45 - Yogyakarta

## Deskripsi Persoalan
Program console Java untuk manajemen restoran. Program dapat mengelola item menu, menerima pesanan pelanggan, menghitung total dengan diskon, menampilkan struk, serta menyimpan/memuat data menu dan struk melalui file teks.

## Konsep PBO yang Digunakan
- **Abstraction**: `MenuItem` dibuat sebagai abstract class dengan method abstract `displayMenu()`.
- **Inheritance**: `Makanan`, `Minuman`, dan `Diskon` mewarisi `MenuItem`.
- **Encapsulation**: atribut class dibuat `private` dan diakses melalui getter/setter.
- **Polymorphism**: setiap subclass meng-override `displayMenu()` sesuai jenis item.
- **Exception handling**: `MenuNotFoundException` digunakan saat nomor menu tidak ditemukan.
- **I/O dan operasi file**: menu disimpan/dimuat dari `menu.txt`, struk disimpan/dimuat dari `struk.txt`.
- **ArrayList**: `Menu` menyimpan semua `MenuItem`, `Order` menyimpan item pesanan dan jumlahnya.
- **String, keputusan, pengulangan**: digunakan dalam input, validasi, menu utama, proses pesanan, dan pembacaan file.

## Struktur File
- `Main.java` — program utama dan menu interaktif.
- `MenuItem.java` — abstract class dasar untuk semua item menu.
- `Makanan.java` — subclass untuk menu makanan.
- `Minuman.java` — subclass untuk menu minuman.
- `Diskon.java` — subclass untuk item diskon.
- `Menu.java` — pengelola daftar menu menggunakan `ArrayList<MenuItem>`.
- `Order.java` — pengelola pesanan pelanggan, total biaya, dan struk.
- `MenuNotFoundException.java` — custom exception saat item menu tidak ditemukan.
- `menu.txt` — file data menu, dibuat otomatis saat program pertama dijalankan.
- `struk.txt` — file struk pesanan, dibuat saat struk disimpan.

## Fitur Program
1. Menambahkan item baru ke menu: makanan, minuman, atau diskon.
2. Menampilkan menu restoran.
3. Menerima pesanan pelanggan dan mencatat jumlah item.
4. Menghitung total biaya pesanan dengan diskon otomatis.
5. Menampilkan dan menyimpan struk pesanan.
6. Memuat struk dari file teks.
7. Keluar dari program.

## Format File Menu
Data menu disimpan dalam format:

```txt
Tipe|Nama|Harga|Detail
```

Contoh:

```txt
Makanan|Nasi Goreng|35000.0|Berat
Minuman|Es Teh|8000.0|Dingin
Diskon|Diskon Akhir Pekan|0.0|10.0
```

## Cara Menjalankan
```sh
javac *.java
java Main
```

## Checklist Indikator Tugas 3
- [x] Abstract class `MenuItem`.
- [x] Inheritance pada `Makanan`, `Minuman`, dan `Diskon`.
- [x] Encapsulation dengan atribut `private` dan getter/setter.
- [x] Polymorphism melalui override `displayMenu()`.
- [x] Exception handling dengan `MenuNotFoundException`.
- [x] I/O dan operasi file untuk `menu.txt` dan `struk.txt`.
- [x] Struktur keputusan `if`, `else if`, `switch`.
- [x] Struktur pengulangan `while`, `for`.
- [x] `ArrayList` dan `String`.
