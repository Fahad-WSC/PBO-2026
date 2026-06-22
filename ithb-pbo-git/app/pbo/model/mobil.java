package model;
import enums.ModelMobil;
import enums.BahanBakar;
public class mobil extends kendaraan {

    public mobil(String nomorP, ModelMobil modelmobil, int kapasitas, BahanBakar bahanbakar) {
        super(nomorP, modelmobil, kapasitas, bahanbakar);
    }
    @Override
    public String getPrintDetail(){
        if(listMobil.isEmpty()){
            return "list kosong";
        } else {
            if(listMobil.modelmobil == teana && listMobil.nomorP == "A1234XZ" && listMobil.kapasitas == 5){
                return listMobil.modelmobil + " " + listMobil.nomorP + " " + listMobil.kapasitas;
            } else{
                return "Gaada yang sesuai";
            }
        }
    }
}
