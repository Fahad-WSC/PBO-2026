package pbo;
import java.util.ArrayList;
import java.util.Scanner;

public class app {
    static ArrayList<Mahasiswa> daftarMhs = new ArrayList<>();
    static ArrayList<mataKuliah> daftarMK = new ArrayList<>();
    static ArrayList<krs> daftarKRS = new ArrayList<>();
    static ArrayList<Karyawan> daftarKaryawan = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        daftarMhs.add(new Mahasiswa("mhs1@ithb.ac.id", "123", true, "112401", "Bob", 2024, 2028));
        daftarMhs.add(new Mahasiswa("mhs2@ithb.ac.id", "123", true, "112402", "Bobby", 2024, 2028));

        daftarMK.add(new mataKuliah("MK001", "Algoritma", true, 3));
        daftarMK.add(new mataKuliah("MK002", "Struktur Data", true, 4));

        daftarKRS.add(new krs(daftarMhs.get(0), daftarMK.get(0), 85.0));
        daftarKRS.add(new krs(daftarMhs.get(1), daftarMK.get(1), 90.0));

        daftarKaryawan.add(new DosenTetap("dosen1@ithb.ac.id", "pass", true, "NIK001", 5000000, 100000, 12));
        daftarKaryawan.add(new DosenHonorer("dosen2@ithb.ac.id", "pass", true, "NIK002", 150000, 10));
        daftarKaryawan.add(new Staff("staff1@ithb.ac.id", "pass", true, "NIK003", 4000000));

