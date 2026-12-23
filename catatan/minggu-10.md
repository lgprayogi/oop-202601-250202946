# Catatan Minggu 10: Design Pattern dan Testing

## Yang saya kerjakan
Saya menerapkan pola Factory pada AsetFactory untuk membuat Ruang, Laptop, dan AlatLab melalui satu pintu masuk. Saya juga menerapkan pola Strategy pada LayananDenda dengan menyuntikkan AturanDenda melalui konstruktor dan meneruskan perhitungan denda ke strategi tersebut. Selain itu, saya menulis tes mandiri untuk pembuatan aset, validasi input, injeksi strategi, dan penolakan strategi null.

## Keputusan desain
Saya memutuskan bahwa AsetFactory bertanggung jawab untuk memilih subclass aset dan memvalidasi jumlah serta bentuk atribut. Saya juga memutuskan bahwa LayananDenda hanya bertindak sebagai konteks Strategy dan tidak boleh membuat aturan denda sendiri. Untuk batas waktu bentrok, saya memutuskan bahwa selesai pada waktu mulai tidak dianggap bentrok karena tidak ada waktu yang tumpang tindih, dan keputusan tersebut dicatat di docs/asumsi.md.

## Kendala
Sulit memahami perbedaan antara Factory dan Strategy serta menentukan validasi yang harus dilakukan oleh AsetFactory. Saya mengatasinya dengan membaca konstruktor tiap subclass, memeriksa aturan pada docs/minggu-10.md, dan menulis tes untuk setiap kondisi input.

## Penggunaan AI
- Alat yang dipakai: Copilot
- Bagian yang dibantu AI: Memahami apa itu Factory dan Strategy
- Prompt utama: Jelaskan apa itu Factory dan Strategy, serta perbedaan keduanya dan berikan contoh implementasinya.
- Yang saya ubah atau tolak dari saran AI, dan alasannya: -
- Satu hal yang saya pahami lebih baik sekarang: Factory menyatukan pembuatan objek dan validasi, sedangkan Strategy memisahkan aturan perhitungan dari kelas yang menggunakan aturan tersebut.

