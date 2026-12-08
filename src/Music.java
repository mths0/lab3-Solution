import java.util.ArrayList;
import java.util.List;

public class Music extends Media {
    private String artist;


    public Music(String title, String auteur, String ISBN, double price, String artist) {
        super(title, auteur, ISBN, price);
        this.artist = artist;
    }

    public void listen(User user) {
        System.out.println(user.getUsername() + " is playing " + getTitle() + " By " + artist);
    }

    public List<Music> generatePlayList(List<Music> musicCatalog) {
        List<Music> generatePlayList = new ArrayList<>();

        for (Music music : musicCatalog) {
            if (music.getAuteur().equalsIgnoreCase(super.getAuteur())) {
                generatePlayList.add(music);
            }
        }
        return generatePlayList;
    }


    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    @Override
    public String getMediaType() {

        if (this.getPrice() >= 10)
            return "Premium Music";
        else
            return "Music";
    }

    @Override
    public String toString() {

        return "Music[ title=" + super.getTitle() +
                ", auteur=" + super.getAuteur() +
                ", ISBN='" + super.getISBN() +
                ", price=" + super.getPrice() +
                ", artist=" + artist +
                "]";
    }
}
