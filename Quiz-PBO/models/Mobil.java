package models;

public class Mobil extends Kendaraan {
    private final String nomorPolisi;
    private final String model;
    private final int kapasitas;
    private final BahanBakar bahanBakar;
    private final int jumlahRoda;

    public Mobil(String nomorPolisi, String model, int kapasitas, BahanBakar bahanBakar) {
        this(nomorPolisi, model, kapasitas, bahanBakar, 4);
    }

    public Mobil(String nomorPolisi, String model, int kapasitas, BahanBakar bahanBakar, int jumlahRoda) {
        this.nomorPolisi = nomorPolisi;
        this.model = model;
        this.kapasitas = kapasitas;
        this.bahanBakar = bahanBakar;
        this.jumlahRoda = jumlahRoda;
    }

    public String getNomorPolisi() { return nomorPolisi; }
    public String getModel() { return model; }
    public int getKapasitas() { return kapasitas; }
    public BahanBakar getBahanBakar() { return bahanBakar; }
    public int getJumlahRoda() { return jumlahRoda; }

    @Override
    public String getPrintDetail() {
        String teksBahanBakar = "bensin";
        if (this.bahanBakar == BahanBakar.DIESEL) {
            teksBahanBakar = "diesel";
        }

        return "- Mobil " + model + " dengan nomor polisi " + nomorPolisi + 
               " punya " + jumlahRoda + " roda dan kapasitas " + kapasitas + 
               " orang menggunakan bahan bakar " + teksBahanBakar;
    }
}