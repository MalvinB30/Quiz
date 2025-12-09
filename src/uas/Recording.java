package uas;

public class Recording extends Item {

    private String artist;
    private String format; 
    private double durationMinutes;

    public Recording(String id, String name, double price, int stock,
                     String category, String artist, String format, double durationMinutes) {
        super(id, name, price, stock, category);
        this.artist = artist;
        this.format = format;
        this.durationMinutes = durationMinutes;
    }

    public String getArtist() {
        return artist;
    }

    public String getFormat() {
        return format;
    }

    public double getDurationMinutes() {
        return durationMinutes;
    }

    @Override
    public double countDiscount(int quantity) {
        double total = price * quantity;
        if (quantity >= 5) {
            return 0.08 * total;
        }
        return 0.0;
    }

    @Override
    public void printDetails() {
        System.out.println("=== RECORDING ===");
        System.out.println("ID       : " + id);
        System.out.println("Judul    : " + name);
        System.out.println("Artist   : " + artist);
        System.out.println("Format   : " + format);
        System.out.println("Durasi   : " + durationMinutes + " menit");
        System.out.println("Kategori : " + category);
        System.out.println("Harga    : " + price);
        System.out.println("Stok     : " + stock);
        System.out.println("------------------------");
    }
}
