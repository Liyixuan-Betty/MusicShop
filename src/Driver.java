import java.sql.SQLOutput;
import java.util.Scanner;
import java.util.ArrayList;

public class Driver
{
    // By Li Yixuan
    MusicShop musicShop;
    Scanner input =new Scanner(System.in);
    public static void main(String[] args)
    {
        System.out.println();
        System.out.println("==================================");
        System.out.println("   MUSIC SHOP INVENTORY SYSTEM");
        System.out.println("==================================");
        System.out.println();
        Driver driver =new Driver();
        driver.runMenu();
    } //end of main

    public Driver()
    {
        musicShop = new MusicShop();
    }
    public void addArtist()
    {
        musicShop.addArtist();
    }
    public void listArtist()
    {
        musicShop.listArtist();
    }
    public void addAlbum()
    {
        musicShop.addAlbum();
    }
    public void listAlbum()
    {
        musicShop.listAlbum();
    }

    // By Li Yixuan
    private int getMenuOption()
    {
        System.out.println("""
                ---------------------------------
                      Music Shop Main Menu
                ---------------------------------
                1) Artist Management
                2) Album Management
                3) Search Functions
                4) Sales & Restocking
                5) Reports & Analytics
                0) Exit
                ===>>""");
        int option = input.nextInt();
        input.nextLine();
        return option;
    }

    // By Deng Yihan
    private int getArtistsMenyOption()
    {
        System.out.println("""
                ---------------------------------
                      Artists Management
                ---------------------------------
                1) Add New Artists
                2) List All Artists
                3) Search Artists by ID
                4) Search Artists by Name
                5) Update Artists
                6) Delete Artists
                7) Back to Main Menu
                ===>>""");
        int option = input.nextInt();
        input.nextLine();
        return option;
    }

    // By Zhou Zihan
    private int getAlbumMenuOption()
    {
        System.out.println("""
                ---------------------------------
                        Album Management
                ---------------------------------
                1) Add New Album
                2) List All Albums
                3) Search Album by ID
                4) Search Album
                5) Update Album
                6) Delete Album
                7) Back to Main Menu
                ==>>""");
        int option = input.nextInt();
        input.nextLine();
        return option;
    }

    // By Li Yixuan,
    // but finished them after search and report functions in MusicShop has been done by AI
    private int getSearchMenuOption()
    {
        System.out.println("""
                ---------------------------------
                         Search Functions
                ---------------------------------
                1) Search by Price Range
                2) Search Low Stock
                3) Search by Format
                4) Search by Genre
                5) Back to Main Menu
                ==>>""");
        int option = input.nextInt();
        input.nextLine();
        return option;
    }

    private int getReportsMenuOption()
    {
        System.out.println("""
                ---------------------------------
                      Reports & Analytics
                ---------------------------------
                1) Inventory Summary
                2) Export to CSV
                3) Total Inventory Value
                4) Artist Statistics
                5) Back to Main Menu
                ==>>""");
        int option =  input.nextInt();
        input.nextLine();
        return option;
    }

    // By Zhou Zihan
    private int getSalesMenuOption()
    {
        System.out.println("""
                ---------------------------------
                       Sales & Restocking
                ---------------------------------
                1) Sell Album
                2) Restock Album
                3) Back to Main Menu
                ==>>""");
        int option = input.nextInt();
        input.nextLine();
        return option;
    }

    // By Li Yixuan
    private void runMenu()
    {
        int option = getMenuOption();
        while(option != 0)
        {
            switch(option)
            {
                case 1-> artistManagementMenu();
                case 2-> albumManagementMenu();
                case 3-> searchMenu();
                case 4-> salesMenu();
                case 5-> reportsMenu();
                default -> System.out.println("Invalid option entered: "+ option);
            } //end of switch

            System.out.println("\nPress enter key to continue...");
            input.nextLine();
            input.nextLine();

            option = getMenuOption();
        } //end of while
    } //end of renMenu

    // By Deng Yihan
    private void artistManagementMenu() {
        int option = getArtistsMenyOption();
        while (option != 7)
        {
            switch (option)
            {
                case 1 -> addArtist();
                case 2 -> listArtist();
                case 3 -> musicShop.searchArtistById();
                case 4 -> musicShop.searchArtistsByName();
                case 5 -> musicShop.updateArtist();
                case 6 -> musicShop.deleteArtist();
                default -> System.out.println("Invalid option entered: "+ option);
            } // end of switch
            System.out.println("\nPress enter key to continue...");
            input.nextLine();
            input.nextLine();

            option = getArtistsMenyOption();
        }
    }

    // By Zhou Zihan
    private void albumManagementMenu() {
        int option = getAlbumMenuOption();
        while(option != 7) {
            switch (option) {
                case 1-> addAlbum();
                case 2-> listAlbum();
                case 3-> musicShop.searchAlbumById();
                case 4-> musicShop.searchAlbums();
                case 5-> musicShop.updateAlbum();
                case 6-> musicShop.deleteAlbum();
                default -> System.out.println("Invalid option entered: " + option);
            } //end of switch

            System.out.println("\nPress enter key to continue...");
            input.nextLine();
            input.nextLine();

            option = getAlbumMenuOption();
        } //end of while
    }

    // By Li Yixuan,
    // but finished them after search and report functions in MusicShop has been done by AI
    private void searchMenu() {
        int option = getSearchMenuOption();
        while(option != 5) {
            switch(option) {
                case 1-> musicShop.searchByPriceRange();
                case 2-> musicShop.searchLowStock();
                case 3-> musicShop.searchByFormat();
                case 4-> musicShop.searchByGenre();
                default -> System.out.println("Invalid option entered: " + option);
            } //end of switch

            System.out.println("\nPress enter key to continue...");
            input.nextLine();
            input.nextLine();

            option = getSearchMenuOption();
        } //end of while
    }

    // By Zhou Zihan
    private void salesMenu() {
        int option = getSalesMenuOption();
        while (option != 3)
        {
            switch (option)
            {
                case 1 -> musicShop.sellAlbum();
                case 2 -> musicShop.restockAlbum();
                default -> System.out.println("Invalid option entered: "+ option);
            }
            System.out.println("\nPress enter key to continue...");
            input.nextLine();
            input.nextLine();

            option = getSalesMenuOption();
        }
    }

    // By Li Yixuan,
    // but finished them after search and report functions in MusicShop has been done by AI
    private void reportsMenu()
    {
        int option = getReportsMenuOption();
        while(option != 5)
        {
            switch(option)
            {
                case 1-> musicShop.showInventorySummary();
                case 2-> musicShop.exportToCSV();
                case 3-> musicShop.showTotalValue();
                case 4-> musicShop.showArtistStatistics();
                default -> System.out.println("Invalid option entered: " + option);
            } //end of switch

            System.out.println("\nPress enter key to continue...");
            input.nextLine();
            input.nextLine();

            option = getReportsMenuOption();
        } //end of while
    }
} //end of class
