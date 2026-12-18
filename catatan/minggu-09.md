# Catatan Minggu 09: Exception Handling
## Yang saya kerjakan
Saya menyelesaikan exception handling untuk perpindahan status, bentrok jadwal, dan kuota laptop. Saya mengubah constructor exception agar pesan berisi konteks yang diperlukan, menerapkan validasi perpindahan status, serta memastikan pengajuan hanya ditambahkan jika tidak bentrok dan kuota masih tersedia. Saya juga menetapkan keputusan untuk status DIAJUKAN, DITOLAK, dan DIBATALKAN, lalu menulis tes untuk membuktikan keputusan tersebut.
## Keputusan desain
Saya memutuskan bahwa DIAJUKAN tidak dihitung dalam kuota laptop karena kuota hanya berlaku untuk status DISETUJUI dan DIPINJAM. Saya juga memutuskan bahwa DITOLAK dan DIBATALKAN tidak menempati jadwal, sehingga keduanya dilewati saat pemeriksaan bentrok. Keputusan tersebut dicatat di docs/asumsi.md dan dibuktikan oleh KeputusanMinggu09Test.

## Kendala
Cara memahami apa yang dimaksud dengan exception handling dan bagaimana cara menggunakannya dalam kode. 

## Penggunaan AI
- Alat yang dipakai: Claude AI
- Bagian yang dibantu AI: Penjelasan exception handling, contoh kode exception handling, dan saran perbaikan kode.
- Prompt utama: Jelaskan apa itu exception handling, berikan contoh kode exception handling.
- Yang saya ubah atau tolak dari saran AI, dan alasannya: tidak ada
- Satu hal yang saya pahami lebih baik sekarang: apa itu exception handling dan bagaimana cara menggunakannya dalam kode.
