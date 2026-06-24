package controllers;

import models.*;
import views.AkademikView;

public class AkademikController {
    private AkademikView view;

    public AkademikController(AkademikView view) {
        this.view = view;
    }

    public void start() {
        int menu;
        do {
            menu = view.tampilkanMenuUtama();
            switch (menu) {
                case 1: prosesMenuKaryawan(); break;
                case 2: prosesMenuMahasiswa(); break;
            }
        } while (menu != 0);
    }

    private void prosesMenuKaryawan() {
        int opsi = view.tampilkanSubMenuKaryawan();
        view.inputString(""); // Clear buffer

        if (opsi == 1) {
            view.cetakKaryawan(DataStore.listKaryawan);
        } 
        else if (opsi == 2) {
            String nama = view.inputString("Nama");
            String email = view.inputString("Email");
            String pass = view.inputString("Password");
            String status = view.inputString("Status");
            String nik = view.inputString("NIK");
            
            view.cetakPesan("Jenis: 1. Dosen Tetap | 2. Dosen Honorer | 3. Staff");
            int jenis = view.inputInt("Pilih Jenis");

            if (jenis == 1) {
                double gapok = view.inputDouble("Gaji Pokok");
                double honor = view.inputDouble("Honor per SKS");
                int sks = view.inputInt("Total SKS diajar");
                DataStore.listKaryawan.add(new DosenTetap(nama, email, pass, status, nik, gapok, honor, sks));
            } else if (jenis == 2) {
                double honor = view.inputDouble("Honor per SKS");
                int sks = view.inputInt("Total SKS diajar");
                DataStore.listKaryawan.add(new DosenHonorer(nama, email, pass, status, nik, honor, sks));
            } else if (jenis == 3) {
                double gapok = view.inputDouble("Gaji Pokok");
                DataStore.listKaryawan.add(new Staff(nama, email, pass, status, nik, gapok));
            }
            view.cetakPesan("Karyawan Berhasil Ditambahkan!");
        } 
        else if (opsi == 3) {
            String cariNik = view.inputString("Masukkan NIK Karyawan yang ingin diedit");
            for (Karyawan k : DataStore.listKaryawan) {
                if (k.nik.equals(cariNik)) {
                    k.nama = view.inputString("Nama Baru");
                    k.status = view.inputString("Status Baru");
                    view.cetakPesan("Berhasil diubah!");
                    return;
                }
            }
            view.cetakPesan("Karyawan tidak ditemukan.");
        } 
        else if (opsi == 4) {
            String cariNik = view.inputString("Masukkan NIK Karyawan yang ingin didelete");
            DataStore.listKaryawan.removeIf(k -> k.nik.equals(cariNik));
            view.cetakPesan("Proses delete selesai.");
        } 
        else if (opsi == 5) {
            String cariNik = view.inputString("Masukkan NIK Karyawan");
            for (Karyawan k : DataStore.listKaryawan) {
                if (k.nik.equals(cariNik)) {
                    view.cetakPesan("Gaji total " + k.nama + " [" + k.type + "] adalah: Rp " + k.hitungGaji());
                    return;
                }
            }
            view.cetakPesan("NIK tidak terdaftar.");
        }
    }

    private void prosesMenuMahasiswa() {
        int opsi = view.tampilkanSubMenuMahasiswa();
        view.inputString(""); 

        if (opsi == 1) {
            view.cetakMahasiswa(DataStore.listMahasiswa);
            int idx = view.inputInt("Pilih nomor indeks mahasiswa untuk Hitung IP");
            if (idx >= 0 && idx < DataStore.listMahasiswa.size()) {
                Mahasiswa mhs = DataStore.listMahasiswa.get(idx);
                double ip = mhs.hitungIP(DataStore.listRegistrasi);
                view.cetakPesan(String.format("IP Kumulatif dari %s adalah: %.2f", mhs.nama, ip));
            }
        }
        else if (opsi == 2) {
            String nama = view.inputString("Nama");
            String email = view.inputString("Email");
            String pass = view.inputString("Password");
            String status = view.inputString("Status");
            String nim = view.inputString("NIM");
            int masuk = view.inputInt("Tahun Masuk");
            int lulus = view.inputInt("Tahun Kelulusan");
            DataStore.listMahasiswa.add(new Mahasiswa(nama, email, pass, status, nim, masuk, lulus));
            view.cetakPesan("Mahasiswa berhasil terdaftar.");
        }
    }
}