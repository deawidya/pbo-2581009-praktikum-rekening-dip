public class ProsesAkhirBulan {

    // Dependency diberikan dari luar melalui constructor.
    private final Notifikasi notifikasi;

    public ProsesAkhirBulan(Notifikasi notifikasi) {
        this.notifikasi = notifikasi;
    }

    public void potongBiayaAdmin(Rekening[] semua) {
        for (Rekening r : semua) {
            int biaya = r.potongBiayaAdmin();

            String pesan = "biaya admin: "
                    + Rekening.formatRupiah(biaya);

            notifikasi.kirim(r.getNomor(), pesan);
        }
    }

    public void tambahBunga(BerBunga[] berbunga) {
        for (BerBunga b : berbunga) {
            int bunga = b.tambahBunga();

            String pesan = "bunga: "
                    + Rekening.formatRupiah(bunga);

            notifikasi.kirim(b.getNomor(), pesan);
        }
    }

    // Hanya menerima rekening yang bisa ditarik.
    public void autodebet(BisaDitarik[] semua, int jumlah) {
        for (BisaDitarik r : semua) {

            boolean berhasil = r.tarik(jumlah);

            String hasil = berhasil
                    ? Rekening.formatRupiah(jumlah)
                    : "gagal";

            String pesan = "autodebet: " + hasil;

            notifikasi.kirim(r.getNomor(), pesan);
        }
    }
}