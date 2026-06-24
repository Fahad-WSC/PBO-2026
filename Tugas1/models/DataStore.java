package models;

import java.util.ArrayList;
import java.util.List;

public class DataStore {
    public static List<Mahasiswa> listMahasiswa = new ArrayList<>();
    public static List<MataKuliah> listMataKuliah = new ArrayList<>();
    public static List<Registrasi> listRegistrasi = new ArrayList<>();
    public static List<Karyawan> listKaryawan = new ArrayList<>(); 

    static {
        // Data Dummy awal aplikasi berjalan
        Mahasiswa m1 = new Mahasiswa("Hans", "hans@pbo.com", "123", "Aktif", "1112048", 2024, 2028);
        listMahasiswa.add(m1);
        MataKuliah mk1 = new MataKuliah("IF101", "PBO", "Aktif", 3);
        listMataKuliah.add(mk1);
        listRegistrasi.add(new Registrasi(m1, mk1, 4.0));
    }
}