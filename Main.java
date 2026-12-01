public class Main {
    static String path_matakuliah = "./src/matakuliah.csv";  
    static String path_prasyarat = "./src/prasyarat.csv";  
    static String path_mhs = "./src/mhs_01.txt";
    static int jumlahMatkul = 37;

    public static void main(String[] args) {
        try {
            // o) Baca semua data dari file matakuliah, prasyarat, dan mhs.
            FileLoader.BarisMatakuliah[] daftarBarisMK = FileLoader.muatMatakuliah(path_matakuliah);
            FileLoader.BarisPrasyarat[] daftarBarisPrasyarat = FileLoader.muatPrasyarat(path_prasyarat);
            FileLoader.DataMahasiswa dataMhs = FileLoader.muatMahasiswa(path_prasyarat);

            // o) Inisialisasi graph  
            GraphKurikulum graph = new GraphKurikulum(daftarBarisMK.length);

            // o) Masukkan seluruh Matakuliah ke dalam Graph
            for (int i = 0; i < daftarBarisMK.length; i++) {
                FileLoader.BarisMatakuliah baris = daftarBarisMK[i];
                // :) Asumsi jika semester != 0 berarti MK wajib 
                boolean isWajib = (baris.semester > 0);
                MataKuliah mk = new MataKuliah(baris.kode, baris.nama, baris.sks, baris.jenisSemester,  isWajib);
                graph.tambahMK(mk);
            }

            // o) Masukkan relasi prasyarat
            for (int i = 0; i < daftarBarisPrasyarat.length; i++) {
                FileLoader.BarisPrasyarat baris = daftarBarisPrasyarat[i];
                graph.tambahPrasyarat(baris.matakuliah, baris.prasyarat);
            }

            // o) Tandai MK mahasiswa yang sudah lulus
            for (int i = 0; i < dataMhs.lulus.length; i++) {
                graph.tandaiLulus(dataMhs.lulus[i]);
            }

            // o) Cetak hasil rekomendasi KRS
            KrsPrinter.cetakHasil(graph, dataMhs.semesterBerikutnya);
        } catch (Exception e) {
            System.err.println("Gagal membaca file: " + e.getMessage());
        }
        
        
    }
}

// Dira Dien Saputro (255150200111057)