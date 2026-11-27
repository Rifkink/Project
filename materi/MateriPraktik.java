package materi;

// Subclass praktik dari materi
public class MateriPraktik extends Materi {

    private String toolsPraktik;

    public MateriPraktik(String mataKuliah, String namaMateri, String toolsPraktik) {
        super(mataKuliah, namaMateri);

        this.toolsPraktik = toolsPraktik;
        this.kategori = "Materi Praktik";
    }

    public String getToolsPraktik() {
        return toolsPraktik;
    }

    public void setToolsPraktik(String toolsPraktik) {
        this.toolsPraktik = toolsPraktik;
    }
}