package pbo;
import java.util.ArrayList;

public class Mahasiswa extends User {
    public String nim;
    public String nama;
    public int tahunMasuk;
    public int tahunKelulusan;

    public Mahasiswa(String email, String password, boolean status, String nim, String nama, int tahunMasuk, int tahunKelulusan) {
        super(email, password, status, UserType.MAHASISWA);
        this.nim = nim;
        this.nama = nama;
        this.tahunMasuk = tahunMasuk;
        this.tahunKelulusan = tahunKelulusan;
    }

    public void hitungIP(ArrayList<krs> daftarKRS) {
        double totalBobotNilai = 0;
        int totalSKS = 0;

        for (int i = 0; i < daftarKRS.size(); i++) {
            krs k = daftarKRS.get(i);
            if (k.mhs.nim.equals(this.nim)) {
                totalBobotNilai = totalBobotNilai + (k.nilai * k.mk.sks);
                totalSKS = totalSKS + k.mk.sks;
            }
        }
        
        if (totalSKS > 0) {
            double ipKalkulasi = (totalBobotNilai / totalSKS) / 25.0; 
            System.out.println("IP Kumulatif: " + ipKalkulasi);
        } else {
            System.out.println("Mahasiswa belum mengambil KRS atau nilai belum diinput.");
        }
    }

    public void print() {
        System.out.print("NIM: " + nim + "Nama: " + nama + "Tahun Masuk: " + tahunMasuk + "Status: ");
        if (status == true) {
            System.out.println("Aktif");
        } else {
            System.out.println("Tidak Aktif");
        }
    }
}