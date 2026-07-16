package views;

public class PaymentView {
    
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