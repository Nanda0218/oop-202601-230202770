# Laporan Minggu 10: Design Pattern dan Testing

## Tujuan dan ruang lingkup
Menerapkan Factory untuk membuat tiga jenis aset dan Strategy untuk mengganti aturan denda tanpa mengubah `LayananDenda`.

## Desain
`AsetFactory.buat` memilih konstruktor aset menurut `JenisAset` dan memastikan jumlah serta format atribut sesuai jenisnya. `LayananDenda` menyimpan `AturanDenda` yang disuntikkan dan meneruskan aset serta jumlah hari keterlambatan ke aturan itu.

## Tes yang diprioritaskan
Tes validasi Factory penting karena masukan salah dapat membuat objek dengan atribut tidak cocok atau gagal dengan pesan yang tidak konsisten. Tes penerusan ke strategi memastikan `LayananDenda` benar-benar menggunakan dependensi yang dipilih. Tes bentrok batas waktu penting karena keputusan rentang setengah terbuka memengaruhi pemakaian aset berurutan; tesnya ada di `mahasiswa.BatasBentrokTest` dan keputusannya dijelaskan di `docs/asumsi.md`.

## Hasil dan kendala
Enam tes tambahan ditulis pada `mahasiswa.PatternMinggu10Test`, sehingga folder mahasiswa memiliki sembilan metode tes. Tes terpilih minggu 1–10 lulus: 65 tes, tanpa kegagalan atau error. Skrip standar hanya memilih sampai minggu aktif yang masih bernilai 1, jadi grup tes dipilih langsung lewat Maven. Tautan commit belum tersedia karena perubahan belum di-commit.

## Refleksi
Saya akan menjalankan tes minggu terkait segera setelah menambah kasus, supaya kesalahan kompilasi atau asumsi yang tidak sesuai terdeteksi sebelum menyusun catatan akhir.
