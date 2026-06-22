package model;
import enums.ModelMotor;
public class motor extends kendaraan {

    public motor(String nomorP, ModelMotor modelmotor) {
    super(nomorP,modelmotor);
        
    }
    @Override
    public String getPrintDetail(){
        if(listMobil.isEmpty()){
            return "list kosong";
        } else {
            if(listMotor.modelmotor == kharisma && listMotor.nomorP == "D1234AZ" && listMotor.kapasitas == 2){
                return listMotor.modelmobil + " " + listMotor.nomorP + " " + listMotor.kapasitas;
            } else{
                return "Gaada yang sesuai";
            }
        }
    }
}
