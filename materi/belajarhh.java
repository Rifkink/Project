
package materi;

import java.util.*;

public class belajarhh {
    static Scanner input = new Scanner(System.in);
    static final int MAKS = 100;
    static Materi[] daftarMateri = new Materi[MAKS];
    static int jumlah = 0;

    // Menambahkan materi
    static void tambahMateri() {
        if (jumlah >= MAKS) {
            System.out.println("Daftar materi penuh!");
            return;
        }

        System.out.println("\nPilih Jenis Materi:");
        System.out.println("1. Materi Teori");
        System.out.println("2. Materi Praktik");
        System.out.print("Pilihan jenis (1-2): ");
        int jenis = input.nextInt();
        input.nextLine();

        if (jenis != 1 && jenis != 2) {
            System.out.println("Jenis materi tidak valid!");
            return;
        }

        System.out.print("Nama mata kuliah: ");
        String mataKuliah = input.nextLine();

        System.out.print("Nama materi: ");
        String namaMateri = input.nextLine();

        if (jenis == 1) {
            System.out.print("Jumlah halaman modul: ");
            int halaman = input.nextInt();
            input.nextLine();

            daftarMateri[jumlah] =
                new MateriTeori(mataKuliah, namaMateri, halaman);
        } else {
            System.out.print("Tools/Software praktik: ");
            String tools = input.nextLine();

            daftarMateri[jumlah] =
                new MateriPraktik(mataKuliah, namaMateri, tools);
        }

        jumlah++;
        System.out.println("Materi berhasil ditambahkan!");
    }

    // Menampilkan semua materi
    static void lihatMateri() {
        if (jumlah == 0) {
            System.out.println("Belum ada materi.");
            return;
        }

        System.out.println("\n========== DAFTAR MATERI ==========");

        for (int i = 0; i < jumlah; i++) {
            Materi m = daftarMateri[i];

            System.out.println("\nNomor       : " + (i + 1));
            System.out.println("Kategori    : " + m.getKategori());
            System.out.println("Mata Kuliah : " + m.getMataKuliah());
            System.out.println("Materi      : " + m.getNamaMateri());

            if (m instanceof MateriTeori) {
                MateriTeori teori = (MateriTeori) m;
                System.out.println("Detail      : "
                    + teori.getJumlahHalaman() + " Halaman");

            } else if (m instanceof MateriPraktik) {
                MateriPraktik praktik = (MateriPraktik) m;
                System.out.println("Detail      : Tools - "
                    + praktik.getToolsPraktik());
            }

            System.out.println("Status      : "
                + (m.isSelesai() ? "Selesai" : "Belum selesai"));

            System.out.println("-----------------------------------");
        }
    }

    // Menandai materi selesai
    static void tandaiSelesai() {
        if (jumlah == 0) {
            System.out.println("Belum ada materi.");
            return;
        }

        int nomor = 0;

        System.out.println("------------------------------------");
        System.out.println("\n====== MATERI BELUM SELESAI ======");
        System.out.println("------------------------------------");

        for (int i = 0; i < jumlah; i++) {
            if (!daftarMateri[i].isSelesai()) {
                System.out.println(++nomor + ". ["
                    + daftarMateri[i].getKategori() + "] "
                    + daftarMateri[i].getMataKuliah() + " - "
                    + daftarMateri[i].getNamaMateri());
            }
        }

        if (nomor == 0) {
            System.out.println("Semua materi sudah selesai!");
            return;
        }

        System.out.print("Pilih nomor materi: ");
        int pilihan = input.nextInt();
        input.nextLine();

        nomor = 0;

        for (int i = 0; i < jumlah; i++) {
            if (!daftarMateri[i].isSelesai() && ++nomor == pilihan) {
                daftarMateri[i].setSelesai(true);
                System.out.println("Materi berhasil diselesaikan!");
                return;
            }
        }

        System.out.println("Nomor tidak valid.");
    }

    // Menu daftar materi
    static void menuDaftarMateri() {
        System.out.println("\n========== DAFTAR MATERI ==========");
        System.out.println("1. Tandai Materi Selesai");
        System.out.println("2. Lihat Semua Materi");
        System.out.println("0. Kembali ke Menu Utama");
        System.out.println("===================================");
        System.out.print("Pilih menu: ");

        int pilihan = input.nextInt();
        input.nextLine();

        switch (pilihan) {
            case 1:
                tandaiSelesai();
                break;
            case 2:
                lihatMateri();
                break;
            case 0:
                break;
            default:
                System.out.println("Pilihan tidak tersedia.");
        }
    }

    // Laporan belajar
    static void laporanBelajar() {
        int totalSelesai = 0;

        for (int i = 0; i < jumlah; i++) {
            if (daftarMateri[i].isSelesai()) {
                totalSelesai++;
            }
        }

        double progres = jumlah > 0
            ? (double) totalSelesai / jumlah * 100 : 0;

        System.out.println("\n========== LAPORAN BELAJAR ==========");
        System.out.println("Total Materi   : " + jumlah);
        System.out.println("Materi Selesai : " + totalSelesai);
        System.out.println("Belum Selesai  : " + (jumlah - totalSelesai));
        System.out.printf("Progres Belajar: %.2f%%%n", progres);
        System.out.println("=====================================");
    }

    // Program utama
    public static void main(String[] args) {
        int pilihan;

        do {
            System.out.println("\n=====================================");
            System.out.println("   SISTEM MANAJEMEN PEMBELAJARAN");
            System.out.println("=====================================");
            System.out.println("1. Tambah Materi");
            System.out.println("2. Daftar Materi");
            System.out.println("3. Laporan Belajar");
            System.out.println("0. Keluar");
            System.out.println("=====================================");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    tambahMateri();
                    break;
                case 2:
                    menuDaftarMateri();
                    break;
                case 3:
                    laporanBelajar();
                    break;
                case 0:
                    System.out.println("Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilihan != 0);

        input.close();
    }
}
