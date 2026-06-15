package pbo;

public class mataKuliah {
    public String kode;
    public String nama;
    public boolean status;
    public int sks;

    public mataKuliah(String kode, String nama, boolean status, int sks) {
        this.kode = kode;
        this.nama = nama;
        this.status = status;
        this.sks = sks;
    }

   public void print() {
        System.out.print("Kode: " + kode + " | Nama: " + nama + " | SKS: " + sks + " | Status: ");
        if (status == true) {
            System.out.println("Aktif");
        } else {
            System.out.println("Tidak Aktif");
        }
    }
}