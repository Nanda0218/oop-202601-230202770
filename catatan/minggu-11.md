# Catatan Minggu 11: Persistensi Data dengan DAO dan JDBC

## Yang saya kerjakan
Saya melengkapi `JdbcAsetDAO` untuk menyimpan, mencari, menampilkan, memperbarui, dan menghapus aset. Saya juga melengkapi `JdbcPeminjamanDAO` untuk menyimpan peminjaman, membacanya kembali, dan memperbarui status. Semua operasi menggunakan `PreparedStatement`, dan resource JDBC ditutup dengan try-with-resources.

## Keputusan desain
Hierarki aset disimpan dalam satu tabel `aset` dengan kolom khusus per jenis; kolom yang tidak berlaku bernilai SQL `NULL`. Saat membaca, DAO membentuk aset lewat `AsetFactory`, kemudian mengembalikan status dan kondisi yang tersimpan. Peminjam dibaca melalui join ke tabel `peminjam`, sementara data aset dimuat melalui `AsetDAO`.

## Kendala
Tes integrasi membutuhkan PostgreSQL dan variabel `DB_URL`, `DB_USER`, serta `DB_PASSWORD`. Saat variabel `DB_URL` tidak tersedia, tes Minggu 11 dilewati oleh kondisi yang disediakan pada tes.

## Penggunaan AI
- Alat yang dipakai: Codex.
- Bagian yang dibantu AI: implementasi `JdbcAsetDAO`, `JdbcPeminjamanDAO`, dan draf catatan Minggu 11.
- Prompt utama: “kerjakan minggu 11”.
- Yang saya ubah atau tolak dari saran AI, dan alasannya: saya memilih mempertahankan satu tabel aset sesuai skema yang tersedia, memakai join untuk data peminjam, dan tetap mengambil aset melalui DAO agar akses data aset terpusat.
- Satu hal yang saya pahami lebih baik sekarang: parameter `PreparedStatement` memisahkan nilai input dari SQL, sedangkan try-with-resources memastikan koneksi, statement, dan hasil query ditutup otomatis.
