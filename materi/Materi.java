package materi;

public class Materi {

    private String mataKuliah;
    private String namaMateri;
    private boolean selesai;

    protected String kategori = "Materi Pembelajaran";

    public Materi(String mataKuliah, String namaMateri) {
        this.mataKuliah = mataKuliah;
        this.namaMateri = namaMateri;
        this.selesai = false;
    }

    public String getMataKuliah() {
        return mataKuliah;
    }

    public void setMataKuliah(String mataKuliah) {
        this.mataKuliah = mataKuliah;
    }

    public String getNamaMateri() {
        return namaMateri;
    }

    public void setNamaMateri(String namaMateri) {
        this.namaMateri = namaMateri;
    }

    public boolean isSelesai() {
        return selesai;
    }

    public void setSelesai(boolean selesai) {
        this.selesai = selesai;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }
}