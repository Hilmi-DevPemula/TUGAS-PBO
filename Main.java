public class Main {
    public static void main(String[] args) {
        // Membuat object dari subclass (pewarisan + constructor)
        TugasKuliah tugasPbo = new TugasKuliah("Implementasi OOP Java", 3, "Pemrograman Berorientasi Objek", 4);
        TugasKuliah tugasBasisData = new TugasKuliah("Normalisasi ERD", 3, "Basis Data", 2);
        
        // Menguji life cycle melalui passing parameter
        tugasPbo.perbaruiStatus(StatusTugas.SEDANG_DIKERJAKAN);
        tugasPbo.perbaruiStatus(StatusTugas.SELESAI);

        tugasBasisData.perbaruiStatus(StatusTugas.BELUM_DIMULAI);

        tugasPbo.tampilkanInfo();
        tugasBasisData.tampilkanInfo();

        // Mengakses variabel static langsung lewat nama class
        System.out.println("Total aktivitas yang pernah dibuat: " + Aktivitas.totalAktivitas);
    }
}