import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileLoader {
    public static class BarisMatakuliah {
        public final String kode, nama, jenisSemester; // jenisSemester: "ganjil"/"genap"/"keduanya"
        public final int sks, semester;
        BarisMatakuliah(String kode, String nama, int sks, int semester, String jenis) {
            this.kode = kode; this.nama = nama; this.sks = sks;
            this.semester = semester; this.jenisSemester = jenis;
        }
    }

    public static class BarisPrasyarat {
        public final String prasyarat, matakuliah; // sisi: prasyarat -> matakuliah
        BarisPrasyarat(String p, String m) { prasyarat = p; matakuliah = m; }
    }

    public static class DataMahasiswa {
        public final String semesterBerikutnya; // "ganjil" atau "genap"
        public final String[] lulus;            // kode MK yang sudah lulus
        DataMahasiswa(String s, String[] l) { semesterBerikutnya = s; lulus = l; }
    }

    // ===== API publik =====

    /** Membaca matakuliah.csv. Format salah -> IOException berisi nomor baris. */
    public static BarisMatakuliah[] muatMatakuliah(String path) throws IOException {
        String[] lines = bacaBaris(path);
        BarisMatakuliah[] out = new BarisMatakuliah[Math.max(lines.length - 1, 0)];
        int n = 0;
        for (int i = 1; i < lines.length; i++) { // baris 0 = header
            String[] f = pisah(lines[i], ';');
            if (f.length != 5)
                throw new IOException(path + ": baris " + (i + 1) + " harus punya 5 kolom, ditemukan " + f.length);
            int sks = keInt(f[2], path, i + 1, "sks");
            int sem = keInt(f[3], path, i + 1, "semester");
            String jenis = f[4].toLowerCase();
            if (!jenis.equals("ganjil") && !jenis.equals("genap") && !jenis.equals("keduanya"))
                throw new IOException(path + ": baris " + (i + 1) + " jenis semester tidak dikenal: '" + f[4] + "'");
            if (f[0].isEmpty())
                throw new IOException(path + ": baris " + (i + 1) + " kode MK kosong");
            out[n++] = new BarisMatakuliah(f[0].toUpperCase(), f[1], sks, sem, jenis);
        }
        return potong(out, n);
    }

    /** Membaca prasyarat.csv (kolom 1 = prasyarat, kolom 2 = MK yang mensyaratkan). */
    public static BarisPrasyarat[] muatPrasyarat(String path) throws IOException {
        String[] lines = bacaBaris(path);
        BarisPrasyarat[] out = new BarisPrasyarat[Math.max(lines.length - 1, 0)];
        int n = 0;
        for (int i = 1; i < lines.length; i++) {
            String[] f = pisah(lines[i], ';');
            if (f.length != 2 || f[0].isEmpty() || f[1].isEmpty())
                throw new IOException(path + ": baris " + (i + 1) + " harus berformat 'prasyarat;matakuliah'");
            out[n++] = new BarisPrasyarat(f[0].toUpperCase(), f[1].toUpperCase());
        }
        return potong(out, n);
    }

    /** Membaca mhs_xx.txt. Kunci tidak peka huruf besar/kecil; urutan baris bebas. */
    public static DataMahasiswa muatMahasiswa(String path) throws IOException {
        String[] lines = bacaBaris(path);
        String semester = null;
        String[] lulus = new String[0];
        boolean adaLulus = false;
        for (int i = 0; i < lines.length; i++) {
            int eq = lines[i].indexOf('=');
            if (eq < 0)
                throw new IOException(path + ": baris " + (i + 1) + " tidak berformat 'kunci=nilai'");
            String kunci = lines[i].substring(0, eq).trim().toLowerCase();
            String nilai = lines[i].substring(eq + 1).trim();
            if (kunci.equals("semester_berikutnya")) {
                semester = nilai.toLowerCase();
                if (!semester.equals("ganjil") && !semester.equals("genap"))
                    throw new IOException(path + ": semester_berikutnya harus ganjil/genap, ditemukan '" + nilai + "'");
            } else if (kunci.equals("lulus")) {
                adaLulus = true;
                lulus = nilai.isEmpty() ? new String[0] : pisah(nilai, ',');
                int n = 0;                       // buang elemen kosong (koma ganda/koma akhir)
                for (int k = 0; k < lulus.length; k++)
                    if (!lulus[k].isEmpty()) lulus[n++] = lulus[k].toUpperCase();
                lulus = potong(lulus, n);
            }
        }
        if (semester == null) throw new IOException(path + ": kunci semester_berikutnya tidak ditemukan");
        if (!adaLulus)        throw new IOException(path + ": kunci lulus tidak ditemukan");
        return new DataMahasiswa(semester, lulus);
    }

    // ===== Utilitas internal (manual) =====

    /** Membaca semua baris tak-kosong; trim membuang spasi, CR (CRLF), dan BOM di awal. */
    private static String[] bacaBaris(String path) throws IOException {
        String[] buf = new String[16];
        int n = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String s;
            while ((s = br.readLine()) != null) {
                s = s.replace("\uFEFF", "").trim();
                if (s.isEmpty()) continue;
                if (n == buf.length) buf = salin(buf, n * 2);
                buf[n++] = s;
            }
        }
        return potong(buf, n);
    }

    /** Pemecah string manual berdasarkan satu karakter pemisah; tiap bagian di-trim. */
    static String[] pisah(String s, char sep) {
        int cnt = 1;
        for (int i = 0; i < s.length(); i++) if (s.charAt(i) == sep) cnt++;
        String[] out = new String[cnt];
        int start = 0, k = 0;
        for (int i = 0; i <= s.length(); i++) {
            if (i == s.length() || s.charAt(i) == sep) {
                out[k++] = s.substring(start, i).trim();
                start = i + 1;
            }
        }
        return out;
    }

    private static int keInt(String s, String path, int baris, String kolom) throws IOException {
        try { return Integer.parseInt(s); }
        catch (NumberFormatException e) {
            throw new IOException(path + ": baris " + baris + " kolom " + kolom + " bukan angka: '" + s + "'");
        }
    }

    private static String[] salin(String[] a, int kapasitas) {
        String[] b = new String[kapasitas];
        for (int i = 0; i < a.length && i < kapasitas; i++) b[i] = a[i];
        return b;
    }

    private static String[] potong(String[] a, int n) { return salin(a, n); }

    private static BarisMatakuliah[] potong(BarisMatakuliah[] a, int n) {
        BarisMatakuliah[] b = new BarisMatakuliah[n];
        for (int i = 0; i < n; i++) b[i] = a[i];
        return b;
    }

    private static BarisPrasyarat[] potong(BarisPrasyarat[] a, int n) {
        BarisPrasyarat[] b = new BarisPrasyarat[n];
        for (int i = 0; i < n; i++) b[i] = a[i];
        return b;
    }
}
