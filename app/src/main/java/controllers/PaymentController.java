package controllers;

import models.*;
import views.PaymentView;

public class PaymentController {
    private PaymentView view;

    public PaymentController(PaymentView view) {
        this.view = view;
    }

    // Alur Kerja Utama Transaksi Belanja
    public void processOrder(DigitalGood item, String method, double userBalance) {
        // Menggunakan Singleton Logger & Facade Token dari Model
        FinanceLogger.getInstance().log("Menginisialisasi pemrosesan order...");
        String receiptToken = ReceiptFacade.generateShortToken();

        // Menggunakan Generics Bounded Type Parameter dari Model
        BillingProcessor<DigitalGood> billing = new BillingProcessor<>(item);
        double tax = billing.calculateTotalTax();
        double totalCost = item.getPrice() + tax;

        try {
            // Evaluasi Keamanan Rekening (Pemicu Custom Checked Exception)
            validateSecurity(userBalance, totalCost);

            // Tampilkan Nota ke View sebelum eksekusi pembayaran dilakukan
            view.displayReceipt(receiptToken, item.getProductName(), item.getPrice(), tax, totalCost);

            // Eksekusi Strategy Pattern dinamis via Abstraksi Interface (DIP)
            PaymentStrategy strategy = PaymentFactory.getMethod(method);
            strategy.pay(totalCost);

            FinanceLogger.getInstance().log("Transaksi " + receiptToken + " sukses dibukukan.");

        } catch (PaymentException.InsufficientBalanceException | PaymentException.FraudDetectedException e) {
            // MULTI-CATCH BLOK: Menangkap ragam custom exception kustom sekaligus
            FinanceLogger.getInstance().log("Transaksi gagal akibat gangguan keamanan/saldo.");
            view.displayError(e.getMessage());
        }
    }

    // Method Helper Validasi Aturan
    private void validateSecurity(double balance, double cost) 
            throws PaymentException.InsufficientBalanceException, PaymentException.FraudDetectedException {
        if (cost > 10_000_000) {
            throw new PaymentException.FraudDetectedException("Deteksi pencucian uang! Transaksi melebihi batas regulasi.");
        }
        if (balance < cost) {
            throw new PaymentException.InsufficientBalanceException("Saldo saat ini tidak mencukupi tagihan.");
        }
    }

    // JEBAKAN KUIS UTAMA: Demonstrasi Mekanik Try-Return-Finally (Rollback Status)
    public int simulateDatabaseRollback() {
        try {
            System.out.println("   [Controller-Try] Mencoba melepas kunci tabel DB... Mengembalikan status 200 (OK)");
            return 200; // Tertahan sementara di memori stack
        } finally {
            System.out.println("   [Controller-Finally] Wajib mematikan pool koneksi database SSL...");
            return 500; // MENANGKAN PERTARUNGAN! Nilai return di blok finally menimpa try.
        }
    }
}