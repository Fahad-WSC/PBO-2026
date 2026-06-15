package pbo;

public class DosenTetap extends Karyawan {
    public double gajiPokok;
    public double honorPerSKS;
    public int jumlahSKS;

    public DosenTetap(String email, String password, boolean status, String nik, double gajiPokok, double honorPerSKS, int jumlahSKS) {
        super(email, password, status, UserType.DOSEN_TETAP, nik);
        this.gajiPokok = gajiPokok;
        this.honorPerSKS = honorPerSKS;
        this.jumlahSKS = jumlahSKS;
    }

    @Override
    public double hitungGaji() {
        return this.gajiPokok + (this.honorPerSKS * this.jumlahSKS);
    }
}
