package models;

public abstract class Karyawan extends User {
    public String nik;

    public Karyawan(String nama, String email, String password, String status, TypeUser type, String nik) {
        super(nama, email, password, status, type);
        this.nik = nik;
    }

    public abstract double hitungGaji();
}