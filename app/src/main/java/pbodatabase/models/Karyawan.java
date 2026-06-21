package pbodatabase.models;

import pbodatabase.enums.UserStatus;
import pbodatabase.enums.UserType;

public abstract class Karyawan extends User {
    public String nik;

    public Karyawan(String email, String password, UserStatus status, UserType type, String nik) {
        super(nik, "", email, password, status, type, "2026-01-01", null);
        this.nik = nik;
    }

    public abstract double hitungGaji();
}