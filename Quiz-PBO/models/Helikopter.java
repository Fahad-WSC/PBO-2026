package models;

public class Helikopter extends Kendaraan {
    private final int kapasitas;
    private final PenggunaanHelikopter penggunaan;

    public Helikopter(int kapasitas, PenggunaanHelikopter penggunaan) {
        this.kapasitas = kapasitas;
        this.penggunaan = penggunaan;
    }

    public Helikopter(int kapasitas, String tipeDummy, PenggunaanHelikopter penggunaan) {
        this.kapasitas = kapasitas;
        this.penggunaan = penggunaan;
    }

    public int getKapasitas() { return kapasitas; }
    public PenggunaanHelikopter getPenggunaan() { return penggunaan; }

    @Override
    public String getPrintDetail() {
        String teksPenggunaan = "komersil";
        if (this.penggunaan == PenggunaanHelikopter.MILITER) {
            teksPenggunaan = "militer";
        }

        return "- Helikopter " + teksPenggunaan + " dengan kapasitas " + kapasitas + " orang";
    }
}