// By Deng Yihan and Li Yixuan
public class Album {
    private String id;
    private String title;
    private Artist artist;
    private int releaseYear;
    private double price;
    private int stockQuantity;
    private String format;

    public Album(String id, String title, Artist artist, int releaseYear,
                 double price, int stockQuantity, String format) {
        this.id = id;
        this.title = title;
        this.artist = artist;
        this.releaseYear = releaseYear;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.format = format;
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public Artist getArtist() { return artist; }
    public void setArtist(Artist artist) { this.artist = artist; }
    public int getReleaseYear() { return releaseYear; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(int stockQuantity) { this.stockQuantity = stockQuantity; }
    public String getFormat() { return format; }

    public double getTotalValue() {
        return price * stockQuantity;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Title: " + title + ", Artist: " + artist.getName() +
                ", Year: " + releaseYear + ", Price: $" + String.format("%.2f", price) +
                ", Stock: " + stockQuantity + ", Format: " + format +
                ", Value: $" + String.format("%.2f", getTotalValue());
    }
}

