package models;

public class PaymentException {
    
    // Custom Exception 1: Saldo kurang
    public static class InsufficientBalanceException extends Exception {
        public InsufficientBalanceException(String message) {
            super("TRANSACTION ERROR: " + message);
        }
    }

    // Custom Exception 2: Deteksi Fraud / Bahaya siber
    public static class FraudDetectedException extends Exception {
        public FraudDetectedException(String message) {
            super("SECURITY CRITICAL: " + message);
        }
    }
}