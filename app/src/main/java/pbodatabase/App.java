package pbodatabase;

import java.util.Scanner;
import pbodatabase.enums.UserStatus;
import pbodatabase.enums.UserType;
import pbodatabase.models.Mahasiswa;
import pbodatabase.repository.MahasiswaRepository;
import pbodatabase.repository.JurusanRepository;

public class App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        JurusanRepository jurusanRepo = new JurusanRepository();

        System.out.println("=== MANAJEMEN DATA JURUSAN ===");
        System.out.println("Daftar Jurusan Saat Ini:");
        
        java.util.List<?> daftarJurusan = jurusanRepo.getAll();

        if (daftarJurusan.isEmpty()) {
            System.out.println("(Belum ada data jurusan di database)");
        } else {
            for (Object jObj : daftarJurusan) {
                try {
                    java.lang.reflect.Method getId = jObj.getClass().getMethod("getId");
                    java.lang.reflect.Method getNamaJurusan = jObj.getClass().getMethod("getNamaJurusan");
                    Object id = getId.invoke(jObj);
                    Object namaJurusan = getNamaJurusan.invoke(jObj);
                    System.out.println("- [" + id + "] " + namaJurusan);
                } catch (Exception e) {
                    System.out.println("- " + jObj);
                }
            }
        }

        System.out.print("\nApakah ingin menambah jurusan baru? (y/n): ");
        String pilihan = scanner.nextLine();
        if (pilihan.equalsIgnoreCase("y")) {
            System.out.print("Masukkan Nama Jurusan Baru: ");
            String namaBaru = scanner.nextLine();
            jurusanRepo.add(namaBaru);
            
            System.out.println("\nDaftar Jurusan Terbaru:");
            for (Object jObj : jurusanRepo.getAll()) {
                try {
                    java.lang.reflect.Method getId = jObj.getClass().getMethod("getId");
                    java.lang.reflect.Method getNamaJurusan = jObj.getClass().getMethod("getNamaJurusan");
                    Object id = getId.invoke(jObj);
                    Object namaJurusan = getNamaJurusan.invoke(jObj);
                    System.out.println("- [" + id + "] " + namaJurusan);
                } catch (Exception e) {
                    System.out.println("- " + jObj);
                }
            }
        }
        System.out.println("=========================================\n");


        System.out.print("Masukkan NIM: ");
        String nim = scanner.nextLine();

        System.out.print("Masukkan Nama: ");
        String nama = scanner.nextLine();

        System.out.print("Masukkan Email: ");
        String email = scanner.nextLine();

        System.out.print("Masukkan Password: ");
        String password = scanner.nextLine();

        System.out.print("Masukkan Kode Jurusan: ");
        String kodeJurusan = scanner.nextLine();

        System.out.print("Masukkan Tanggal Masuk (YYYY-MM-DD): ");
        String tanggalMasuk = scanner.nextLine();

        Mahasiswa mhs = new Mahasiswa(
                nim, nama, email, password,
                UserStatus.AKTIF, UserType.MAHASISWA,
                tanggalMasuk, null,
                kodeJurusan);
        MahasiswaRepository.addMahasiswa(mhs);

        java.util.List<Mahasiswa> allMahasiswa = MahasiswaRepository.getAllMahasiswa();
        System.out.println("\n📋 Daftar Mahasiswa:");
        for (Mahasiswa m : allMahasiswa) {
            System.out.println(m.nomor_induk + " - " + m.nama + " (" + m.kode_jurusan + ")");
        }

        scanner.close();
    }
}