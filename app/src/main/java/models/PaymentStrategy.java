package models;

// Interface Abstraksi Strategi Pembayaran
public interface PaymentStrategy {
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

// Factory Helper untuk Strategy Engine (Mendukung Open-Closed Principle)
public class PaymentFactory {
    public static PaymentStrategy getMethod(String option) {
        if (option.equalsIgnoreCase("QRIS")) {
            return new QrisPayment();
        } else {
            return new CreditCardPayment();
        }
    }
}