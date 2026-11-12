# Asumsi dan Keputusan Desain

Isi bagian ini sendiri. Satu entri per keputusan. Dinilai dari kejelasan alasan dan konsistensi dengan kode dan tes Anda,
bukan dari jawaban "benar".

Format tiap entri:

```
## A-NN: judul singkat
- Pertanyaan: ...
- Keputusan: ...
- Alasan: ...
- Dampak ke kode: ... (kelas/metode)
- Tes yang membuktikan: ... (nama tes di folder mahasiswa/)
```

## Aturan ambigu dari docs/aturan-bisnis.md

Salin setiap pertanyaan ambigu (nomor 1 sampai 7) ke sini dan jawab. Contoh:

## A-01: batas waktu bentrok
- Pertanyaan: 09:00-11:00 dan 11:00-13:00 pada aset yang sama bentrok atau tidak?
- Keputusan: (isi)
- Alasan: (isi)
- Dampak ke kode: (isi)
- Tes yang membuktikan: (isi)

## Asumsi lain

## A-05: Rumus Denda Progresif
- Pertanyaan: Bagaimana rumus denda progresif?
- Keputusan: Denda progresif dihitung dari denda flat + (hari keterlambatan x tarif dasar),     
    Contoh:    
    NIM akhir saya 6 dan meminjam laptop maka tarif dasarnya adalah 7.500 dan saya terlambat 5 hari, maka   

    Denda flat  = Hari keterlambatan x multiplier x tarif dasar
                = 5 x 2 x 7.500
                = Rp75.000    

    Denda progresif = denda flat + (hari keterlambatan x 7.500).
                    = 75.000 + (5 x 7.500)
                    = Rp112.500
- Alasan: Denda progresif harus bertambah setiap hari keterlambatan dan tidak boleh lebih murah dari denda flat.
- Dampak ke kode: DendaProgresif.hitung(Aset, int)
- Tes yang membuktikan: Minggu05AbstraksiTest.java