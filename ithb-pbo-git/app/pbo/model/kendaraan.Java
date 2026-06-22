package model;
import enums.BahanBakar;
import enums.JenisKapal;
import enums.ModelMobil;
import enums.ModelMotor;
import enums.Penggunaan;

public abstract class kendaraan {
    public int nomorP;
    public int kapasitas;
    public BahanBakar bahanbakar;
    public JenisKapal jeniskapal;
    public ModelMobil modelmobil;
    public ModelMotor modelmotor;
    public Penggunaan penggunaan;

    public kendaraan(int nomorP, int kapasitas,BahanBakar bahanbakar,JenisKapal jeniskapal,ModelMobil modelmobil, ModelMotor modelmotor,Penggunaan penggunaan ) {
    this.nomorP = nomorP;
    this.kapasitas = kapasitas;
    this.bahanbakar = bahanbakar;
    this.jeniskapal = jeniskapal;
    this.modelmobil = modelmobil;
    this.modelmotor = modelmotor;
    this.penggunaan = penggunaan;
  }

  public abstract string getPrintDetail();

}