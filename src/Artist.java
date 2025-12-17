public class Artist  //By Deng Yihan and Li Yixuan
{
    private String id;
    private String name;
    private String genre;
    private int yearFormed;

    public Artist(String id, String name, String genre, int yearFormed)
    {
        this.id = id;
        this.name = name;
        this.genre = genre;
        this.yearFormed = yearFormed;
    }

    public String getId() {return id;}
    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
    public String getGenre() {return genre;}
    public void setGenre(String genre) {this.genre = genre;}
    public int getYearFormed() {return yearFormed;}
    public void setYearFormed(int yearFormed) {this.yearFormed = yearFormed;}

    public String toString(){
        return "ID: " + id + ", Name: " + name + ", Genre: " + genre + ", Year Formed: " + yearFormed;
    }
}
