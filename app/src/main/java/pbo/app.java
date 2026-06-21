package pbo;

import java.util.ArrayList;
import java.util.Scanner;
import pbodatabase.enums.UserStatus;
import pbodatabase.models.*;

public class app {

    static ArrayList<Mahasiswa> daftarMhs = new ArrayList<>();
    static ArrayList<mataKuliah> daftarMK = new ArrayList<>();
    static ArrayList<krs> daftarKRS = new ArrayList<>();
    static ArrayList<Karyawan> listKaryawan = new ArrayList<>();
    
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        daftarMhs.add(new Mahasiswa("112401", "Bob", "bob@mhs.com", "123", UserStatus.AKTIF, "112401", 2024, 2028));
        daftarMhs.add(new Mahasiswa("112402", "Bobby", "bobby@mhs.com", "123", UserStatus.AKTIF, "112402", 2024, 2028));

        daftarMK.add(new mataKuliah("MK001", "Algoritma", true));
        daftarMK.add(new mataKuliah("MK002", "Struktur Data", true));

        daftarKRS.add(new krs(daftarMhs.get(0), daftarMK.get(0), 4.0));
        daftarKRS.add(new krs(daftarMhs.get(1), daftarMK.get(1), 3.5));

        daftarMhs.get(0).listKrs.add(daftarKRS.get(0));
        daftarMhs.get(1).listKrs.add(daftarKRS.get(1));

        listKaryawan.add(new DosenTetap("budi@dsn.com", "123", UserStatus.AKTIF, "NIK001", 5000000, 150000, 10));
        listKaryawan.add(new Staff("siti@stf.com", "123", UserStatus.AKTIF, "NIK002", 3500000));

