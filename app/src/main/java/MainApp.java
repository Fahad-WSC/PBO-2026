import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

// =========================================================================
// [1] MODEL COMPONENT (Logika Bisnis, Data, Generics, Patterns, & Exception)
// =========================================================================

// Interface pembatas PPN Pajak (Materi Bounded Type Parameter)
interface Taxable {
    double getTaxAmount();
}

// Entitas Produk Konkret
class DigitalGood implements Taxable {
    private String productName;
    private double price;

    public DigitalGood(String productName, double price) {
        this.productName = productName;
        this.price = price;
    }

    @Override
    public double getTaxAmount() { 
        return this.price * 0.11; // PPN 11%
    }
    
    public double getPrice() { return price; }
    public String getProductName() { return productName; }
}

// Generic Wrapper untuk enkapsulasi payload transaksi apa saja
class TransactionPayload<T> {
    private T data;
    public TransactionPayload(T data) { this.data = data; }
    public T getData() { return data; }
}

// Bounded Generic Class: Hanya memproses item ber-kontrak Taxable
class BillingProcessor<T extends Taxable> {
    private T item;
    public BillingProcessor(T item) { this.item = item; }
    public double calculateTotalTax() { return item.getTaxAmount(); }
}

// Simulasi Hirarki Silsilah Kelas untuk Pengujian Wildcard Bounds
class Merchant {
    public static class MerchantTier0 { public String getInfo() { return "Tier 0"; } }
    public static class MerchantTier1 extends MerchantTier0 {}
    public static class MerchantTier2 extends MerchantTier1 {}
    public static class MerchantTier3 extends MerchantTier2 {} // Anchor Batasan
    public static class MerchantTier4 extends MerchantTier3 {}

    // UPPER BOUND: Menerima Tier 3 dan sub-class di bawahnya (Tier 3, Tier 4)
    public static void applyFlashSalePromo(List<? extends MerchantTier3> list) {
        for (Object merchant : list) {
            System.out.println("   [MODEL-PROMO] Akses diskon kilat disetujui untuk: " + merchant.getClass().getSimpleName());
        }
    }

    // LOWER BOUND: Menerima Tier 3 dan super-class di atasnya (Tier 3, 2, 1, 0)
    public static void verifyCorporateCompliance(List<? super MerchantTier3> list) {
        for (Object merchant : list) {
            System.out.println("   [MODEL-AUDIT] Verifikasi berkas wajib pajak untuk: " + merchant.getClass().getSimpleName());
        }
    }
}

// Interface Abstraksi untuk Strategy Pattern (DIP)
interface PaymentStrategy {
    void pay(double finalAmount);
}

// Strategi Konkret 1: QRIS
class QrisPayment implements PaymentStrategy {
    @Override
    public void pay(double finalAmount) {
        System.out.println("   [MODEL-STRATEGY] Berhasil membuat QR Code dinamis. Terbayar: Rp" + finalAmount);
    }
}

// Strategi Konkret 2: Credit Card
class CreditCardPayment implements PaymentStrategy {
    @Override
    public void pay(double finalAmount) {
        System.out.println("   [MODEL-STRATEGY] Mengontak server gateway kartu kredit. Terdebit: Rp" + finalAmount);
    }
}

// Factory Pattern Engine
class PaymentFactory {
    public static PaymentStrategy getMethod(String option) {
        if (option.equalsIgnoreCase("QRIS")) return new QrisPayment();
        return new CreditCardPayment();
    }
}

// SINGLETON PATTERN: Logger terpusat
class FinanceLogger {
    private static FinanceLogger instance;
    private FinanceLogger() {}
    public static FinanceLogger getInstance() {
        if (instance == null) instance = new FinanceLogger();
        return instance;
    }
    public void log(String message) { System.out.println("[AUDIT LOG - SYSTEM]: " + message); }
}

