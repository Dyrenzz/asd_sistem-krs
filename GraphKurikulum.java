public class GraphKurikulum {
    private MataKuliah[] daftarMK;
    private boolean[][] adjMatrix;
    private int jumlahMK;

    public GraphKurikulum(int kapasitasAwal) {
        // TODO: inisialisasi daftarMK, adjMatrix, dan jumlahMK = 0
    }

    private void resize() {
        // TODO: gandakan kapasitas daftarMK dan adjMatrix (2x), lalu salin elemen lama secara manual
    }

    public void tambahMK(MataKuliah mk) {
        // TODO: panggil resize() jika penuh, masukkan mk ke daftarMK[jumlahMK], lalu jumlahMK++
    }

    public int cariIndex(String kode) {
        // TODO: cari linear pada daftarMK[0..jumlahMK-1] dengan equalsIgnoreCase(kode.trim()), return -1 jika tidak ketemu
        return -1;
    }

    public void tambahPrasyarat(String kodeMK, String kodeSyarat) {
        // TODO: cari idxMK dan idxSyarat; jika keduanya != -1, set adjMatrix[idxMK][idxSyarat] = true
    }

    public void tandaiLulus(String kodeMK) {
        // TODO: cari idx; jika != -1, set daftarMK[idx].setSudahLulus(true)
    }

    public boolean isSemuaMkWajibLulus() {
        // TODO: cek semua MK wajib selain Skripsi ("SKR"/"SKRIPSI"); return false jika ada yang belum lulus
        return false;
    }

    public boolean bisaDiambil(int indexMK, String targetSemester) {
        // TODO: cek belum lulus, ditawarkan di targetSemester (atau "Keduanya"), syarat khusus Skripsi, dan semua prasyarat lulus
        return false;
    }

    public String getPrasyaratKurang(int indexMK) {
        // TODO: kumpulkan kode MK j dimana adjMatrix[indexMK][j] == true && !daftarMK[j].isSudahLulus(), pisahkan dengan ", "
        return "";
    }

    public int getJumlahMK() {
        // TODO: kembalikan jumlahMK
        return 0;
    }

    public MataKuliah getMataKuliah(int index) {
        // TODO: kembalikan daftarMK[index]
        return null;
    }
}
