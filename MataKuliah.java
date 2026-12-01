public class MataKuliah {
    private String kode;
    private String nama;
    private int sks;
    private String semester;
    private boolean isWajib;
    private boolean sudahLulus;

    public MataKuliah(String kode, String nama, int sks, String semester, boolean isWajib) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
        this.semester = semester;
        this.isWajib = isWajib;
        this.sudahLulus = false;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public int getSks() {
        return sks;
    }

    public String getSemester() {
        return semester;
    }

    public boolean isWajib() {
        return isWajib;
    }

    public boolean isSudahLulus() {
        return sudahLulus;
    }

    public void setSudahLulus(boolean sudahLulus) {
        this.sudahLulus = sudahLulus;
    }
}

// Aditya Rajadana Hernadi (255150200111006)