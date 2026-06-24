package models;

public class Motor extends Kendaraan {
    private final String nomorPolisi;
    private final String model;
    private final int jumlahRoda;
    private final int kapasitas;

    public Motor(String nomorPolisi, String model) {
        this(nomorPolisi, model, 2, 2);
    }

    public Motor(String nomorPolisi, String model, int jumlahRoda, int kapasitas) {
        this.nomorPolisi = nomorPolisi;
        this.model = model;
        this.jumlahRoda = jumlahRoda;
        this.kapasitas = kapasitas;
    }

    public String getNomorPolisi() { return nomorPolisi; }
    public String getModel() { return model; }
    public int getJumlahRoda() { return jumlahRoda; }
    public int getKapasitas() { return kapasitas; }

    @Override
    public String getPrintDetail() {
        return "- Motor " + model + " dengan nomor polisi " + nomorPolisi + 
               " punya " + jumlahRoda + " roda dan punya kapasitas " + kapasitas + " orang.";
    }
}