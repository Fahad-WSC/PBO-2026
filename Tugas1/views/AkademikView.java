package views;

import java.util.Scanner;
import java.util.List;
import models.Karyawan;
import models.Mahasiswa;

public class AkademikView {
    private Scanner scan = new Scanner(System.in);

    public int tampilkanMenuUtama() {
        System.out.println("\n===== MENU UTAMA =====");
        System.out.println("1. Menu Karyawan");
        System.out.println("2. Menu Mahasiswa");
        System.out.println("0. Keluar");
        System.out.print("Pilih Menu: ");
        return scan.nextInt();
    }

    public int tampilkanSubMenuKaryawan() {
        System.out.println("\n--- SUB MENU KARYAWAN ---");
        System.out.println("1. Tampilkan Karyawan\n2. Tambah Karyawan\n3. Edit Karyawan\n4. Delete Karyawan\n5. Hitung Gaji + Tunjangan");
        System.out.print("Pilih Opsi: ");
        return scan.nextInt();
    }

    public int tampilkanSubMenuMahasiswa() {
        System.out.println("\n--- SUB MENU MAHASISWA ---");
        System.out.println("1. Tampilkan & Hitung IP\n2. Tambah Mahasiswa");
        System.out.print("Pilih Opsi: ");
        return scan.nextInt();
    }

    public String inputString(String label) {
        System.out.print(label + ": ");
        return scan.nextLine();
    }

    public int inputInt(String label) {
        System.out.print(label + ": ");
        int angka = scan.nextInt(); scan.nextLine();
        return angka;
    }

    public double inputDouble(String label) {
        System.out.print(label + ": ");
        double angka = scan.nextDouble(); scan.nextLine();
        return angka;
    }

    public void cetakKaryawan(List<Karyawan> list) {
        if(list.isEmpty()) System.out.println("Belum ada data karyawan.");
        for (int i = 0; i < list.size(); i++) {
            Karyawan k = list.get(i);
            System.out.println(i + ". [" + k.type + "] Nama: " + k.nama + " | NIK: " + k.nik + " | Status: " + k.status);
        }
    }

    public void cetakMahasiswa(List<Mahasiswa> list) {
        if(list.isEmpty()) System.out.println("Belum ada data mahasiswa.");
        for (int i = 0; i < list.size(); i++) {
            Mahasiswa m = list.get(i);
            System.out.println(i + ". " + m.nama + " (" + m.nim + ") - Angkatan: " + m.tahunMasuk);
        }
    }

    public void cetakPesan(String pesan) {
        System.out.println(pesan);
    }
}