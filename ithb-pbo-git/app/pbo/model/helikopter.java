package model;
import enums.Penggunaan;
public class helikopter extends kendaraan {

    public helikopter(int kapasitas, Penggunaan penggunaan) {
        super(kapasitas, penggunaan);
    }
     @Override
    public String getPrintDetail(){
        if(listHelikopter.isEmpty()){
            return "list kosong";
        } else {
            if(listHelikopter.kapasitas == 5){
                return listHelikopter;
            } else{
                return "Gaada yang sesuai";
            }
        }
    }
}
