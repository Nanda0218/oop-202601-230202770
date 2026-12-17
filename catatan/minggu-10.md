# Catatan Minggu 10: Design Pattern dan Testing

## Yang saya kerjakan
Saya melengkapi `AsetFactory.buat` untuk membuat Ruang, Laptop, dan Alat Lab setelah memvalidasi jumlah serta isi atributnya. `LayananDenda` kini menerima dan menyimpan strategi `AturanDenda` melalui konstruktor, lalu meneruskan perhitungan ke strategi tersebut. Saya menambah enam tes mandiri minggu 10; bersama tiga tes yang sudah ada di folder mahasiswa, jumlahnya memenuhi ketentuan minimal delapan.

## Keputusan desain
Factory menolak jenis null, jumlah atribut yang tidak sesuai, kapasitas nonpositif atau bukan angka, dan tingkat risiko yang tidak dikenal dengan `IllegalArgumentException`. Tes yang saya prioritaskan adalah validasi masukan factory, penerusan hitung denda ke strategi, serta keputusan bentrok batas waktu yang sudah dicatat di `docs/asumsi.md`; kasus-kasus ini menangkap kegagalan kontrak dan aturan yang mudah terlewat.

## Kendala
Minggu aktif masih bernilai 1, sehingga skrip standar tidak memilih tes minggu 10. Saya menjalankan Maven secara langsung untuk memilih grup tes yang diperlukan.

## Penggunaan AI
- Alat yang dipakai: Codex.
- Bagian yang dibantu AI: implementasi `AsetFactory`, `LayananDenda`, tes `PatternMinggu10Test`, dan draf catatan/laporan.
- Prompt utama: “kerjakan minggu 10”.
- Yang saya ubah atau tolak dari saran AI, dan alasannya: tes saya pilih untuk memeriksa semua variasi validasi factory dan memastikan parameter strategi diteruskan apa adanya.
- Satu hal yang saya pahami lebih baik sekarang: Strategy membuat perilaku hitung denda dapat diganti lewat konstruktor, sedangkan Factory memusatkan aturan pembuatan objek berdasarkan jenis.

Tes terpilih minggu 1–10 lulus: 65 tes, tanpa kegagalan atau error.
