package models;

import java.util.ArrayList;

public class DataStore {
    private static final ArrayList<Kendaraan> listKendaraan = new ArrayList<>();

    public static void addKendaraan(Kendaraan k) {
        listKendaraan.add(k);
    }

    public static ArrayList<Kendaraan> getListKendaraan() {
        return listKendaraan;
    }
}