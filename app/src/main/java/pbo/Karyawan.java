package pbo;

public abstract class Karyawan extends User {
    public String nik;

    public Karyawan(String email, String password, boolean status, UserType type, String nik) {
        super(email, password, status, type);
        this.nik = nik;
    }

    public abstract double hitungGaji();
}
