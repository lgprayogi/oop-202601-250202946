# Catatan Minggu 07: Koleksi



## Yang saya kerjakan
Saya mengerjakan kelas JadwalPeminjaman untuk mengelola jadwal peminjaman aset. Saya menambahkan metode bentrok untuk memeriksa apakah dua jadwal bertabrakan, semuaUrutMulai untuk mengurutkan jadwal berdasarkan waktu mulai, perAset untuk mengelompokkan jadwal berdasarkan kode aset, dan hapus untuk menghapus jadwal berdasarkan ID.

## Keputusan desain
Saya menggunakan ListPeminjaman sebagai struktur data internal. Struktur ini cukup untuk menyimpan peminjaman dan melakukan pemeriksaan berurutan pada bentrok(), pengurutan pada semuaUrutMulai(), pengelompokan pada perAset(), serta penghapusan pada hapus().

## Kendala
Memahami apa yang harus dilakukan pada metode bentrok() dan bagaimana menangani kasus batas waktu.

## Penggunaan AI
- Alat yang dipakai: Claude AI
- Bagian yang dibantu AI: apa yang harus dilakukan pada metode bentrok() dan bagaimana menangani kasus batas waktu.
- Prompt utama:     
Bantu saya memperbaiki metode bentrok() pada JadwalPeminjaman, terutama pengecekan aset yang sama dan tumpang tindih waktunya. Jelaskan perubahan yang dilakukan.
- Yang saya ubah atau tolak dari saran AI, dan alasannya: -
- Satu hal yang saya pahami lebih baik sekarang: cara menangani kasus batas waktu pada metode bentrok() dan bagaimana mengelola struktur data internal untuk mendukung operasi yang diperlukan.
