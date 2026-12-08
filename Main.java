public class Main {
    public static void main(String[] args) {
        //code ini untuk  Membuat object dari subclass
        TugasKuliah tugasPbo = new TugasKuliah("Implementasi OOP Java", 3, "Pemrograman Berorientasi Objek", 4);
        TugasKuliah tugasBasisData = new TugasKuliah("Normalisasi ERD", 3, "Basis Data", 2);
         TugasKuliah tugasAgama = new TugasKuliah("Rukun Iman", 2, "PENDIDIKAN AGAMA", 1);
       
        //ini untuk menguji life cycle 
        tugasPbo.perbaruiStatus(StatusTugas.BELUM_DIMULAI);
        tugasPbo.perbaruiStatus(StatusTugas.SEDANG_DIKERJAKAN);

        tugasBasisData.perbaruiStatus(StatusTugas.BELUM_DIMULAI);

        tugasAgama.perbaruiStatus(StatusTugas.BELUM_DIMULAI);
        tugasAgama.perbaruiStatus(StatusTugas.SELESAI);
        tugasAgama.perbaruiStatus(StatusTugas.SEDANG_DIKERJAKAN); // ini tidak akan mengubah status karena sudah selesai

        tugasPbo.tampilkanInfo();
        tugasBasisData.tampilkanInfo();
        tugasAgama.tampilkanInfo();
        // Untuk Mengakses variabel static langsung lewat nama class
        System.out.println("Total aktivitas yang pernah dibuat: " + Aktivitas.totalAktivitas);
    }
}