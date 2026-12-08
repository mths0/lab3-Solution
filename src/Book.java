public class Book extends Media {
    private int stock;
    private Review[] reviews;


    public Book(String title, String auteur, String ISBN, double price, int stock) {
        super(title, auteur, ISBN, price);
        this.stock = stock;
        this.reviews = new Review[10];
    }

    public void restock(int quantity) {
        stock += quantity;
    }

    public void purchase(User user) {
        if (stock <= 0) {
            System.out.println("Sorry book is out of stock");
            return;
        }
        user.addToPurchaseMediaList(this);
        stock--;
    }

    public double getAverageRating() {
        int numberOfReviews = 0;
        int sum = 0;
        for (Review review : reviews) {
            if (review != null) {
                sum += review.getRating();
                numberOfReviews++;
            }
        }
        return (double) sum / numberOfReviews;
    }

    public boolean isBestSeller() {
        if (getAverageRating() >= 4.5)
            return true;
        return false;
    }

    public void addReview(Review r) {
        if (r.getRating() > 5 || r.getRating() < 1) {
            System.out.println("review was not added, rating must be between 1-5");
            return;
        }
        for (int i = 0; i < reviews.length; i++) {

            if (reviews[i] == null) {
                reviews[i] = r;
                return;
            }
        }
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public Review[] getReviews() {
        return reviews;
    }

    public void setReviews(Review[] reviews) {
        this.reviews = reviews;
    }

    @Override
    public String getMediaType() {
        if (isBestSeller())
            return "Bestselling Book";
        return "Book";
    }

    @Override
    public String toString() {
        return "Book[ title=" + super.getTitle() +
                ", auteur=" + super.getAuteur() +
                ", ISBN=" + super.getISBN() +
                ", price=" + super.getPrice() +
                ", stock=" + stock +
                ", rating=" + getAverageRating() +
                "]";
    }
}