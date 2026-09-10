import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// ==========================================
// 1. INTERFACE
// ==========================================
interface Printable {
    String getPrintDetail();
}

// ==========================================
// 2. ENUMERATIONS
// ==========================================
enum BahanBakar {
    DIESEL,
    BENSIN
}

enum PenggunaanHeli {
    MILITER,
    KOMERSIL
}

enum JenisKapal {
    LAYAR,
    MESIN
}

// ==========================================
// 3. STATIC UTILITY CLASS
// ==========================================
class InputUtils {
    private static final Scanner scanner = new Scanner(System.in);

    private InputUtils() {} // Private constructor agar tidak di-instansiasi

    public static String getString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    public static int getInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka! Silakan coba lagi.");
            }
        }
    }

    public static double getDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka/desimal! Silakan coba lagi.");
            }
        }
    }
}

// ==========================================
// 4. ABSTRACT CLASS KENDARAAN (Menerapkan Interface)
// ==========================================
abstract class Kendaraan implements Printable {
    private final String model;
    private final int kapasitas;

    // Constructor Utama
    public Kendaraan(String model, int kapasitas) {
        this.model = model;
        this.kapasitas = kapasitas;
    }

    // Overloading Constructor
    public Kendaraan(int kapasitas) {
        this("-", kapasitas);
    }

    // Access Modifier & Getter
    public String getModel() {
        return model;
    }

    public int getKapasitas() {
        return kapasitas;
    }

    // Abstract Method wajib sesuai ketentuan PDF
    @Override
    public abstract String getPrintDetail();
}

// ==========================================
// 5. SUBCLASSES (MOTOR, MOBIL, HELIKOPTER, KAPAL)
// ==========================================
class Motor extends Kendaraan {
    private final String nopol;
    private final int jumlahRoda = 2;

    // Constructor Utama
    public Motor(String nopol, String model, int kapasitas) {
        super(model, kapasitas);
        this.nopol = nopol;
    }

    // Overloading Constructor (Default kapasitas 2 orang)
    public Motor(String nopol, String model) {
        this(nopol, model, 2);
    }

    public String getNopol() {
        return nopol;
    }

    public int getJumlahRoda() {
        return jumlahRoda;
    }

    @Override
    public String getPrintDetail() {
        return String.format("Motor %s dengan nomor polisi %s punya %d roda dan punya kapasitas %d orang.",
                getModel(), getNopol(), getJumlahRoda(), getKapasitas());
    }
}

class Mobil extends Kendaraan {
    private final String nopol;
    private final BahanBakar bahanBakar;
    private final int jumlahRoda = 4;

    // Constructor Utama
    public Mobil(String nopol, String model, int kapasitas, BahanBakar bahanBakar) {
        super(model, kapasitas);
        this.nopol = nopol;
        this.bahanBakar = bahanBakar;
    }

    // Overloading Constructor (Default kapasitas 5 orang)
    public Mobil(String nopol, String model, BahanBakar bahanBakar) {
        this(nopol, model, 5, bahanBakar);
    }

    public String getNopol() {
        return nopol;
    }

    public BahanBakar getBahanBakar() {
        return bahanBakar;
    }

    public int getJumlahRoda() {
        return jumlahRoda;
    }

    @Override
    public String getPrintDetail() {
        return String.format("Mobil %s dengan nomor polisi %s punya %d roda dan kapasitas %d orang menggunakan bahan bakar %s",
                getModel(), getNopol(), getJumlahRoda(), getKapasitas(), getBahanBakar().name().toLowerCase());
    }
}

class Helikopter extends Kendaraan {
    private final PenggunaanHeli penggunaan;

    // Constructor Utama
    public Helikopter(int kapasitas, PenggunaanHeli penggunaan) {
        super("Helikopter", kapasitas);
        this.penggunaan = penggunaan;
    }

    // Overloading Constructor (Default penggunaan KOMERSIL)
    public Helikopter(int kapasitas) {
        this(kapasitas, PenggunaanHeli.KOMERSIL);
    }

    public PenggunaanHeli getPenggunaan() {
        return penggunaan;
    }

    @Override
    public String getPrintDetail() {
        return String.format("Helikopter %s dengan kapasitas %d orang",
                getPenggunaan().name().toLowerCase(), getKapasitas());
    }
}

class Kapal extends Kendaraan {
    private final double lebar;
    private final double panjang;
    private final JenisKapal jenis;

    // Constructor Utama
    public Kapal(double lebar, double panjang, JenisKapal jenis, int kapasitas) {
        super("Kapal", kapasitas);
        this.lebar = lebar;
        this.panjang = panjang;
        this.jenis = jenis;
    }

