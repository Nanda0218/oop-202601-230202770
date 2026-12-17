package id.ac.upb.asetpinjam.mahasiswa;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import id.ac.upb.asetpinjam.denda.LayananDenda;
import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Ruang;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;

@Tag("week10")
class PatternMinggu10Test {

    @Test
    void factoryMenolakJumlahAtributRuangYangKeliru() {
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R", "Ruang"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R", "Ruang", "10", "ekstra"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void factoryMenolakJumlahAtributLaptopDanAlatLabYangKeliru() {
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.LAPTOP, "L", "Laptop", "spec"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.ALAT_LAB, "A", "Alat", "Lab"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void factoryMenolakKapasitasTidakValid() {
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R", "Ruang", "0"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R", "Ruang", "banyak"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void factoryMenolakTingkatRisikoYangTidakDikenal() {
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.ALAT_LAB, "A", "Alat", "Lab", "SANGAT_TINGGI"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void layananDendaMeneruskanAsetDanJumlahHariKeStrategi() {
        Aset aset = new Ruang("R", "Ruang", 10);
        LayananDenda layanan = new LayananDenda((diterima, hari) -> {
            assertThat(diterima).isSameAs(aset);
            assertThat(hari).isEqualTo(4);
            return 123L;
        });
        assertThat(layanan.hitung(aset, 4)).isEqualTo(123L);
    }

    @Test
    void layananDendaMeneruskanValidasiHariDariStrategi() {
        Aset aset = new Ruang("R", "Ruang", 10);
        LayananDenda layanan = new LayananDenda((a, hari) -> a.hitungDenda(hari));
        assertThatThrownBy(() -> layanan.hitung(aset, -1)).isInstanceOf(IllegalArgumentException.class);
    }
}
