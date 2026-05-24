# Tugas Praktik 2 - Aplikasi Restoran (Java)

- Nama : Farhan Brillan Widyakirana
- NIM : 055239476
- UT Daerah : 45 - Yogyakarta

## Deskripsi Persoalan
Aplikasi restoran sederhana yang dapat menyimpan data menu makanan & minuman, menerima pesanan pelanggan, menghitung total biaya (pajak, biaya layanan, diskon, dan promo), mencetak struk, serta menyediakan menu pengelolaan untuk pemilik restoran.

## Ringkasan Solusi
- Program berbasis console dengan 2 kelas: `Menu` dan `Main`.
- Data menu disimpan dalam array dan ditampilkan **dikelompokkan per kategori**.
- Pemesanan dilakukan berulang hingga pengguna mengetik `selesai`.
- Perhitungan biaya meliputi:
  - Pajak 10%
  - Biaya layanan Rp 20.000
  - Diskon 10% jika subtotal > Rp 100.000
  - Promo **Beli 1 Gratis 1 minuman** jika subtotal > Rp 50.000
- Struk pembayaran menampilkan item, jumlah, harga, subtotal, diskon/promo, pajak, biaya layanan, dan total bayar.
- Manajemen menu: tambah menu (bisa banyak sekaligus), ubah harga, hapus menu, serta konfirmasi `Ya/Tidak`.

## Struktur Keputusan & Pengulangan
- **Keputusan**: `if`, `if-else`, `if-else if`, `switch`, dan **nested if**.
- **Pengulangan**: `for`, `for-each`, `while`, dan `do-while`.

## Struktur File
- `Menu.java` — kelas untuk data menu.
- `Main.java` — program utama, pemesanan, perhitungan, struk, dan pengelolaan menu.

## Cara Menjalankan
```sh
javac Main.java Menu.java
java Main
```

## Checklist Indikator
- [ ] Mengimplementasikan tipe data, variabel, identifier, dan keyword pada class, object, dan method.
- [ ] Mengimplementasikan Array dan/atau String dalam method.
- [ ] Mengimplementasikan struktur keputusan: `if`, `if-else`, `if-else if`, `switch case`, `nested if`.
- [ ] Mengimplementasikan struktur pengulangan: `for`, `for-each`, `while`, `do-while`.

## Checklist Fitur Soal
- [ ] Input menu restoran dengan kategori makanan & minuman (minimal 4 menu per kategori).
- [ ] Pemesanan sampai input `selesai` (input di luar pilihan diminta ulang).
- [ ] Perhitungan pajak, biaya layanan, diskon, dan promo.
- [ ] Pencetakan struk dengan rincian lengkap.
- [ ] Manajemen menu: tambah, ubah harga, hapus, dan konfirmasi `Ya/Tidak`.

---
Jika Anda ingin saya menandai checklist yang sudah terpenuhi, beri tahu saja.
