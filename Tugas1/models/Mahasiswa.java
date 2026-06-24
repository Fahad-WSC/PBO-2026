package models;

import java.util.List;

public class Mahasiswa extends User {
    public String nim;
    public int tahunMasuk;
    public int tahunKelulusan;

    public Mahasiswa(String nama, String email, String password, String status, String nim, int tahunMasuk, int tahunKelulusan) {
        super(nama, email, password, status, TypeUser.MAHASISWA);
        this.nim = nim;
        this.tahunMasuk = tahunMasuk;
        this.tahunKelulusan = tahunKelulusan;
    }

    public double hitungIP(List<Registrasi> listRegistrasi) {
        double totalBobot = 0;
        int totalSKS = 0;
        for (Registrasi reg : listRegistrasi) {
            if (reg.mahasiswa == this) {
                totalBobot += (reg.nilai * reg.mataKuliah.sks);
                totalSKS += reg.mataKuliah.sks;
            }
        }
        if (totalSKS == 0) return 0.0;
        return totalBobot / totalSKS; 
    }
}