package models;

public class DosenTetap extends Karyawan implements Tunjangan {
    public double gajiPokok;
    public double honorPerSKS;
    public int totalSKSYangDiajar;

    public DosenTetap(String nama, String email, String password, String status, String nik, double gajiPokok, double honorPerSKS, int totalSKS) {
        super(nama, email, password, status, TypeUser.DOSEN_TETAP, nik);
        this.gajiPokok = gajiPokok;
        this.honorPerSKS = honorPerSKS;
        this.totalSKSYangDiajar = totalSKS;
    }

    @Override
    public double hitungGaji() {
        return gajiPokok + (totalSKSYangDiajar * honorPerSKS) + hitungTunjangan();
    }

    @Override
    public double hitungTunjangan() {
        return gajiPokok * PERSEN_TUNJANGAN_DOSEN; 
    }
}