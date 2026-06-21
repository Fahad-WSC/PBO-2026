package pbodatabase.models;

import pbodatabase.enums.UserStatus;
import pbodatabase.enums.UserType;

public class Staff extends Karyawan {
    public double gajiPokok;

    public Staff(String email, String password, UserStatus status, String nik, double gajiPokok) {
        super(email, password, status, UserType.STAFF, nik);
        this.gajiPokok = gajiPokok;
    }

    @Override
    public double hitungGaji() {
        return gajiPokok;
    }
}