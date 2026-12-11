package id.ac.upb.asetpinjam.mahasiswa;

import static id.ac.upb.asetpinjam.TestSupport.pinjam;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

import id.ac.upb.asetpinjam.TestSupport;
import id.ac.upb.asetpinjam.config.Varian;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;
import org.junit.jupiter.api.Test;

class KeputusanMinggu09Test {

    @Test
    void diajukanTidakMenghabiskanKuotaLaptop() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(1);
        var peminjam = TestSupport.peminjam("P-1");
        jadwal.tambah(pinjam("pending", peminjam, TestSupport.laptop("L-1"), 8, 9));
        assertThatCode(() -> jadwal.ajukan(pinjam("baru", peminjam, TestSupport.laptop("L-2"), 8, 9)))
                .doesNotThrowAnyException();
    }

    @Test
    void ditolakDanDibatalkanTidakMenempatiJadwal() {
        for (StatusPeminjaman status : new StatusPeminjaman[]{StatusPeminjaman.DITOLAK, StatusPeminjaman.DIBATALKAN}) {
            JadwalPeminjaman jadwal = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);
            var lama = pinjam("lama", TestSupport.peminjam("P-1"), TestSupport.ruang("R-1"), 8, 10);
            lama.ubahStatus(StatusPeminjaman.DITOLAK);
            if (status == StatusPeminjaman.DIBATALKAN) {
                lama = pinjam("lama", TestSupport.peminjam("P-1"), TestSupport.ruang("R-1"), 8, 10);
                lama.ubahStatus(StatusPeminjaman.DISETUJUI);
                lama.ubahStatus(StatusPeminjaman.DIBATALKAN);
            }
            jadwal.tambah(lama);
            assertThatCode(() -> jadwal.ajukan(pinjam("baru", TestSupport.peminjam("P-2"), TestSupport.ruang("R-1"), 9, 11)))
                    .doesNotThrowAnyException();
        }
    }
}
