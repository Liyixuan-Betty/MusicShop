import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class MusicShop {
    private ArrayList<Artist> artists;
    private ArrayList<Album> albums;
    private Scanner input;

    public MusicShop() {
        artists = new ArrayList<>();
        albums = new ArrayList<>();
        input = new Scanner(System.in);
    }

    // ==================== 艺术家管理方法 ====================
    public void addArtist() {
        System.out.println("\n--- Add New Artist ---");

        try {
            System.out.print("Artist ID: ");
            String id = input.nextLine();

            if (findArtistById(id) != null) {
                System.out.println("Artist ID already exists!");
                return;
            }

            System.out.print("Artist Name: ");
            String name = input.nextLine();

            System.out.print("Genre: ");
            String genre = input.nextLine();

            System.out.print("Year Formed: ");
            int year = input.nextInt();
            input.nextLine(); // 清除缓冲区

            Artist artist = new Artist(id, name, genre, year);
            artists.add(artist);
            System.out.println("Artist added successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            input.nextLine();
        }
    }

    public void listArtists() {
        System.out.println("\n--- All Artists ---");

        if (artists.isEmpty()) {
            System.out.println("No artists found.");
            return;
        }

        for (int i = 0; i < artists.size(); i++) {
            System.out.println((i + 1) + ". " + artists.get(i));
        }
        System.out.println("Total: " + artists.size() + " artists");
    }

    public void listArtist(){
        listArtist();
    }

    public void searchArtistById() {
        System.out.println("\n--- Search Artist by ID ---");
        System.out.print("Enter Artist ID: ");
        String id = input.nextLine();

        Artist artist = findArtistById(id);
        if (artist != null) {
            System.out.println("Found: " + artist);
        } else {
            System.out.println("Artist not found.");
        }
    }

    public void searchArtistsByName() {
        System.out.println("\n--- Search Artists by Name ---");
        System.out.print("Enter artist name to search: ");
        String name = input.nextLine();

        System.out.println("\nSearch Results:");
        boolean found = false;

        for (Artist artist : artists) {
            if (artist.getName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println(artist);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No artists found.");
        }
    }

    public void updateArtist() {
        System.out.println("\n--- Update Artist ---");
        System.out.print("Enter Artist ID to update: ");
        String id = input.nextLine();

        Artist artist = findArtistById(id);
        if (artist == null) {
            System.out.println("Artist not found.");
            return;
        }

        System.out.println("Current: " + artist);
        System.out.println("\nEnter new details:");

        System.out.print("New Name: ");
        artist.setName(input.nextLine());

        System.out.print("New Genre: ");
        artist.setGenre(input.nextLine());

        System.out.print("New Year: ");
        artist.setYearFormed(input.nextInt());
        input.nextLine();

        System.out.println("Artist updated successfully!");
    }

    public void deleteArtist() {
        System.out.println("\n--- Delete Artist ---");
        System.out.print("Enter Artist ID to delete: ");
        String id = input.nextLine();

        Artist artist = findArtistById(id);
        if (artist == null) {
            System.out.println("Artist not found.");
            return;
        }

        // 检查是否有相关专辑
        for (Album album : albums) {
            if (album.getArtist().getId().equals(id)) {
                System.out.println("Cannot delete! This artist has albums.");
                return;
            }
        }

        artists.remove(artist);
        System.out.println("Artist deleted successfully!");
    }

    // ==================== 专辑管理方法 ====================
    public void addAlbum() {
        System.out.println("\n--- Add New Album ---");

        try {
            if (artists.isEmpty()) {
                System.out.println("No artists available. Add an artist first!");
                return;
            }

            System.out.print("Album ID: ");
            String id = input.nextLine();

            if (findAlbumById(id) != null) {
                System.out.println("Album ID already exists!");
                return;
            }

            System.out.print("Album Title: ");
            String title = input.nextLine();

            // 选择艺术家
            System.out.println("\nSelect Artist:");
            for (int i = 0; i < artists.size(); i++) {
                System.out.println((i + 1) + ". " + artists.get(i).getName());
            }

            System.out.print("Enter artist number: ");
            int artistNum = input.nextInt() - 1;
            input.nextLine();

            if (artistNum < 0 || artistNum >= artists.size()) {
                System.out.println("Invalid artist number!");
                return;
            }

            Artist selectedArtist = artists.get(artistNum);

            System.out.print("Release Year: ");
            int year = input.nextInt();

            System.out.print("Price: ");
            double price = input.nextDouble();

            System.out.print("Stock Quantity: ");
            int stock = input.nextInt();
            input.nextLine(); // 清除缓冲区

            System.out.print("Format (CD/Vinyl/Digital/Cassette): ");
            String format = input.nextLine();

            Album album = new Album(id, title, selectedArtist, year, price, stock, format);
            albums.add(album);
            System.out.println("Album added successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            input.nextLine();
        }
    }

    public void listAlbum() {
        System.out.println("\n--- All Albums ---");

        if (albums.isEmpty()) {
            System.out.println("No albums found.");
            return;
        }

        for (int i = 0; i < albums.size(); i++) {
            System.out.println((i + 1) + ". " + albums.get(i));
        }
        System.out.println("Total: " + albums.size() + " albums");
    }

    public void listAlbums(){
        listAlbum();
    }

    public void searchAlbumById() {
        System.out.println("\n--- Search Album by ID ---");
        System.out.print("Enter Album ID: ");
        String id = input.nextLine();

        Album album = findAlbumById(id);
        if (album != null) {
            System.out.println("Found: " + album);
        } else {
            System.out.println("Album not found.");
        }
    }

    public void searchAlbums() {
        System.out.println("\n--- Search Albums ---");
        System.out.print("Enter search term (title or artist): ");
        String term = input.nextLine().toLowerCase();

        System.out.println("\nSearch Results:");
        boolean found = false;

        for (Album album : albums) {
            if (album.getTitle().toLowerCase().contains(term) ||
                    album.getArtist().getName().toLowerCase().contains(term)) {
                System.out.println(album);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No albums found.");
        }
    }

    public void updateAlbum() {
        System.out.println("\n--- Update Album ---");
        System.out.print("Enter Album ID to update: ");
        String id = input.nextLine();

        Album album = findAlbumById(id);
        if (album == null) {
            System.out.println("Album not found.");
            return;
        }

        System.out.println("Current: " + album);
        System.out.println("\nEnter new details:");

        System.out.print("New Title: ");
        album.setTitle(input.nextLine());

        System.out.println("\nSelect new Artist:");
        for (int i = 0; i < artists.size(); i++) {
            System.out.println((i + 1) + ". " + artists.get(i).getName());
        }

        System.out.print("Enter artist number: ");
        int artistNum = input.nextInt() - 1;

        if (artistNum >= 0 && artistNum < artists.size()) {
            album.setArtist(artists.get(artistNum));
        }

        System.out.print("New Price: ");
        album.setPrice(input.nextDouble());

        System.out.print("New Stock: ");
        album.setStockQuantity(input.nextInt());
        input.nextLine();

        System.out.println("Album updated successfully!");
    }

    public void deleteAlbum() {
        System.out.println("\n--- Delete Album ---");
        System.out.print("Enter Album ID to delete: ");
        String id = input.nextLine();

        Album album = findAlbumById(id);
        if (album == null) {
            System.out.println("Album not found.");
            return;
        }

        albums.remove(album);
        System.out.println("Album deleted successfully!");
    }

    // ==================== 搜索功能（Driver类需要的）====================
    public void searchByPriceRange() {
        System.out.println("\n--- Search by Price Range ---");

        try {
            System.out.print("Minimum price: ");
            double min = input.nextDouble();

            System.out.print("Maximum price: ");
            double max = input.nextDouble();
            input.nextLine(); // 清除缓冲区

            System.out.println("\nAlbums in price range $" + min + " - $" + max + ":");
            boolean found = false;

            for (Album album : albums) {
                if (album.getPrice() >= min && album.getPrice() <= max) {
                    System.out.println(album);
                    found = true;
                }
            }

            if (!found) {
                System.out.println("No albums found.");
            }

        } catch (Exception e) {
            System.out.println("Error: Invalid input.");
            input.nextLine();
        }
    }

    public void searchLowStock() {
        System.out.println("\n--- Low Stock Albums ---");
        System.out.println("Albums with 5 or less in stock:");

        boolean found = false;
        for (Album album : albums) {
            if (album.getStockQuantity() <= 5) {
                System.out.println(album);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No low stock albums.");
        }
    }

    public void searchByFormat() {
        System.out.println("\n--- Search by Format ---");
        System.out.print("Enter format (CD/Vinyl/Digital/Cassette): ");
        String format = input.nextLine();

        System.out.println("\nAlbums with format " + format + ":");
        boolean found = false;

        for (Album album : albums) {
            if (album.getFormat().equalsIgnoreCase(format)) {
                System.out.println(album);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No albums found with format " + format);
        }
    }

    public void searchByGenre() {
        System.out.println("\n--- Search by Genre ---");
        System.out.print("Enter genre to search: ");
        String genre = input.nextLine();

        System.out.println("\nAlbums in genre " + genre + ":");
        boolean found = false;

        for (Album album : albums) {
            if (album.getArtist().getGenre().equalsIgnoreCase(genre)) {
                System.out.println(album);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No albums found in genre " + genre);
        }
    }

    // ==================== 销售功能 ====================
    public void sellAlbum() {
        System.out.println("\n--- Sell Album ---");
        System.out.print("Enter Album ID: ");
        String id = input.nextLine();

        Album album = findAlbumById(id);
        if (album == null) {
            System.out.println("Album not found.");
            return;
        }

        System.out.println("Album: " + album.getTitle());
        System.out.println("Current stock: " + album.getStockQuantity());
        System.out.println("Price: $" + album.getPrice());

        System.out.print("Quantity to sell: ");
        int quantity = input.nextInt();
        input.nextLine();

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        if (album.getStockQuantity() < quantity) {
            System.out.println("Not enough stock!");
            return;
        }

        album.setStockQuantity(album.getStockQuantity() - quantity);
        double total = album.getPrice() * quantity;

        System.out.println("Sale successful!");
        System.out.println("Total: $" + total);
        System.out.println("Remaining stock: " + album.getStockQuantity());
    }

    public void restockAlbum() {
        System.out.println("\n--- Restock Album ---");
        System.out.print("Enter Album ID: ");
        String id = input.nextLine();

        Album album = findAlbumById(id);
        if (album == null) {
            System.out.println("Album not found.");
            return;
        }

        System.out.println("Album: " + album.getTitle());
        System.out.println("Current stock: " + album.getStockQuantity());

        System.out.print("Quantity to add: ");
        int quantity = input.nextInt();
        input.nextLine();

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        album.setStockQuantity(album.getStockQuantity() + quantity);
        System.out.println("Restock successful!");
        System.out.println("New stock: " + album.getStockQuantity());
    }

    // ==================== 报告功能（Driver类需要的）====================
    public void showInventorySummary() {
        System.out.println("\n--- Inventory Summary ---");
        System.out.println("Total Artists: " + artists.size());
        System.out.println("Total Albums: " + albums.size());

        if (!albums.isEmpty()) {
            double totalValue = 0;
            for (Album album : albums) {
                totalValue += album.getTotalValue();
            }
            System.out.printf("Total Inventory Value: $%.2f%n", totalValue);

            // 按格式统计
            int cd = 0, vinyl = 0, digital = 0, cassette = 0;
            for (Album album : albums) {
                switch (album.getFormat().toLowerCase()) {
                    case "cd": cd++; break;
                    case "vinyl": vinyl++; break;
                    case "digital": digital++; break;
                    case "cassette": cassette++; break;
                }
            }

            System.out.println("\nAlbums by Format:");
            System.out.println("CD: " + cd);
            System.out.println("Vinyl: " + vinyl);
            System.out.println("Digital: " + digital);
            System.out.println("Cassette: " + cassette);
        }
    }

    public void exportToCSV() {
        System.out.println("\n--- Export to CSV ---");

        if (albums.isEmpty()) {
            System.out.println("No albums to export.");
            return;
        }

        try {
            System.out.print("Enter filename (without .csv): ");
            String filename = input.nextLine();

            if (filename.isEmpty()) {
                filename = "music_shop_data";
            }

            PrintWriter writer = new PrintWriter(new FileWriter(filename + ".csv"));

            // 写入标题行
            writer.println("AlbumID,Title,Artist,Genre,ReleaseYear,Price,Stock,Format,TotalValue");

            // 写入数据行
            for (Album album : albums) {
                writer.printf("%s,\"%s\",\"%s\",\"%s\",%d,%.2f,%d,%s,%.2f%n",
                        album.getId(),
                        album.getTitle(),
                        album.getArtist().getName(),
                        album.getArtist().getGenre(),
                        album.getReleaseYear(),
                        album.getPrice(),
                        album.getStockQuantity(),
                        album.getFormat(),
                        album.getTotalValue());
            }

            writer.close();
            System.out.println("Data exported to " + filename + ".csv");
            System.out.println("Total records: " + albums.size());

        } catch (IOException e) {
            System.out.println("Error exporting: " + e.getMessage());
        }
    }

    public void showTotalValue() {
        System.out.println("\n--- Total Inventory Value ---");

        double totalValue = 0;
        for (Album album : albums) {
            totalValue += album.getTotalValue();
        }

        System.out.printf("Total Value: $%.2f%n", totalValue);

        // 按格式显示价值
        if (!albums.isEmpty()) {
            double cdValue = 0, vinylValue = 0, digitalValue = 0, cassetteValue = 0;

            for (Album album : albums) {
                switch (album.getFormat().toLowerCase()) {
                    case "cd":
                        cdValue += album.getTotalValue();
                        break;
                    case "vinyl":
                        vinylValue += album.getTotalValue();
                        break;
                    case "digital":
                        digitalValue += album.getTotalValue();
                        break;
                    case "cassette":
                        cassetteValue += album.getTotalValue();
                        break;
                }
            }

            System.out.println("\nValue by Format:");
            System.out.printf("CD: $%.2f%n", cdValue);
            System.out.printf("Vinyl: $%.2f%n", vinylValue);
            System.out.printf("Digital: $%.2f%n", digitalValue);
            System.out.printf("Cassette: $%.2f%n", cassetteValue);
        }
    }

    public void showArtistStatistics() {
        System.out.println("\n--- Artist Statistics ---");

        if (artists.isEmpty()) {
            System.out.println("No artists found.");
            return;
        }

        System.out.println("Albums per Artist:");
        for (Artist artist : artists) {
            int albumCount = 0;
            double totalValue = 0;

            for (Album album : albums) {
                if (album.getArtist().getId().equals(artist.getId())) {
                    albumCount++;
                    totalValue += album.getTotalValue();
                }
            }

            if (albumCount > 0) {
                System.out.printf("  %s: %d albums ($%.2f)%n",
                        artist.getName(), albumCount, totalValue);
            }
        }

        // 流派统计
        java.util.HashMap<String, Integer> genreStats = new java.util.HashMap<>();
        for (Artist artist : artists) {
            String genre = artist.getGenre();
            genreStats.put(genre, genreStats.getOrDefault(genre, 0) + 1);
        }

        System.out.println("\nArtists by Genre:");
        for (String genre : genreStats.keySet()) {
            System.out.println("  " + genre + ": " + genreStats.get(genre) + " artists");
        }
    }

    // ==================== 辅助方法 ====================
    private Artist findArtistById(String id) {
        for (Artist artist : artists) {
            if (artist.getId().equalsIgnoreCase(id)) {
                return artist;
            }
        }
        return null;
    }

    private Album findAlbumById(String id) {
        for (Album album : albums) {
            if (album.getId().equalsIgnoreCase(id)) {
                return album;
            }
        }
        return null;
    }

    public void closeScanner(){
        input.close();
    }
}
