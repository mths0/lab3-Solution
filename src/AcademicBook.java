public class AcademicBook extends Book {
    private String subject;

    public AcademicBook(String title, String auteur, String ISBN, double price, int stock, String subject) {
        super(title, auteur, ISBN, price, stock);
        this.subject = subject;
    }

    public String setSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    @Override
    public String getMediaType() {
        if (isBestSeller())
            return "Bestselling AcademicBook";
        return "AcademicBook";
    }

    @Override
    public String toString() {
        return "AcademicBook[ title=" + super.getTitle() +
                ", auteur=" + super.getAuteur() +
                ", ISBN=" + super.getISBN() +
                ", price=" + super.getPrice() +
                ", stock=" + super.getStock() +
                ", rating=" + getAverageRating() +
                ", subject=" + subject +
                "]";
    }


}
