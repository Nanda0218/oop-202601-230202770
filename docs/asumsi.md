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
- Keputusan: Tidak. Rentang waktu diperlakukan setengah terbuka `[mulai, selesai)`, sehingga waktu selesai tidak termasuk ke dalam peminjaman.
- Alasan: Dua peminjaman dapat dilakukan berurutan tanpa jeda dan tidak memakai aset pada waktu yang sama.
- Dampak ke kode: `JadwalPeminjaman.bentrok` membandingkan rentang dengan syarat mulai sebelum selesai rentang lain pada kedua sisi.
- Tes yang membuktikan: `mahasiswa.BatasBentrokTest.selesaiSamaDenganMulaiTidakBentrok`.

## Asumsi lain

## A-09: status pengajuan pada kuota dan jadwal
- Pertanyaan: Apakah DIAJUKAN dihitung dalam kuota laptop? Apakah DITOLAK/DIBATALKAN masih menempati jadwal?
- Keputusan: DIAJUKAN tidak dihitung dalam kuota, sedangkan DISETUJUI dan DIPINJAM dihitung. DITOLAK dan DIBATALKAN tidak menempati jadwal; DIAJUKAN tetap menempati jadwal sampai diputuskan.
- Alasan: Kuota hanya membatasi laptop yang sudah disetujui atau sedang dipinjam. Pengajuan yang belum diputuskan tetap perlu mencegah dua permintaan atas aset dan waktu yang sama; pengajuan yang ditolak atau dibatalkan tidak lagi memesan aset.
- Dampak ke kode: `JadwalPeminjaman.ajukan` menghitung kuota aktif; `bentrok` mengabaikan status DITOLAK dan DIBATALKAN.
- Tes yang membuktikan: `mahasiswa.KeputusanMinggu09Test.diajukanTidakMenghabiskanKuotaLaptop` dan `ditolakDanDibatalkanTidakMenempatiJadwal`.

Tambahkan di sini keputusan lain yang Anda ambil: rumus denda progresif, perubahan skema database, format error API, dan seterusnya.

## A-08: rumus denda progresif
- Pertanyaan: Bagaimana denda progresif bertambah berdasarkan lama keterlambatan?
- Keputusan: Denda = denda flat + (denda flat x jumlah hari terlambat / 30), dengan pembagian bilangan bulat.
- Alasan: Rumus ini tidak lebih murah daripada denda flat, tidak menurun saat hari bertambah, dan menjadi dua kali denda flat pada hari ke-30.
- Dampak ke kode: `DendaProgresif.hitung`.
- Tes yang membuktikan: `Minggu05AbstraksiTest.dendaProgresifMemenuhiSyaratMinimal`.

## A-10: pemetaan hierarki aset ke tabel
- Pertanyaan: Bagaimana data tiga jenis aset dipetakan ke skema relasional?
- Keputusan: Semua jenis aset disimpan di tabel `aset`; kolom atribut yang tidak berlaku untuk suatu jenis bernilai SQL `NULL`.
- Alasan: Skema yang disediakan sudah mendukung pola ini dan satu baris tetap mewakili satu aset dengan kode unik.
- Dampak ke kode: `JdbcAsetDAO` mengisi kolom sesuai subkelas dan membentuk kembali objek menggunakan `AsetFactory`.
- Tes yang membuktikan: `Minggu11DaoTest.simpanLaluCariRuang`, `simpanLaluCariLaptop`, dan `semuaMengembalikanSemuaAset`.
