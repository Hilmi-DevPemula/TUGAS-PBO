public class Aktivitas {
    protected String judul;
    protected int bobotSks;
    protected StatusTugas status;
    private boolean aktif; // hak akses private agar aman diubah lewat method

    public static int totalAktivitas = 0;

    public Aktivitas(String judul, int bobotSks) {
        this.judul = judul;
        this.bobotSks = bobotSks;
        this.status = StatusTugas.BELUM_DIMULAI;
        this.aktif = true;
        totalAktivitas++; // totalAktivitas akan bertambah setiap object dibuat
    }

    // Passing parameter berupa enum StatusTugas
    public void perbaruiStatus(StatusTugas statusBaru) {
        if (!aktif) {
            System.out.println("Aktivitas sudah tidak aktif.");
            return;
        }
        this.status = statusBaru;
        if (statusBaru == StatusTugas.SELESAI) {
            this.aktif = false;
        }
    }

    public void tampilkanInfo() {
        System.out.println("[" + status + "] " + judul + " (Bobot/SKS: " + bobotSks + ")");
    }
}