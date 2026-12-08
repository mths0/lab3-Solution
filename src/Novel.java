public class Novel extends Book {
    private String genre;

    public Novel(String title, String auteur, String ISBN, double price, int stock, String genre) {
        super(title, auteur, ISBN, price, stock);
        this.genre = genre;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    @Override
    public String getMediaType() {
        if (isBestSeller())
            return "Bestselling Novel";
        return "Novel";
    }

    @Override
    public String toString() {
        return "Novel[ title=" + super.getTitle() +
                ", auteur=" + super.getAuteur() +
                ", ISBN=" + super.getISBN() +
                ", price=" + super.getPrice() +
                ", stock=" + super.getStock() +
                ", rating=" + getAverageRating() +
                ", genre=" + genre +
                "]";
    }
}