// FACADE PATTERN: Menyembunyikan kerumitan enkripsi token resi
class ReceiptFacade {
    public static String generateShortToken() {
        return "TX-INV-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}

// Custom Checked Exceptions Container
class PaymentException {
    public static class InsufficientBalanceException extends Exception {
        public InsufficientBalanceException(String message) { super("TRANSACTION ERROR: " + message); }
    }
    public static class FraudDetectedException extends Exception {
        public FraudDetectedException(String message) { super("SECURITY CRITICAL: " + message); }
    }
}

// =========================================================================
// [2] VIEW COMPONENT (Antarmuka Output Terminal)
// =========================================================================
class PaymentView {
    public void displayHeader() {
        System.out.println("=========================================================");
        System.out.println("         INFORMATICS CORE PAYMENT REGISTRATION ENGINE    ");
        System.out.println("=========================================================");
    }

    public void displayReceipt(String token, String item, double price, double tax, double total) {
        System.out.println("\n----------- NOTA PEMBAYARAN ELEKTRONIK -----------");
        System.out.println(" Kode Resi    : " + token);
        System.out.println(" Nama Produk  : " + item);
        System.out.println(" Harga Dasar  : Rp" + price);
        System.out.println(" PPN Pajak    : Rp" + tax);
        System.out.println(" Total Bayar  : Rp" + total);
        System.out.println("--------------------------------------------------");
    }

    public void displayError(String errorMsg) {
        System.out.println("\n[ERROR VIEW] Transaksi Ditolak Sistem!");
        System.out.println(" Alasan: " + errorMsg);
        System.out.println("--------------------------------------------------");
    }

    public void printSection(String sectionName) {
        System.out.println("\n>> " + sectionName);
    }
}

// =========================================================================
// [3] CONTROLLER COMPONENT (Orkestrator Alur Kerja Utama)
// =========================================================================
class PaymentController {
    private PaymentView view;

    public PaymentController(PaymentView view) {
        this.view = view;
    }

    public void processOrder(DigitalGood item, String method, double userBalance) {
        FinanceLogger.getInstance().log("Menginisialisasi pemrosesan order...");
        String receiptToken = ReceiptFacade.generateShortToken();

        BillingProcessor<DigitalGood> billing = new BillingProcessor<>(item);
        double tax = billing.calculateTotalTax();
        double totalCost = item.getPrice() + tax;

        try {
            validateSecurity(userBalance, totalCost);
            view.displayReceipt(receiptToken, item.getProductName(), item.getPrice(), tax, totalCost);

            PaymentStrategy strategy = PaymentFactory.getMethod(method);
            strategy.pay(totalCost);

            FinanceLogger.getInstance().log("Transaksi " + receiptToken + " sukses dibukukan.");
        } catch (PaymentException.InsufficientBalanceException | PaymentException.FraudDetectedException e) {
            // Multi-Catch Block
            FinanceLogger.getInstance().log("Transaksi gagal akibat gangguan keamanan/saldo.");
            view.displayError(e.getMessage());
        }
    }

    private void validateSecurity(double balance, double cost) 
            throws PaymentException.InsufficientBalanceException, PaymentException.FraudDetectedException {
        if (cost > 10_000_000) {
            throw new PaymentException.FraudDetectedException("Deteksi pencucian uang! Melebihi batas harian.");
        }
        if (balance < cost) {
            throw new PaymentException.InsufficientBalanceException("Saldo saat ini tidak mencukupi tagihan.");
        }
    }

    // Demonstrasi Jebakan Ujian: Try-Return-Finally Mechanics
    public int simulateDatabaseRollback() {
        try {
            System.out.println("   [Controller-Try] Mencoba melepas kunci tabel DB... Mengembalikan status 200 (OK)");
            return 200;
        } finally {
            System.out.println("   [Controller-Finally] Wajib mematikan pool koneksi database SSL...");
            return 500; // Return di finally memenangkan pertarungan!
        }
    }
}

// =========================================================================
// [4] MAIN RUNNER (Satu-satunya kelas PUBLIC di file ini)
// =========================================================================
public class MainApp {
    public static void main(String[] args) {
        // Perakitan komponen MVC
        PaymentView view = new PaymentView();
        PaymentController controller = new PaymentController(view);

        view.displayHeader();

        // 1. Uji Kasus Sukses (Strategy Pattern & SOLID)
        view.printSection("SIMULASI TRANSAKSI 1: QRIS SUCCESS SKENARIO");
        DigitalGood eCourseItem = new DigitalGood("Premium Java Backend Masterclass", 150000);
        controller.processOrder(eCourseItem, "QRIS", 500000);

        // 2. Uji Kasus Gagal Saldo (Custom Exception Trap)
        view.printSection("SIMULASI TRANSAKSI 2: LOW BALANCE TRAP");
        DigitalGood laptopItem = new DigitalGood("E-Book OOP Advanced", 80000);
        controller.processOrder(laptopItem, "CREDIT_CARD", 10000);

        // 3. Uji Kasus Gagal Regulasi (Fraud Trigger)
        view.printSection("SIMULASI TRANSAKSI 3: ANTI-FRAUD ENGINE TRIGGER");
        DigitalGood luxuryVoucher = new DigitalGood("Enterprise License Dev Cloud", 12000000);
        controller.processOrder(luxuryVoucher, "CREDIT_CARD", 20000000);

        // 4. Uji Jebakan Mekanik Try-Return-Finally
        view.printSection("SIMULASI JEBAKAN ALUR: TRY-RETURN-FINALLY EVALUATION");
        int finalSystemCode = controller.simulateDatabaseRollback();
        System.out.println(" Hasil Akhir Interseptor Kode Keluar: " + finalSystemCode);

        // 5. Uji Generics Wildcard Bounds
        view.printSection("SIMULASI WILDCARDS TESTING: MERCHANT ACCESSIBILITY");
        List<Merchant.MerchantTier4> vipList = new ArrayList<>();
        vipList.add(new Merchant.MerchantTier4());
        Merchant.applyFlashSalePromo(vipList); // Upper Bound Valid

        List<Merchant.MerchantTier1> basicList = new ArrayList<>();
        basicList.add(new Merchant.MerchantTier1());
        Merchant.verifyCorporateCompliance(basicList); // Lower Bound Valid
    }
}