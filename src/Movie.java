import java.util.ArrayList;
import java.util.List;

public class Movie extends Media {

    private int duration; //in minutes

    public Movie(String title, String auteur, String ISBN, double price, int duration) {
        super(title, auteur, ISBN, price);
        this.duration = duration;
    }

    public void watch(User user) {
        user.addToPurchaseMediaList(this);
        System.out.println("You just bought " + getTitle() + " Movie Enjoy watching..");
    }

    public List<Movie> recommendSimilarMovies(List<Movie> movieCatalog) {
        List<Movie> recommendedMovies = new ArrayList<>();

        for (Movie movie : movieCatalog) {
            if (movie.getAuteur().equalsIgnoreCase(super.getAuteur())) {
                recommendedMovies.add(movie);
            }
        }
        return recommendedMovies;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    @Override
    public String getMediaType() {
        if (duration >= 120)
            return "Long Movie";
        return "Movie";
    }

    @Override
    public String toString() {
        return "Movie[ title=" + super.getTitle() +
                ", auteur=" + super.getAuteur() +
                ", ISBN='" + super.getISBN() +
                ", price=" + super.getPrice() +
                ", duration=" + duration +
                "]";
    }
}
