package uas;

public class Merchandise extends Item {

    private String size;
    private String material;

    public Merchandise(String id, String name, double price, int stock,
                       String category, String size, String material) {
        super(id, name, price, stock, category);
        this.size = size;
        this.material = material;
    }

    public String getSize() {
        return size;
    }

    public String getMaterial() {
        return material;
    }

    @Override
    public double countDiscount(int quantity) {
        // Contoh aturan: beli >= 3 merchandise diskon 5% dari total harga
        double total = price * quantity;
        if (quantity >= 3) {
            return 0.05 * total;
        }
        return 0.0;
    }

    @Override
    public void printDetails() {
        System.out.println("=== MERCHANDISE ===");
        System.out.println("ID       : " + id);
        System.out.println("Nama     : " + name);
        System.out.println("Kategori : " + category);
        System.out.println("Harga    : " + price);
        System.out.println("Stok     : " + stock);
        System.out.println("Ukuran   : " + size);
        System.out.println("Material : " + material);
        System.out.println("------------------------");
    }
}
