package models;

public class DosenHonorer extends Karyawan {
    public double honorPerSKS;
    public int totalSKSYangDiajar;

    public DosenHonorer(String nama, String email, String password, String status, String nik, double honorPerSKS, int totalSKS) {
        super(nama, email, password, status, TypeUser.DOSEN_HONORER, nik);
        this.honorPerSKS = honorPerSKS;
        this.totalSKSYangDiajar = totalSKS;
    }

    @Override
    public double hitungGaji() {
        return totalSKSYangDiajar * honorPerSKS;
    }
}