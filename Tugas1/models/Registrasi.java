package models;

public class Registrasi {
    public Mahasiswa mahasiswa;
    public MataKuliah mataKuliah;
    public double nilai;

    public Registrasi(Mahasiswa mahasiswa, MataKuliah mataKuliah, double nilai) {
        this.mahasiswa = mahasiswa;
        this.mataKuliah = mataKuliah;
        this.nilai = nilai;
    }
}