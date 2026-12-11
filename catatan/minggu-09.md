# Catatan Minggu 09: Exception Handling

## Yang saya kerjakan
Saya menerapkan validasi perpindahan status peminjaman dan membuat exception domain menyampaikan alasan yang relevan. `JadwalPeminjaman.ajukan` sekarang memeriksa bentrok serta kuota laptop sebelum memasukkan pengajuan, sehingga data jadwal tidak berubah bila pemeriksaan gagal. Saya juga menambahkan tes untuk keputusan status pengajuan terkait kuota dan jadwal.

## Keputusan desain
Kuota laptop hanya menghitung peminjaman berstatus DISETUJUI atau DIPINJAM dari peminjam yang sama, sesuai aturan bisnis. DIAJUKAN tetap memesan jadwal untuk mencegah pengajuan tumpang tindih; DITOLAK dan DIBATALKAN tidak lagi memesan jadwal. Keputusan ini dicatat di `docs/asumsi.md`.

## Kendala
Repo mengatur minggu aktif pada minggu 1, jadi skrip standar hanya memilih tes sampai minggu itu. Ketika mencoba menjalankan Maven secara langsung, sistem mengembalikan `Access is denied`, sehingga tes minggu 9 belum dapat dijalankan di lingkungan ini.

## Penggunaan AI
- Alat yang dipakai: Codex.
- Bagian yang dibantu AI: implementasi `Peminjaman.ubahStatus`, `JadwalPeminjaman.ajukan`, konstruktor exception domain, draf tes keputusan, asumsi, dan catatan.
- Prompt utama: “kerjakan minggu 9”.
- Yang saya ubah atau tolak dari saran AI, dan alasannya: saya memilih DIAJUKAN tidak mengurangi kuota, tetapi tetap menempati jadwal; DITOLAK dan DIBATALKAN membebaskan jadwal. Ini sesuai batas hitung kuota yang ditetapkan dokumen dan membuat status terminal tidak mengunci aset.
- Satu hal yang saya pahami lebih baik sekarang: validasi harus selesai sebelum penambahan ke jadwal supaya kegagalan tidak meninggalkan perubahan sebagian.
