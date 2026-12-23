package id.ac.upb.asetpinjam.mahasiswa;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import id.ac.upb.asetpinjam.denda.LayananDenda;
import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.TingkatRisiko;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("week10")
class Minggu10Test {

    @Test
    void factoryMembuatRuang() {
        Aset aset = AsetFactory.buat(
                JenisAset.RUANG,
                "R-1",
                "Aula",
                "80");

        assertThat(aset).isInstanceOf(Ruang.class);
        assertThat(((Ruang) aset).getKapasitas()).isEqualTo(80);
    }

    @Test
    void factoryMembuatLaptop() {
        Aset aset = AsetFactory.buat(
                JenisAset.LAPTOP,
                "L-1",
                "Laptop",
                "i7/32GB",
                "INV-7");

        assertThat(aset).isInstanceOf(Laptop.class);
        assertThat(((Laptop) aset).getNomorInventaris()).isEqualTo("INV-7");
    }

    @Test
    void factoryMembuatAlatLab() {
        Aset aset = AsetFactory.buat(
                JenisAset.ALAT_LAB,
                "T-1",
                "Alat",
                "Lab Fisika",
                "TINGGI");

        assertThat(aset).isInstanceOf(AlatLab.class);
        assertThat(((AlatLab) aset).getLaboratorium()).isEqualTo("Lab Fisika");
        assertThat(((AlatLab) aset).getTingkatRisiko())
                .isEqualTo(TingkatRisiko.TINGGI);
    }

    @Test
    void factoryMenolakJenisNull() {
        assertThatThrownBy(
                () -> AsetFactory.buat(null, "X", "Aset"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void factoryMenolakJumlahAtributSalah() {
        assertThatThrownBy(
                () -> AsetFactory.buat(
                        JenisAset.RUANG,
                        "R-1",
                        "Aula"))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(
                () -> AsetFactory.buat(
                        JenisAset.LAPTOP,
                        "L-1",
                        "Laptop",
                        "hanya-satu"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void factoryMenolakKapasitasTidakAngka() {
        assertThatThrownBy(
                () -> AsetFactory.buat(
                        JenisAset.RUANG,
                        "R-1",
                        "Aula",
                        "banyak"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void factoryMenolakRisikoTidakValid() {
        assertThatThrownBy(
                () -> AsetFactory.buat(
                        JenisAset.ALAT_LAB,
                        "T-1",
                        "Alat",
                        "Lab Fisika",
                        "SANGAT-TINGGI"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void layananDendaMemakaiStrategiYangDisuntikkan() {
        Aset aset = new Ruang("R-1", "Aula", 10);

        LayananDenda layanan = new LayananDenda(
                (asetDenda, hari) -> 42L);

        assertThat(layanan.hitung(aset, 3)).isEqualTo(42L);
    }

    @Test
    void layananDendaMenolakStrategiNull() {
        assertThatThrownBy(() -> new LayananDenda(null))
                .isInstanceOf(IllegalArgumentException.class);
    }
}