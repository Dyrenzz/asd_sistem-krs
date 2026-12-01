public class GraphKurikulum {
    private MataKuliah[] daftarMK;
    private boolean[][] adjMatrix;
    private int jumlahMK;

    public GraphKurikulum(int kapasitasAwal) {
        // TODO: inisialisasi daftarMK, adjMatrix, dan jumlahMK = 0
        int kapasitas = (kapasitasAwal > 0) ? kapasitasAwal : 10;
        this.daftarMK = new MataKuliah[kapasitas];
        this.adjMatrix = new boolean[kapasitas][kapasitas];
        this.jumlahMK = 0;
    }

    private void resize() {
        // TODO: gandakan kapasitas daftarMK dan adjMatrix (2x), lalu salin elemen lama secara manual
        int kapasitasBaru = daftarMK.length * 2;
        MataKuliah[] daftarBaru = new MataKuliah[kapasitasBaru];
        boolean[][] matrixBaru = new boolean[kapasitasBaru][kapasitasBaru];

        for (int i = 0; i < jumlahMK; i++) {
            daftarBaru[i] = daftarMK[i];
            for (int j = 0; j < jumlahMK; j++) {
                matrixBaru[i][j] = adjMatrix[i][j];
            }
        }

        this.daftarMK = daftarBaru;
        this.adjMatrix = matrixBaru;
    }

    public void tambahMK(MataKuliah mk) {
        // TODO: panggil resize() jika penuh, masukkan mk ke daftarMK[jumlahMK], lalu jumlahMK++
        if (mk == null) {
            return;
        }
        if (jumlahMK == daftarMK.length) {
            resize();
        }
        daftarMK[jumlahMK] = mk;
        jumlahMK++;
    }

    public int cariIndex(String kode) {
        // TODO: cari linear pada daftarMK[0..jumlahMK-1] dengan equalsIgnoreCase(kode.trim()), return -1 jika tidak ketemu
        if (kode == null) {
            return -1;
        }
        String target = kode.trim();
        for (int i = 0; i < jumlahMK; i++) {
            if (daftarMK[i].getKode().trim().equalsIgnoreCase(target)) {
                return i;
            }
        }
        return -1;
    }

    public void tambahPrasyarat(String kodeMK, String kodeSyarat) {
        // TODO: cari idxMK dan idxSyarat; jika keduanya != -1, set adjMatrix[idxMK][idxSyarat] = true
        int idxMK = cariIndex(kodeMK);
        int idxSyarat = cariIndex(kodeSyarat);
        if (idxMK != -1 && idxSyarat != -1) {
            adjMatrix[idxMK][idxSyarat] = true;
        }
    }

    public void tandaiLulus(String kodeMK) {
        // TODO: cari idx; jika != -1, set daftarMK[idx].setSudahLulus(true)
        int idx = cariIndex(kodeMK);
        if (idx != -1) {
            daftarMK[idx].setSudahLulus(true);
        }
    }

    public boolean isSemuaMkWajibLulus() {
        // TODO: cek semua MK wajib selain Skripsi ("SKR"/"SKRIPSI"); return false jika ada yang belum lulus
        for (int i = 0; i < jumlahMK; i++) {
            MataKuliah mk = daftarMK[i];
            String kode = mk.getKode().trim();
            if (kode.equalsIgnoreCase("SKR") || kode.equalsIgnoreCase("SKRIPSI")) {
                continue;
            }
            if (mk.isWajib() && !mk.isSudahLulus()) {
                return false;
            }
        }
        return true;
    }

    public boolean bisaDiambil(int indexMK, String targetSemester) {
        // TODO: cek belum lulus, ditawarkan di targetSemester (atau "Keduanya"), syarat khusus Skripsi, dan semua prasyarat lulus
        if (indexMK < 0 || indexMK >= jumlahMK || targetSemester == null) {
            return false;
        }

        MataKuliah mk = daftarMK[indexMK];

        // 1. Belum lulus
        if (mk.isSudahLulus()) {
            return false;
        }

        // 2. Ditawarkan di targetSemester atau "Keduanya"
        String sem = mk.getSemester().trim();
        if (!sem.equalsIgnoreCase(targetSemester.trim()) && !sem.equalsIgnoreCase("Keduanya")) {
            return false;
        }

        // 3. Syarat khusus Skripsi: semua MK wajib selain Skripsi harus sudah lulus
        String kode = mk.getKode().trim();
        if ((kode.equalsIgnoreCase("SKR") || kode.equalsIgnoreCase("SKRIPSI")) && !isSemuaMkWajibLulus()) {
            return false;
        }

        // 4. Semua prasyarat langsung harus sudah lulus
        for (int j = 0; j < jumlahMK; j++) {
            if (adjMatrix[indexMK][j] && !daftarMK[j].isSudahLulus()) {
                return false;
            }
        }

        return true;
    }

    public String getPrasyaratKurang(int indexMK) {
        // TODO: kumpulkan kode MK j dimana adjMatrix[indexMK][j] == true && !daftarMK[j].isSudahLulus(), pisahkan dengan ", "
        if (indexMK < 0 || indexMK >= jumlahMK) {
            return "";
        }

        StringBuilder hasil = new StringBuilder();
        for (int j = 0; j < jumlahMK; j++) {
            if (adjMatrix[indexMK][j] && !daftarMK[j].isSudahLulus()) {
                if (hasil.length() > 0) {
                    hasil.append(", ");
                }
                hasil.append(daftarMK[j].getKode());
            }
        }
        return hasil.toString();
    }

    public int getJumlahMK() {
        return jumlahMK;
    }

    public MataKuliah getMataKuliah(int index) {
        // TODO: kembalikan daftarMK[index]
        if (index < 0 || index >= jumlahMK) {
            return null;
        }
        return daftarMK[index];
    }
}

// Rizal Ghany Cahyadi (255150200111059)