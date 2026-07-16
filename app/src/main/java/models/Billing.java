package models;

public interface Taxable {
    double getTaxAmount();
}

// Model Produk Digital konkret yang mengimplementasikan Taxable
public class DigitalGood implements Taxable {
    private String productName;
    private double price;

    public DigitalGood(String productName, double price) {
        this.productName = productName;
        this.price = price;
    }

    @Override
    public double getTaxAmount() { 
        return this.price * 0.11; // Standard Pajak PPN 11%
    }
    
    public double getPrice() { return price; }
    public String getProductName() { return productName; }
}

// Generic Wrapper untuk enkapsulasi payload/data transaksi apa saja
public class TransactionPayload<T> {
    private T data;
    public TransactionPayload(T data) { this.data = data; }
    public T getData() { return data; }
}

// Bounded Generic Class: Hanya memproses item yang memiliki kontrak Taxable
public class BillingProcessor<T extends Taxable> {
    private T item;

    public BillingProcessor(T item) { 
        this.item = item; 
    }
    
    public double calculateTotalTax() {
        return item.getTaxAmount();
    }
}