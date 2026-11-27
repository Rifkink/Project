package materi;

// Subclass teori dari materi
public class MateriTeori extends Materi {

    private int jumlahHalaman;

    public MateriTeori(String mataKuliah, String namaMateri, int jumlahHalaman) {
        super(mataKuliah, namaMateri);

        this.jumlahHalaman = jumlahHalaman;
        this.kategori = "Materi Teori";
    }

    public int getJumlahHalaman() {
        return jumlahHalaman;
    }

    public void setJumlahHalaman(int jumlahHalaman) {
        this.jumlahHalaman = jumlahHalaman;
    }
}