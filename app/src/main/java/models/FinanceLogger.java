package models;

import java.util.UUID;

// SINGLETON PATTERN: Logger tunggal terpusat untuk audit keuangan korporat
public class FinanceLogger {
    private static FinanceLogger instance;

    private FinanceLogger() {} // Mencegah instansiasi bebas

    public static FinanceLogger getInstance() {
        if (instance == null) {
            instance = new FinanceLogger();
        }
        return instance;
    }

    public void log(String message) {
        System.out.println("[AUDIT LOG - SYSTEM]: " + message);
    }
}

// FACADE PATTERN: Menyembunyikan kerumitan enkripsi ID resi transaksi belanja
public class ReceiptFacade {
    public static String generateShortToken() {
        return "TX-INV-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}