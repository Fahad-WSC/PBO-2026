package views;

import controllers.KendaraanController;
import models.*;
import util.InputUtil;
import java.util.ArrayList;

public class KendaraanView {
    private final KendaraanController controller;

    public KendaraanView(KendaraanController controller) {
        this.controller = controller;
    }

    public void tampilkanMenuUtama() {
        while (true) {
            System.out.println("\n=== APLIKASI DAFTAR KENDARAAN ===");
            System.out.println("1. Tambah Kendaraan");
            System.out.println("2. Print Semua Kendaraan");
            System.out.println("3. Keluar");
            
            int pilihan = InputUtil.getInt("Pilih opsi menu: ");

            if (pilihan == 1) {
                pilihJenisKendaraan();
            } else if (pilihan == 2) {
                tampilkanSemuaKendaraan();
            } else if (pilihan == 3) {
                System.out.println("Keluar dari program. Semangat Kuisnya!");
                break;
            } else {
                System.out.println("Opsi tidak tersedia. Silakan masukkan angka 1-3.");
            }
        }
    }

    private void pilihJenisKendaraan() {
        System.out.println("\n--- Pilih Jenis Kendaraan ---");
        System.out.println("1. Motor");
        System.out.println("2. Mobil");
        System.out.println("3. Helikopter");
        System.out.println("4. Kapal");
        
        int jenis = InputUtil.getInt("Masukkan pilihan (1-4): ");

        if (jenis == 1) {
            String nopol = InputUtil.getString("Masukkan nomor polisi: ");
            String model = InputUtil.getString("Masukkan model (Kharisma/Supra/dll): ");
            controller.tambahMotor(nopol, model);
            System.out.println("Motor berhasil didaftarkan!");

        } else if (jenis == 2) {
            String nopol = InputUtil.getString("Masukkan nomor polisi: ");
            String model = InputUtil.getString("Masukkan model (Teana/HRV/dll): ");
            int kapasitas = InputUtil.getInt("Masukkan kapasitas orang: ");
            
            System.out.println("Pilih Jenis Bahan Bakar:");
            System.out.println("1. Bensin");
            System.out.println("2. Diesel");
            int opsiBB = InputUtil.getInt("Pilihan: ");
            
            BahanBakar bb = BahanBakar.BENSIN;
            if (opsiBB == 2) {
                bb = BahanBakar.DIESEL;
            }

            controller.tambahMobil(nopol, model, kapasitas, bb);
            System.out.println("Mobil berhasil didaftarkan!");

        } else if (jenis == 3) {
            int kapasitas = InputUtil.getInt("Masukkan kapasitas orang: ");
            
            System.out.println("Pilih Penggunaan:");
            System.out.println("1. Militer");
            System.out.println("2. Komersil");
            int opsiPenggunaan = InputUtil.getInt("Pilihan: ");

            PenggunaanHelikopter ph = PenggunaanHelikopter.KOMERSIL;
            if (opsiPenggunaan == 1) {
                ph = PenggunaanHelikopter.MILITER;
            }

            controller.tambahHelikopter(kapasitas, ph);
            System.out.println("Helikopter berhasil didaftarkan!");

        } else if (jenis == 4) {
            double lebar = InputUtil.getDouble("Masukkan lebar kapal (meter): ");
            double panjang = InputUtil.getDouble("Masukkan panjang kapal (meter): ");
            
            System.out.println("Pilih Jenis Kapal:");
            System.out.println("1. Layar");
            System.out.println("2. Mesin");
            int opsiJenis = InputUtil.getInt("Pilihan: ");

            JenisKapal jk = JenisKapal.LAYAR;
            if (opsiJenis == 2) {
                jk = JenisKapal.MESIN;
            }

            int kapasitas = InputUtil.getInt("Masukkan kapasitas orang: ");

            controller.tambahKapal(lebar, panjang, jk, kapasitas);
            System.out.println("Kapal berhasil didaftarkan!");

        } else {
            System.out.println("Pilihan jenis kendaraan salah!");
        }
    }

    private void tampilkanSemuaKendaraan() {
        System.out.println("\n--- DAFTAR KENDARAAN TERDAFTAR ---");
        ArrayList<Kendaraan> daftar = controller.dapatkanSemuaKendaraan();

        if (daftar.isEmpty()) {
            System.out.println("(Belum ada kendaraan yang dimasukkan)");
            return;
        }

        for (Kendaraan k : daftar) {
            System.out.println(k.getPrintDetail());
        }
    }
}