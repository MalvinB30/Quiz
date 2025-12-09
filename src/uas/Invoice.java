package uas;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Invoice implements Printable {

    private int invoiceNumber;
    private LocalDateTime purchaseDate;
    private List<Item> items;
    private List<Integer> quantities;
    private double totalAmount;

    public Invoice(int invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
        this.purchaseDate = LocalDateTime.now();
        this.items = new ArrayList<>();
        this.quantities = new ArrayList<>();
        this.totalAmount = 0.0;
    }

    public int getInvoiceNumber() {
        return invoiceNumber;
    }

    public LocalDateTime getPurchaseDate() {
        return purchaseDate;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void addItem(Item item, int quantity) {
        items.add(item);
        quantities.add(quantity);

        double subtotal = item.getPrice() * quantity;
        double discount = item.countDiscount(quantity);
        totalAmount += (subtotal - discount);
    }

    @Override
    public void printDetails() {
        System.out.println("===== INVOICE #" + invoiceNumber + " =====");
        System.out.println("Tanggal   : " + purchaseDate);
        System.out.println("Daftar Item:");

        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            int qty = quantities.get(i);

            double subtotal = item.getPrice() * qty;
            double discount = item.countDiscount(qty);
            double afterDiscount = subtotal - discount;

            System.out.println((i + 1) + ". " + item.getName());
            System.out.println("   Qty       : " + qty);
            System.out.println("   Harga     : " + item.getPrice());
            System.out.println("   Subtotal  : " + subtotal);
            System.out.println("   Diskon    : " + discount);
            System.out.println("   Bayar     : " + afterDiscount);
        }

        System.out.println("----------------------------");
        System.out.println("TOTAL BAYAR: " + totalAmount);
        System.out.println("============================");
    }
}

