package uas;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static List<Item> items = new ArrayList<>();
    private static List<Invoice> invoices = new ArrayList<>();
    private static int invoiceCounter = 1;

    public static void main(String[] args) {
        seedItems();
        runMenu();
    }

    private static void seedItems() {
        items.add(new Merchandise("M001", "Kaos Drama", 100_000, 20,
                "Merchandise", "L", "Cotton"));
        items.add(new Merchandise("M002", "Hoodie Drama", 250_000, 10,
                "Merchandise", "XL", "Fleece"));

        items.add(new Recording("R001", "Album OST Drama", 150_000, 15,
                "Recording", "Various Artists", "CD", 60));
        items.add(new Recording("R002", "Original Soundtrack", 200_000, 8,
                "Recording", "Drama Cast", "Digital", 45));

        items.add(new Ticket("T001", "Tiket Gala Premiere", 300_000, 50,
                "Ticket", "Gala Premiere", "Free Seating",
                LocalDate.of(2025, 5, 10)));
        items.add(new Ticket("T002", "Tiket Show Reguler", 150_000, 100,
                "Ticket", "Regular Show", "Free Seating",
                LocalDate.of(2025, 5, 15)));
    }

    private static void runMenu() {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("===== MENU KASIR DRAMA =====");
            System.out.println("1. Lihat semua item");
            System.out.println("2. Cari item berdasarkan ID");
            System.out.println("3. Beli item");
            System.out.println("4. Lihat semua invoice");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            while (!sc.hasNextInt()) {
                System.out.println("Input harus angka!");
                sc.next();
                System.out.print("Pilih menu: ");
            }

            choice = sc.nextInt();
            sc.nextLine(); // buang newline

            switch (choice) {
                case 1:
                    showAllItems();
                    break;
                case 2:
                    searchItemById(sc);
                    break;
                case 3:
                    buyItems(sc);
                    break;
                case 4:
                    printAllInvoices();
                    break;
                case 0:
                    System.out.println("Terima kasih, program selesai.");
                    break;
                default:
                    System.out.println("Menu tidak dikenal.");
            }

        } while (choice != 0);

        sc.close();
    }

    private static void showAllItems() {
        if (items.isEmpty()) {
            System.out.println("Belum ada item.");
            return;
        }

        for (Item item : items) {
            item.printDetails();
        }
    }

    private static void searchItemById(Scanner sc) {
        System.out.print("Masukkan ID item: ");
        String id = sc.nextLine().trim();

        Item item = findItemById(id);
        if (item == null) {
            System.out.println("Item dengan ID " + id + " tidak ditemukan.");
        } else {
            item.printDetails();
        }
    }

    private static Item findItemById(String id) {
        for (Item item : items) {
            if (item.getId().equalsIgnoreCase(id)) {
                return item;
            }
        }
        return null;
    }

    private static void buyItems(Scanner sc) {
        System.out.print("Masukkan ID item yang ingin dibeli: ");
        String id = sc.nextLine().trim();

        Item item = findItemById(id);
        if (item == null) {
            System.out.println("Item tidak ditemukan.");
            return;
        }

        System.out.print("Masukkan jumlah: ");
        while (!sc.hasNextInt()) {
            System.out.println("Jumlah harus angka.");
            sc.next();
            System.out.print("Masukkan jumlah: ");
        }
        int qty = sc.nextInt();
        sc.nextLine(); 

        if (qty <= 0) {
            System.out.println("Jumlah harus > 0.");
            return;
        }

        if (qty > item.getStock()) {
            System.out.println("Stok tidak mencukupi. Stok tersedia: " + item.getStock());
            return;
        }

        // Kurangi stok
        item.setStock(item.getStock() - qty);

        // Buat invoice baru
        Invoice invoice = new Invoice(invoiceCounter++);
        invoice.addItem(item, qty);
        invoices.add(invoice);

        System.out.println("Transaksi berhasil. Detail invoice:");
        invoice.printDetails();
    }

    private static void printAllInvoices() {
        if (invoices.isEmpty()) {
            System.out.println("Belum ada transaksi.");
            return;
        }

        for (Invoice invoice : invoices) {
            invoice.printDetails();
        }
    }
}

