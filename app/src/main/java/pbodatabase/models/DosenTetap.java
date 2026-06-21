package pbodatabase.models;

import pbodatabase.enums.UserStatus;
import pbodatabase.enums.UserType;

public class DosenTetap extends Karyawan {
    public double gajiPokok;
    public double honorPerSKS;
    public int jumlahSKS;

    public DosenTetap(String email, String password, UserStatus status, String nik, double gajiPokok, double honorPerSKS, int jumlahSKS) {
        super(email, password, status, UserType.DOSEN_TETAP, nik);
        this.gajiPokok = gajiPokok;
        this.honorPerSKS = honorPerSKS;
        this.jumlahSKS = jumlahSKS;
    }

    @Override
    public double hitungGaji() {
        return gajiPokok + (honorPerSKS * jumlahSKS);
    }
}