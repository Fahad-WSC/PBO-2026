package models;

public class MataKuliah {
    public String kode;
    public String nama;
    public String status;
    public int sks;

    public MataKuliah(String kode, String nama, String status, int sks) {
        this.kode = kode;
        this.nama = nama;
        this.status = status;
        this.sks = sks;
    }
}