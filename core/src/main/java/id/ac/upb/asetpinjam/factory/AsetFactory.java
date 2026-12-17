package id.ac.upb.asetpinjam.factory;

import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.TingkatRisiko;

/** Minggu 10: pola Factory. Satu pintu untuk membuat aset dari jenisnya. */
public final class AsetFactory {

    private AsetFactory() {
    }

    /**
     * Membuat aset sesuai jenis. Urutan atribut:
     * RUANG    : [kapasitas]
     * LAPTOP   : [spesifikasi, nomorInventaris]
     * ALAT_LAB : [laboratorium, tingkatRisiko (nama enum TingkatRisiko)]
     * Jumlah atribut salah, angka tidak valid, atau jenis null: IllegalArgumentException.
     */
    public static Aset buat(JenisAset jenis, String kode, String nama, String... atribut) {
        if (jenis == null) {
            throw new IllegalArgumentException("jenis aset wajib diisi");
        }
        if (atribut == null) {
            throw new IllegalArgumentException("atribut aset wajib diisi");
        }
        try {
            return switch (jenis) {
                case RUANG -> {
                    wajibJumlah(atribut, 1, jenis);
                    yield new Ruang(kode, nama, Integer.parseInt(atribut[0]));
                }
                case LAPTOP -> {
                    wajibJumlah(atribut, 2, jenis);
                    yield new Laptop(kode, nama, atribut[0], atribut[1]);
                }
                case ALAT_LAB -> {
                    wajibJumlah(atribut, 2, jenis);
                    yield new AlatLab(kode, nama, atribut[0], TingkatRisiko.valueOf(atribut[1]));
                }
            };
        } catch (NullPointerException | IllegalArgumentException e) {
            throw new IllegalArgumentException("atribut tidak valid untuk jenis aset " + jenis, e);
        }
    }

    private static void wajibJumlah(String[] atribut, int jumlah, JenisAset jenis) {
        if (atribut.length != jumlah) {
            throw new IllegalArgumentException("jenis " + jenis + " membutuhkan " + jumlah + " atribut");
        }
    }
}
