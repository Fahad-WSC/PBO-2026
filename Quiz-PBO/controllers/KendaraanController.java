package controllers;

import models.*;
import java.util.ArrayList;

public class KendaraanController {

    public void tambahMotor(String nopol, String model) {
        Kendaraan motor = new Motor(nopol, model);
        DataStore.addKendaraan(motor);
    }

    public void tambahMobil(String nopol, String model, int kapasitas, BahanBakar bb) {
        Kendaraan mobil = new Mobil(nopol, model, kapasitas, bb);
        DataStore.addKendaraan(mobil);
    }

    public void tambahHelikopter(int kapasitas, PenggunaanHelikopter ph) {
        Kendaraan heli = new Helikopter(kapasitas, ph);
        DataStore.addKendaraan(heli);
    }

    public void tambahKapal(double lebar, double panjang, JenisKapal jk, int kapasitas) {
        Kendaraan kapal = new Kapal(lebar, panjang, jk, kapasitas);
        DataStore.addKendaraan(kapal);
    }

    public ArrayList<Kendaraan> dapatkanSemuaKendaraan() {
        return DataStore.getListKendaraan();
    }
}