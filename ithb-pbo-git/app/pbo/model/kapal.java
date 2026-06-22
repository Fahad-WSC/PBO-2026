package model;
import enums.JenisKapal;
public class kapal extends kendaraan {
    public int lebar;
    public int panjang;

    public kapal(int lebar, int panjang , JenisKapal jeniskapal, int kapasitas) {
        super(lebar, panjang, jeniskapal, kapasitas);
        this.lebar = lebar;
        this.panjang= panjang;
    }   
    @Override
    public String getPrintDetail(){
        if(listKapal.isEmpty()){
            return "list kosong";
        } else {
            if(listKapal.jeniskapal == layar && listKapal.lebar == 2 && listKapal.panjang == 5 && listKapal.kapasitas == 5 ){
                return listKapal.jeniskapal + " " + listKapal.lebar + listKapal.panjang + listKapal.kapasitas;
            } else{
                return "Gaada yang sesuai";
            }
        }
    }
}
