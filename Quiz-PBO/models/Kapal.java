package models;

public class Kapal extends Kendaraan {
    private final double lebar;
    private final double panjang;
    private final JenisKapal jenis;
    private final int kapasitas;

    public Kapal(double lebar, double panjang, JenisKapal jenis, int kapasitas) {
        this.lebar = lebar;
        this.panjang = panjang;
        this.jenis = jenis;
        this.kapasitas = kapasitas;
    }

    public Kapal(int lebar, int panjang, JenisKapal jenis, int kapasitas) {
        this.lebar = (double) lebar;
        this.panjang = (double) panjang;
        this.jenis = jenis;
        this.kapasitas = kapasitas;
    }

    public double getLebar() { return lebar; }
    public double getPanjang() { return panjang; }
    public JenisKapal getJenis() { return jenis; }
    public int getKapasitas() { return kapasitas; }

    @Override
    public String getPrintDetail() {
        String teksJenis = "layar";
        if (this.jenis == JenisKapal.MESIN) {
            teksJenis = "mesin";
        }

        int lebarInt = (int) this.lebar;
        int panjangInt = (int) this.panjang;

        return "- Kapal " + teksJenis + " dengan lebar " + lebarInt + " meter dan panjang " + 
               panjangInt + " meter punya kapasitas " + kapasitas + " orang";
    }
}