        int pilihan = -1;
        while (pilihan != 0) {
            System.out.println("1. Menu Mahasiswa");
            System.out.println("2. Menu Mata Kuliah");
            System.out.println("3. Menu KRS");
            System.out.println("4. List berdasarkan Mata Kuliah");
            System.out.println("5. List berdasarkan Mahasiswa");
            System.out.println("6. Menu Karyawan (Tugas 2)");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = scanner.nextInt();

            if (pilihan == 1) {
                System.out.println("1. Tampilkan");
                System.out.println("2. Tambah");
                System.out.println("3. Edit");
                System.out.println("4. Hitung IP (Tugas 2)");
                System.out.print("Pilih : ");
                int pilihMhs = scanner.nextInt();
                
                if (pilihMhs == 1) {
                    for (int i = 0; i < daftarMhs.size(); i++) {
                        daftarMhs.get(i).print();
                    }
                } else if (pilihMhs == 2) {
                    System.out.print("Email: "); String email = scanner.next();
                    System.out.print("Password: "); String pass = scanner.next();
                    System.out.print("NIM: "); String nim = scanner.next();
                    System.out.print("Nama: "); String nama = scanner.next();
                    System.out.print("Tahun Masuk: "); int tm = scanner.nextInt();
                    System.out.print("Tahun Kelulusan: "); int tk = scanner.nextInt();
                    daftarMhs.add(new Mahasiswa(email, pass, true, nim, nama, tm, tk));
                } else if (pilihMhs == 3) {
                    System.out.print("Masukkan NIM yang ingin diedit: "); String nimEdit = scanner.next();
                    for (int i = 0; i < daftarMhs.size(); i++) {
                        Mahasiswa mhs = daftarMhs.get(i);
                        if (mhs.nim.equals(nimEdit)) {
                            System.out.print("Nama baru: "); mhs.nama = scanner.next();
                            break;
                        }
                    }
                } else if (pilihMhs == 4) {
                    System.out.print("Masukkan NIM untuk Hitung IP: "); String nimIP = scanner.next();
                    Mahasiswa mhsKetemu = null;
                    for (int i = 0; i < daftarMhs.size(); i++) {
                        Mahasiswa m = daftarMhs.get(i);
                        if (m.nim.equals(nimIP)) { 
                            mhsKetemu = m; 
                            break; 
                        }
                    }
                    if (mhsKetemu != null) {
                        mhsKetemu.hitungIP(daftarKRS);
                    } else {
                        System.out.println("Mahasiswa tidak ditemukan.");
                    }
                }

            } else if (pilihan == 2) {
                System.out.println("1. Tambah");
                System.out.print("Pilih : ");
                int pilihMK = scanner.nextInt();
                if (pilihMK == 1) {
                    System.out.print("Kode: "); String kode = scanner.next();
                    System.out.print("Nama: "); String namaMK = scanner.next();
                    System.out.print("SKS: "); int sks = scanner.nextInt();
                    daftarMK.add(new mataKuliah(kode, namaMK, true, sks));
                }

            } else if (pilihan == 3) {
                System.out.println("1. Tambah");
                System.out.print("Pilih : ");
                int pilihKRS = scanner.nextInt();
                if (pilihKRS == 1) {
                    System.out.print("NIM Mahasiswa: "); String nimKRS = scanner.next();
                    System.out.print("Kode Mata Kuliah: "); String kodeKRS = scanner.next();
                    System.out.print("Nilai: "); double nilaiKRS = scanner.nextDouble();
                    
                    Mahasiswa mhs = null; 
                    mataKuliah mk = null;
                    
                    for (int i = 0; i < daftarMhs.size(); i++) { 
                        if (daftarMhs.get(i).nim.equals(nimKRS)) {
                            mhs = daftarMhs.get(i); 
                        }
                    }
                    for (int i = 0; i < daftarMK.size(); i++) { 
                        if (daftarMK.get(i).kode.equals(kodeKRS)) {
                            mk = daftarMK.get(i); 
                        }
                    }
                    
                    if (mhs != null && mk != null) {
                        daftarKRS.add(new krs(mhs, mk, nilaiKRS));
                    } else {
                        System.out.println("Data Gagal Ditemukan.");
                    }
                }

            } else if (pilihan == 4) {
                for (int i = 0; i < daftarMK.size(); i++) {
                    daftarMK.get(i).print();
                }

            } else if (pilihan == 5) {
                for (int i = 0; i < daftarMhs.size(); i++) {
                    daftarMhs.get(i).print();
                }

            } else if (pilihan == 6) {
                System.out.println("1. Tampilkan All Karyawan");
                System.out.println("2. Tambah Karyawan");
                System.out.println("3. Edit Karyawan");
                System.out.println("4. Delete Karyawan");
                System.out.println("5. Hitung Gaji Karyawan");
                System.out.print("Pilih: ");
                int pilihKar = scanner.nextInt();

                if (pilihKar == 1) {
                    for (int i = 0; i < daftarKaryawan.size(); i++) {
                        Karyawan k = daftarKaryawan.get(i);
                        System.out.println("NIK: " + k.nik + " | Email: " + k.email + " | Tipe: " + k.type);
                    }
                } else if (pilihKar == 2) {
                    System.out.println("Tipe: 1.Dosen Tetap, 2.Dosen Honorer, 3.Staff");
                    int t = scanner.nextInt();
                    System.out.print("Email: "); String em = scanner.next();
                    System.out.print("Password: "); String ps = scanner.next();
                    System.out.print("NIK: "); String nik = scanner.next();
                    
                    if (t == 1) {
                        System.out.print("Gaji Pokok: "); double gp = scanner.nextDouble();
                        System.out.print("Honor per SKS: "); double h = scanner.nextDouble();
                        System.out.print("Jumlah SKS: "); int s = scanner.nextInt();
                        daftarKaryawan.add(new DosenTetap(em, ps, true, nik, gp, h, s));
                    } else if (t == 2) {
                        System.out.print("Honor per SKS: "); double h = scanner.nextDouble();
                        System.out.print("Jumlah SKS: "); int s = scanner.nextInt();
                        daftarKaryawan.add(new DosenHonorer(em, ps, true, nik, h, s));
                    } else if (t == 3) {
                        System.out.print("Gaji Pokok: "); double gp = scanner.nextDouble();
                        daftarKaryawan.add(new Staff(em, ps, true, nik, gp));
                    }
                    System.out.println("Karyawan sukses ditambahkan.");
                } else if (pilihKar == 3) {
                    System.out.print("Masukkan NIK Karyawan yang mau diedit emailnya: "); String nikEdit = scanner.next();
                    for (int i = 0; i < daftarKaryawan.size(); i++) {
                        Karyawan k = daftarKaryawan.get(i);
                        if (k.nik.equals(nikEdit)) {
                            System.out.print("Email Baru: "); k.email = scanner.next();
                            System.out.println("Sukses diedit."); 
                            break;
                        }
                    }
                } else if (pilihKar == 4) {
                    System.out.print("Masukkan NIK Karyawan yang mau didelete: "); String nikDel = scanner.next();
                    int indexKetemu = -1;
                    for (int i = 0; i < daftarKaryawan.size(); i++) {
                        if (daftarKaryawan.get(i).nik.equals(nikDel)) {
                            indexKetemu = i;
                            break;
                        }
                    }
                    if (indexKetemu != -1) {
                        daftarKaryawan.remove(indexKetemu);
                        System.out.println("Sukses dihapus.");
                    } else {
                        System.out.println("Karyawan tidak ditemukan.");
                    }
                } else if (pilihKar == 5) {
                    System.out.print("Masukkan NIK untuk Hitung Gaji: "); String nikGaji = scanner.next();
                    for (int i = 0; i < daftarKaryawan.size(); i++) {
                        Karyawan k = daftarKaryawan.get(i);
                        if (k.nik.equals(nikGaji)) {
                            System.out.println("Gaji Total " + k.type + " adalah: Rp " + k.hitungGaji());
                            break;
                        }
                    }
                }

            } else if (pilihan == 0) {
                System.out.println("Keluar dari program.");
            }
        }
    }
}