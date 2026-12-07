public class TugasKuliah extends Aktivitas {
    private String mataKuliah;
    private int sisaHariDeadline; // type data int

    public TugasKuliah(String judul, int bobotSks, String mataKuliah, int sisaHariDeadline) {
        super(judul, bobotSks); // memanggil constructor superclass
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