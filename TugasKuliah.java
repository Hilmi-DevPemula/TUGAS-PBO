public class TugasKuliah extends Aktivitas {
    private String mataKuliah;
    private int sisaHariDeadline;

    public TugasKuliah(String judul, int bobotSks, String mataKuliah, int sisaHariDeadline) {
        super(judul, bobotSks); 
        // ini untuk nmemanggil constructor superclass
        this.mataKuliah = mataKuliah;
        this.sisaHariDeadline = sisaHariDeadline;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println(
            "Tugas [" + mataKuliah + "] - " + judul +
            " | Deadline: " + sisaHariDeadline + " hari lagi" +
            " | Status: " + status
        );
    }
}