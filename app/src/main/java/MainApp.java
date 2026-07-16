import models.*;
import views.PaymentView;
import controllers.PaymentController;

import java.util.ArrayList;
import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        // 1. Inisialisasi Arsitektur MVC
        PaymentView view = new PaymentView();
        PaymentController controller = new PaymentController(view);

        view.displayHeader();

        // 2. DEMO STRATEGY, SINGLETON, FACADE, & MULTI-CATCH (Kasus Sukses)
        view.printSection("SIMULASI TRANSAKSI 1: QRIS SUCCESS SKENARIO");
        DigitalGood eCourseItem = new DigitalGood("Premium Java Backend Masterclass", 150000);
        controller.processOrder(eCourseItem, "QRIS", 500000);

        // 3. DEMO CUSTOM EXCEPTION TRAP (Kasus Gagal: Saldo Kurang)
        view.printSection("SIMULASI TRANSAKSI 2: LOW BALANCE TRAP");
        DigitalGood laptopItem = new DigitalGood("E-Book OOP Advanced", 80000);
        controller.processOrder(laptopItem, "CREDIT_CARD", 10000); // Saldo cuma 10rb

        // 4. DEMO CUSTOM EXCEPTION TRAP (Kasus Gagal: Fraud Limit Exceeded)
        view.printSection("SIMULASI TRANSAKSI 3: ANTI-FRAUD ENGINE TRIGGER");
        DigitalGood luxuryVoucher = new DigitalGood("Enterprise License Dev Cloud", 12000000); // Di atas 10 Juta
        controller.processOrder(luxuryVoucher, "CREDIT_CARD", 20000000);

        // 5. DEMO MEKANIK EXCEPTION: TRY-RETURN-FINALLY TRAP
        view.printSection("SIMULASI JEBAKAN ALUR: TRY-RETURN-FINALLY EVALUATION");
        int finalSystemCode = controller.simulateDatabaseRollback();
        System.out.println(" Hasil Akhir Interseptor Kode Keluar: " + finalSystemCode); // Output mutlak: 500

        // 6. DEMO GENERICS WILDCARD BOUNDS (Proses Koleksi Akun di Model)
        view.printSection("SIMULASI WILDCARDS TESTING: MERCHANT ACCESSIBILITY");
        
        List<Merchant.MerchantTier4> vipList = new ArrayList<>();
        vipList.add(new Merchant.MerchantTier4());
        Merchant.applyFlashSalePromo(vipList); // Valid: Keturunan Tier 3 (Upper Bound)

        List<Merchant.MerchantTier1> basicList = new ArrayList<>();
        basicList.add(new Merchant.MerchantTier1());
        Merchant.verifyCorporateCompliance(basicList); // Valid: Super-class dari Tier 3 (Lower Bound)
    }
}