public class BankSolid {
    public static void main(String[] args) {

        // Membuat objek rekening.
        Tabungan ani = new Tabungan(
                "101", "Ani", 1000000, 2.5);

        Tabungan citra = new Tabungan(
                "102", "Citra", 300000, 2.0);

        Giro budi = new Giro(
                "201", "Budi", 200000, 500000);

        Deposito dewi = new Deposito(
                "301", "Dewi", 5000000, 4.0);

        // Semua rekening digunakan untuk laporan dan biaya admin.
        Rekening[] semua = {
                ani, citra, budi, dewi
        };

        // Hanya rekening berbunga yang mendapat bunga.
        BerBunga[] berbunga = {
                ani, citra, dewi
        };

        // Hanya rekening yang bisa ditarik yang mendapat autodebet.
        BisaDitarik[] bisaDitarik = {
                ani, citra, budi
        };

        // Membuat objek notifikasi.
        Notifikasi notifikasi = new EmailNotifikasi();

        // Dependency diberikan melalui constructor.
        ProsesAkhirBulan proses =
                new ProsesAkhirBulan(notifikasi);

        LaporanBank laporan = new LaporanBank();

        laporan.cetakDaftar(
                "========== REKENING AWAL ==========",
                semua);

        System.out.println();
        System.out.println("========== AKHIR BULAN ============");

        proses.potongBiayaAdmin(semua);
        proses.tambahBunga(berbunga);
        proses.autodebet(bisaDitarik, 50000);

        System.out.println();

        laporan.cetakDaftar(
                "========== REKENING AKHIR =========",
                semua);

        laporan.cetakTotal(semua);
    }
}