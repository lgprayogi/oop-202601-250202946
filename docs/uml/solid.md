# Empat Prinsip SOLID yang Terlihat

## Single Responsibility Principle (SRP)

`DendaFlat` dan `DendaProgresif` di paket `denda` masing-masing mewakili satu kebijakan perhitungan denda. `DendaFlat` mendelegasikan perhitungan ke aset, sedangkan `DendaProgresif` menerapkan tambahan berdasarkan jumlah hari keterlambatan. Pemisahan ini membuat perubahan pada rumus progresif tidak perlu mengubah kebijakan flat.

## Open/Closed Principle (OCP)

`AturanDenda` di paket `kontrak` menetapkan operasi `hitung(Aset, int)`. `DendaFlat` dan `DendaProgresif` di paket `denda` mengimplementasikan aturan yang berbeda. Aturan denda baru dapat ditambahkan sebagai implementasi lain dari `AturanDenda` tanpa mengubah kedua kelas tersebut. Dengan begitu, variasi kebijakan dapat diperluas melalui kelas baru, sementara kontrak dan implementasi yang sudah ada tetap.

## Liskov Substitution Principle (LSP)

`Ruang`, `Laptop`, dan `AlatLab` merupakan turunan `Aset`. Pemanggil dapat menggunakan referensi bertipe `Aset` untuk meminta `getJenis()` atau menghitung `hitungDenda(int)`, tanpa perlu memeriksa kelas konkret terlebih dahulu. Setiap subtype memberikan perhitungan sesuai jenis asetnya, dan semuanya menolak jumlah hari terlambat negatif. Dengan demikian, objek subtype dapat digunakan melalui tipe dasar dengan operasi dan prasyarat yang sama, sementara hasil denda tetap mengikuti jenis aset.

## Interface Segregation Principle (ISP)

`DapatDipinjam` di paket `kontrak` hanya menyediakan operasi `bisaDipinjam()`. `Aset` mengimplementasikan kontrak kecil ini, sehingga kode yang hanya perlu memeriksa kelayakan pinjam dapat bergantung pada kemampuan tersebut tanpa harus bergantung pada API lain yang tidak dibutuhkan. Kontrak yang sempit juga jelas bagi kelas yang mengimplementasikannya.