    // Overloading Constructor (Menggunakan tipe int)
    public Kapal(int lebar, int panjang, JenisKapal jenis, int kapasitas) {
        this((double) lebar, (double) panjang, jenis, kapasitas);
    }

    public double getLebar() {
        return lebar;
    }

    public double getPanjang() {
        return panjang;
    }

    public JenisKapal getJenis() {
        return jenis;
    }

    @Override
    public String getPrintDetail() {
        String lebarStr = (lebar % 1 == 0) ? String.format("%.0f", lebar) : String.valueOf(lebar);
        String panjangStr = (panjang % 1 == 0) ? String.format("%.0f", panjang) : String.valueOf(panjang);

        return String.format("Kapal %s dengan lebar %s meter dan panjang %s meter punya kapasitas %d orang",
                getJenis().name().toLowerCase(), lebarStr, panjangStr, getKapasitas());
    }
}

// ==========================================
// 6. MAIN CLASS
// ==========================================
public class Main {
    // Polymorphism: Menggunakan List<Kendaraan>
    private static final List<Kendaraan> daftarKendaraan = new ArrayList<>();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\n=== MENU UTAMA ===");
            System.out.println("1. Tambah Kendaraan");
            System.out.println("2. Print Semua Kendaraan");
            System.out.println("3. Keluar");

            int pilihan = InputUtils.getInt("Pilih opsi (1-3): ");

            switch (pilihan) {
                case 1:
                    menuTambahKendaraan();
                    break;
                case 2:
                    printSemuaKendaraan();
                    break;
                case 3:
                    running = false;
                    System.out.println("Terima kasih, program selesai.");
                    break;
                default:
                    System.out.println("Opsi tidak valid!");
            }
        }
    }

    private static void menuTambahKendaraan() {
        System.out.println("\n--- Pilih Jenis Kendaraan ---");
        System.out.println("1. Motor");
        System.out.println("2. Mobil");
        System.out.println("3. Helikopter");
        System.out.println("4. Kapal");

        int jenis = InputUtils.getInt("Pilih jenis (1-4): ");

        switch (jenis) {
            case 1:
                String nopolMotor = InputUtils.getString("Nomor Polisi: ");
                String modelMotor = InputUtils.getString("Model (e.g. kharisma, supra): ");
                daftarKendaraan.add(new Motor(nopolMotor, modelMotor));
                System.out.println(">> Motor berhasil ditambahkan!");
                break;

            case 2:
                String nopolMobil = InputUtils.getString("Nomor Polisi: ");
                String modelMobil = InputUtils.getString("Model (e.g. teana, hrv): ");
                int kapMobil = InputUtils.getInt("Kapasitas: ");
                
                System.out.println("Jenis Bahan Bakar (1. Diesel / 2. Bensin): ");
                int bbChoice = InputUtils.getInt("Pilihan: ");
                BahanBakar bb = (bbChoice == 1) ? BahanBakar.DIESEL : BahanBakar.BENSIN;

                daftarKendaraan.add(new Mobil(nopolMobil, modelMobil, kapMobil, bb));
                System.out.println(">> Mobil berhasil ditambahkan!");
                break;

            case 3:
                int kapHeli = InputUtils.getInt("Kapasitas: ");
                System.out.println("Penggunaan (1. Militer / 2. Komersil): ");
                int pengChoice = InputUtils.getInt("Pilihan: ");
                PenggunaanHeli penggunaan = (pengChoice == 1) ? PenggunaanHeli.MILITER : PenggunaanHeli.KOMERSIL;

                daftarKendaraan.add(new Helikopter(kapHeli, penggunaan));
                System.out.println(">> Helikopter berhasil ditambahkan!");
                break;

            case 4:
                double lebar = InputUtils.getDouble("Lebar (meter): ");
                double panjang = InputUtils.getDouble("Panjang (meter): ");
                
                System.out.println("Jenis Kapal (1. Layar / 2. Mesin): ");
                int jenisChoice = InputUtils.getInt("Pilihan: ");
                JenisKapal jenisKapal = (jenisChoice == 1) ? JenisKapal.LAYAR : JenisKapal.MESIN;
                
                int kapKapal = InputUtils.getInt("Kapasitas: ");

                daftarKendaraan.add(new Kapal(lebar, panjang, jenisKapal, kapKapal));
                System.out.println(">> Kapal berhasil ditambahkan!");
                break;

            default:
                System.out.println("Pilihan jenis kendaraan tidak valid.");
        }
    }

    private static void printSemuaKendaraan() {
        System.out.println("\n=== DAFTAR KENDARAAN ===");
        if (daftarKendaraan.isEmpty()) {
            System.out.println("Belum ada kendaraan yang terdaftar.");
            return;
        }

        for (Kendaraan k : daftarKendaraan) {
            System.out.println("- " + k.getPrintDetail());
        }
    }
}