        int pilihan;
        do {
            System.out.println("1. Menu Mahasiswa (Data Pokok)");
            System.out.println("2. Menu Mata Kuliah");
            System.out.println("3. Menu KRS");
            System.out.println("4. List berdasarkan Mata Kuliah");
            System.out.println("5. List & Hitung IP berdasarkan Mahasiswa");
            System.out.println("6. Menu Karyawan (CRUD & Hitung Gaji)");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu utama: ");
            pilihan = scanner.nextInt();

            switch (pilihan) {
                case 1: menuMahasiswaLama(); break;
                case 2: menuMataKuliahLama(); break;
                case 3: menuKrsLama(); break;
                case 4: listBerdasarMK(); break;
                case 5: listBerdasarMahasiswa(); break;
                case 6: menuKaryawanBaru(); break;
                case 0: System.out.println("Keluar dari program."); break;
                default: System.out.println("Pilihan menu utama tidak valid.");
            }
        } while (pilihan != 0);
    }

    static void menuMahasiswaLama() {
        System.out.println("===== MENU MAHASISWA =====");
        System.out.println("1. Tambah");
        System.out.println("2. Edit");
        System.out.print("Pilih : ");
        int pilihMhs = scanner.nextInt();
        
        switch (pilihMhs) {
            case 1:
                System.out.print("NIM: "); String nim = scanner.next();
                System.out.print("Nama: "); String nama = scanner.next();
                daftarMhs.add(new Mahasiswa(nim, nama, nim + "@mhs.com", "123", UserStatus.AKTIF, nim, 2024, 2028));
                System.out.println("✨ Mahasiswa berhasil ditambahkan!");
                break;
            case 2:
                System.out.print("Masukkan NIM yang ingin diedit: "); String nimEdit = scanner.next();
                for (Mahasiswa mhs : daftarMhs) {
                    if (mhs.nim.equals(nimEdit)) {
                        System.out.print("Nama baru: "); mhs.nama = scanner.next();
                        System.out.println("Data berhasil diubah!");
                        return;
                    }
                }
                System.out.println("NIM tidak ditemukan.");
                break;
        }
    }

    static void menuMataKuliahLama() {
        System.out.println("\n===== MENU MATA KULIAH =====");
        System.out.println("1. Tambah");
        System.out.println("2. Edit");
        System.out.print("Pilih : ");
        int pilihMK = scanner.nextInt();
        
        switch (pilihMK) {
            case 1:
                System.out.print("Kode: "); String kode = scanner.next();
                System.out.print("Nama: "); String namaMK = scanner.next();
                System.out.print("Status (true/false): "); boolean statusMK = scanner.nextBoolean();
                daftarMK.add(new mataKuliah(kode, namaMK, statusMK));
                break;
            case 2:
                System.out.print("Masukkan Kode yang ingin diedit: "); String kodeEdit = scanner.next();
                for (mataKuliah mk : daftarMK) {
                    if (mk.kode.equals(kodeEdit)) {
                        System.out.print("Nama baru: "); mk.nama = scanner.next();
                        System.out.print("Status baru (true/false): "); mk.status = scanner.nextBoolean();
                        break;
                    }
                }
                break;
        }
    }

    static void menuKrsLama() {
        System.out.println("===== MENU KRS =====");
        System.out.println("1. Tambah");
        System.out.println("2. Edit");
        System.out.print("Pilih : ");
        int pilihKRS = scanner.nextInt();
        
        if (pilihKRS == 1) {
            System.out.print("NIM Mahasiswa: "); String nimKRS = scanner.next();
            System.out.print("Kode Mata Kuliah: "); String kodeKRS = scanner.next();
            System.out.print("Nilai (Skala 0.0 - 4.0): "); double nilaiKRS = scanner.nextDouble();

            Mahasiswa mhsKRS = null; mataKuliah mkKRS = null;
            for (Mahasiswa m : daftarMhs) { if (m.nim.equals(nimKRS)) { mhsKRS = m; break; } }
            for (mataKuliah mk : daftarMK) { if (mk.kode.equals(kodeKRS)) { mkKRS = mk; break; } }

            if (mhsKRS == null || mkKRS == null) {
                System.out.println("Mahasiswa atau Mata Kuliah tidak ditemukan.");
            } else {
                krs kbaru = new krs(mhsKRS, mkKRS, nilaiKRS);
                daftarKRS.add(kbaru);
                mhsKRS.listKrs.add(kbaru);
                System.out.println("KRS berhasil ditambahkan!");
            }
        } else if (pilihKRS == 2) {
            System.out.print("Masukkan NIM Mahasiswa: "); String nimEditKRS = scanner.next();
            System.out.print("Masukkan Kode Mata Kuliah: "); String kodeEditKRS = scanner.next();
            for (krs k : daftarKRS) {
                if (k.mhs.nim.equals(nimEditKRS) && k.mk.kode.equals(kodeEditKRS)) {
                    System.out.print("Nilai baru: "); k.nilai = scanner.nextDouble();
                    System.out.println("🔄 Nilai KRS diperbarui!");
                    break;
                }
            }
        }
    }

    static void listBerdasarMK() {
        System.out.println("\nDaftar Mata Kuliah:");
        for (int i = 0; i < daftarMK.size(); i++) {
            System.out.println((i + 1) + ". " + daftarMK.get(i).nama);
        }
        System.out.print("Pilih Mata Kuliah: "); int pilihMKList = scanner.nextInt();
        if (pilihMKList > 0 && pilihMKList <= daftarMK.size()) {
            mataKuliah mkDipilih = daftarMK.get(pilihMKList - 1);
            System.out.println("Mahasiswa yang mengambil " + mkDipilih.nama + ":");
            for (krs k : daftarKRS) {
                if (k.mk == mkDipilih) {
                    System.out.println(k.mhs.nim + " - " + k.mhs.nama + " Nilai: " + k.nilai);
                }
            }
        }
    }

    static void listBerdasarMahasiswa() {
        System.out.println("\nDaftar Mahasiswa:");
        for (int i = 0; i < daftarMhs.size(); i++) {
            System.out.println((i + 1) + ". " + daftarMhs.get(i).nama);
        }
        System.out.print("Pilih Mahasiswa: "); int pilihMhsList = scanner.nextInt();
        if (pilihMhsList > 0 && pilihMhsList <= daftarMhs.size()) {
            Mahasiswa mhsDipilih = daftarMhs.get(pilihMhsList - 1);
            System.out.println("Mata Kuliah yang diambil " + mhsDipilih.nama + ":");
            for (krs k : daftarKRS) {
                if (k.mhs == mhsDipilih) {
                    System.out.println(k.mk.kode + " - " + k.mk.nama + " Nilai: " + k.nilai);
                }
            }
            System.out.println("IP Kumulatif: " + mhsDipilih.hitungIP());
        }
    }

    static void menuKaryawanBaru() {
        System.out.println("\n--- MENU KARYAWAN ---");
        System.out.println("1. Tampilkan Karyawan");
        System.out.println("2. Tambah Karyawan");
        System.out.println("3. Edit Karyawan");
        System.out.println("4. Delete Karyawan");
        System.out.println("5. Hitung Gaji Karyawan");
        System.out.print("Pilih aksi: ");
        int aksi = scanner.nextInt();

        if (aksi == 1) {
            System.out.println("aftar Karyawan:");
            for (Karyawan k : listKaryawan) {
                System.out.println("- [" + k.nik + "] " + k.email + " (" + k.type + ")");
            }
        } else if (aksi == 2) {
            System.out.print("Masukkan Email: "); String email = scanner.next();
            System.out.print("Masukkan Password: "); String pass = scanner.next();
            System.out.print("Masukkan NIK: "); String nik = scanner.next();
            System.out.println("Pilih Tipe: 1. Dosen Tetap, 2. Dosen Honorer, 3. Staff");
            System.out.print("Pilihan: "); int tipe = scanner.nextInt();

            if (tipe == 1) {
                System.out.print("Gaji Pokok: "); double gp = scanner.nextDouble();
                System.out.print("Honor per SKS: "); double hs = scanner.nextDouble();
                System.out.print("Jumlah SKS: "); int sks = scanner.nextInt();
                listKaryawan.add(new DosenTetap(email, pass, UserStatus.AKTIF, nik, gp, hs, sks));
            } else if (tipe == 2) {
                System.out.print("Honor per SKS: "); double hs = scanner.nextDouble();
                System.out.print("Jumlah SKS: "); int sks = scanner.nextInt();
                listKaryawan.add(new DosenHonorer(email, pass, UserStatus.AKTIF, nik, hs, sks));
            } else if (tipe == 3) {
                System.out.print("Gaji Pokok: "); double gp = scanner.nextDouble();
                listKaryawan.add(new Staff(email, pass, UserStatus.AKTIF, nik, gp));
            }
            System.out.println("✨ Karyawan berhasil ditambahkan!");
        } else if (aksi == 3) {
            System.out.print("Masukkan NIK Karyawan: "); String cariNik = scanner.next();
            for (Karyawan k : listKaryawan) {
                if (k.nik.equalsIgnoreCase(cariNik)) {
                    System.out.print("Masukkan Email Baru: "); k.email = scanner.next();
                    System.out.print("Masukkan Password Baru: "); k.password = scanner.next();
                    System.out.println("Data Karyawan diperbarui!");
                    return;
                }
            }
            System.out.println("NIK tidak ditemukan.");
        } else if (aksi == 4) {
            System.out.print("Masukkan NIK Karyawan yang ingin dihapus: "); String cariNik = scanner.next();
            for (int i = 0; i < listKaryawan.size(); i++) {
                if (listKaryawan.get(i).nik.equalsIgnoreCase(cariNik)) {
                    listKaryawan.remove(i);
                    System.out.println("Karyawan berhasil dihapus!");
                    return;
                }
            }
            System.out.println("NIK tidak ditemukan.");
        } else if (aksi == 5) {
            System.out.print("Masukkan NIK Karyawan: "); String cariNik = scanner.next();
            for (Karyawan k : listKaryawan) {
                if (k.nik.equalsIgnoreCase(cariNik)) {
                    System.out.println("Gaji total: Rp" + k.hitungGaji());
                    return;
                }
            }
            System.out.println("NIK tidak ditemukan.");
        }
    }
}