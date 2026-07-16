package models;

import java.util.List;

public class Merchant {
    // Hierarki Akun Merchant E-Commerce
    public static class MerchantTier0 { public String getInfo() { return "Tier 0 (Basic)"; } }
    public static class MerchantTier1 extends MerchantTier0 {}
    public static class MerchantTier2 extends MerchantTier1 {}
    public static class MerchantTier3 extends MerchantTier2 {} // Anchor Batasan Kita
    public static class MerchantTier4 extends MerchantTier3 {}

    // UPPER BOUND: Hanya menerima MerchantTier3 dan seluruh sub-class di bawahnya (Tier 3, Tier 4)
    public static void applyFlashSalePromo(List<? extends MerchantTier3> list) {
        for (Object merchant : list) {
            System.out.println("   [MODEL-PROMO] Akses diskon kilat disetujui untuk: " + merchant.getClass().getSimpleName());
        }
    }

    // LOWER BOUND: Hanya menerima MerchantTier3 dan seluruh super-class di atasnya (Tier 3, 2, 1, 0)
    public static void verifyCorporateCompliance(List<? super MerchantTier3> list) {
        for (Object merchant : list) {
            System.out.println("   [MODEL-AUDIT] Verifikasi berkas wajib pajak untuk: " + merchant.getClass().getSimpleName());
        }
    }
}