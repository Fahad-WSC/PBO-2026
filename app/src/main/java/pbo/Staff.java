package pbo;

public class Staff extends Karyawan {
    public double gajiPokok;

    public Staff(String email, String password, boolean status, String nik, double gajiPokok) {
        super(email, password, status, UserType.STAFF, nik);
        this.gajiPokok = gajiPokok;
    }

    @Override
    public double hitungGaji() {
        return this.gajiPokok;
    }
}