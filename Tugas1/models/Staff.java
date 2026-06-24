package models;

public class Staff extends Karyawan {
    public double gajiPokok;

    public Staff(String nama, String email, String password, String status, String nik, double gajiPokok) {
        super(nama, email, password, status, TypeUser.STAFF, nik);
        this.gajiPokok = gajiPokok;
    }

    @Override
    public double hitungGaji() {
        return gajiPokok;
    }
}