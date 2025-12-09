package uas;

import java.time.LocalDate;

public class Ticket extends Item {

    private String showName;
    private String seat;
    private LocalDate showDate;

    public Ticket(String id, String name, double price, int stock,
                  String category, String showName, String seat, LocalDate showDate) {
        super(id, name, price, stock, category);
        this.showName = showName;
        this.seat = seat;
        this.showDate = showDate;
    }

    public String getShowName() {
        return showName;
    }

    public String getSeat() {
        return seat;
    }

    public LocalDate getShowDate() {
        return showDate;
    }

    @Override
    public double countDiscount(int quantity) {
        double total = price * quantity;
        if (quantity >= 4) {
            return 0.10 * total;
        }
        return 0.0;
    }

    @Override
    public void printDetails() {
        System.out.println("=== TICKET ===");
        System.out.println("ID        : " + id);
        System.out.println("Nama Item : " + name);
        System.out.println("Show     : " + showName);
        System.out.println("Tanggal  : " + showDate);
        System.out.println("Seat     : " + seat);
        System.out.println("Kategori : " + category);
        System.out.println("Harga    : " + price);
        System.out.println("Stok     : " + stock);
        System.out.println("------------------------");
    }
}
