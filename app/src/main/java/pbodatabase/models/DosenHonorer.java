package pbodatabase.models;

import pbodatabase.enums.UserStatus;
import pbodatabase.enums.UserType;

public class DosenHonorer extends Karyawan {
    public double honorPerSKS;
    public int jumlahSKS;

    public DosenHonorer(String email, String password, UserStatus status, String nik, double honorPerSKS, int jumlahSKS) {
        super(email, password, status, UserType.DOSEN_HONORER, nik);
        this.honorPerSKS = honorPerSKS;
        this.jumlahSKS = jumlahSKS;
    }

    @Override
    public double hitungGaji() {
        return honorPerSKS * jumlahSKS;
    }
}