package pbodatabase.models;

public class krs {
    public Mahasiswa mhs;
    public mataKuliah mk;
    public double nilai;

    public krs(Mahasiswa mhs, mataKuliah mk, double nilai) {
        this.mhs = mhs;
        this.mk = mk;
        this.nilai = nilai;
    }

    public void print() {
        System.out.println(this.mhs.nama + " " + this.mk.nama + " Nilai: " + this.nilai);
    }
}