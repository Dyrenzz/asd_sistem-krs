public class KrsPrinter {

    public static void cetakHasil(GraphKurikulum graph, String semesterBerikutnya) {
        int jumlahMK = graph.getJumlahMK();

        // Hitung lebar kolom agar perataan rapi untuk nama MK pendek maupun panjang
        int maxKode = 4;
        int maxNama = 20;
        for (int i = 0; i < jumlahMK; i++) {
            if (graph.bisaDiambil(i, semesterBerikutnya)) {
                MataKuliah mk = graph.getMataKuliah(i);
                if (mk.getKode().length() > maxKode) {
                    maxKode = mk.getKode().length();
                }
                if (mk.getNama().length() > maxNama) {
                    maxNama = mk.getNama().length();
                }
            }
        }

        // Daftar MK yang bisa diambil
        System.out.println("Daftar MK yang bisa diambil:");
        String formatBaris = "%2d. %-" + (maxKode + 1) + "s %-" + (maxNama + 2) + "s %d SKS%n";
        int nomor = 1;
        for (int i = 0; i < jumlahMK; i++) {
            if (graph.bisaDiambil(i, semesterBerikutnya)) {
                MataKuliah mk = graph.getMataKuliah(i);
                System.out.printf(formatBaris, nomor++, mk.getKode(), mk.getNama(), mk.getSks());
            }
        }
        if (nomor == 1) {
            System.out.println("(Tidak ada MK yang bisa diambil)");
        }

        System.out.println();

        // Daftar MK yang belum bisa diambil semester depan
        System.out.println("Daftar MK yang belum bisa diambil semester depan:");
        boolean adaBelumBisa = false;
        for (int i = 0; i < jumlahMK; i++) {
            MataKuliah mk = graph.getMataKuliah(i);
            if (mk.isSudahLulus()) {
                continue;
            }
            if (!ditawarkanDiSemester(mk, semesterBerikutnya)) {
                continue;
            }
            if (graph.bisaDiambil(i, semesterBerikutnya)) {
                continue;
            }

            adaBelumBisa = true;
            String prasyaratKurang = graph.getPrasyaratKurang(i);
            boolean adaPrasyaratKurang = prasyaratKurang != null && !prasyaratKurang.isEmpty();

            if (isSkripsi(mk) && !graph.isSemuaMkWajibLulus()) {
                if (adaPrasyaratKurang) {
                    System.out.println(mk.getKode() + ": belum lulus semua MK wajib, " + prasyaratKurang);
                } else {
                    System.out.println(mk.getKode() + ": belum lulus semua MK wajib");
                }
            } else {
                System.out.println(mk.getKode() + ": belum lulus " + (adaPrasyaratKurang ? prasyaratKurang : "-"));
            }
        }
        if (!adaBelumBisa) {
            System.out.println("(Semua MK yang ditawarkan semester depan sudah bisa diambil)");
        }
    }

    private static boolean ditawarkanDiSemester(MataKuliah mk, String targetSemester) {
        String sem = mk.getSemester();
        return sem.equalsIgnoreCase(targetSemester) || sem.equalsIgnoreCase("Keduanya");
    }

    private static boolean isSkripsi(MataKuliah mk) {
        String kode = mk.getKode();
        return kode.equalsIgnoreCase("SKR") || kode.equalsIgnoreCase("SKRIPSI");
    }
}

// Aditya Rajadana Hernadi (255150200111006)