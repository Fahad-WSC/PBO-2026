package pbodatabase.models;

import java.util.ArrayList;
import pbodatabase.enums.UserStatus;
import pbodatabase.enums.UserType;

public class Mahasiswa extends User {
    public String nim;
    public String kode_jurusan; 
    public int tahunMasuk;
    public int tahunKelulusan;
    public ArrayList<krs> listKrs = new ArrayList<>();

    public Mahasiswa(String nomor_induk, String nama, String email, String password, 
                     UserStatus status, String kode_jurusan, int tahunMasuk, int tahunKelulusan) {
        
        super(nomor_induk, nama, email, password, status, UserType.MAHASISWA, 
              String.valueOf(tahunMasuk) + "-01-01", String.valueOf(tahunKelulusan) + "-01-01");
        
        this.nim = nomor_induk;
        this.kode_jurusan = kode_jurusan;
        this.tahunMasuk = tahunMasuk;
        this.tahunKelulusan = tahunKelulusan;
    }

    public Mahasiswa(String nomor_induk, String nama, String email, String password, 
                     UserStatus status, UserType type, String tanggal_masuk, 
                     String tanggal_keluar, String kode_jurusan) {
        
        super(nomor_induk, nama, email, password, status, type, tanggal_masuk, tanggal_keluar);
        
        this.nim = nomor_induk;
        this.kode_jurusan = kode_jurusan;
        try {
            this.tahunMasuk = Integer.parseInt(tanggal_masuk.substring(0, 4));
        } catch (Exception e) {
            this.tahunMasuk = 2024;
        }
        try {
            this.tahunKelulusan = Integer.parseInt(tanggal_keluar.substring(0, 4));
        } catch (Exception e) {
            this.tahunKelulusan = 2028;
        }
    }

    public double hitungIP() {
        if (listKrs.isEmpty()) return 0.0;
        
        double totalNilai = 0;
        for (krs k : listKrs) {
            totalNilai += k.nilai;
        }
        return totalNilai / listKrs.size();
    }
}