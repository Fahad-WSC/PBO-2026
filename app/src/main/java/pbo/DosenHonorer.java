package pbo;

public class DosenHonorer extends Karyawan {
    public double honorPerSKS;
    public int jumlahSKS;

    public DosenHonorer(String email, String password, boolean status, String nik, double honorPerSKS, int jumlahSKS) {
        super(email, password, status, UserType.DOSEN_HONORER, nik);
        this.honorPerSKS = honorPerSKS;
        this.jumlahSKS = jumlahSKS;
    }

    @Override
    public double hitungGaji() {
        return this.honorPerSKS * this.jumlahSKS;
    }
}