import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        // Making instance of various types
        Music music1 = new Music("Javac", "Mohannad", "1", 10, "ali");
        Music music2 = new Music("Not again!", "ali", "2", 3, "ali");

        Movie movie1 = new Movie("BattleBot", "Jiff", "13", 30.99, 180);
        Movie movie2 = new Movie("Home Land", "Ford", "28", 15, 70);

        Book book1 = new Book("How to java", "ali", "3", 15, 20);
        Book book2 = new Book("Clean code", "unc. bob", "4", 15, 10);

        Novel novelBook1 = new Novel("And then there were none!", "Agatha", "5", 19.99, 0, "Horror");
        Novel novelBook2 = new Novel("Sherlock Holmes", "Conan", "6", 15, 10, "Crime");

        AcademicBook academicBook1 = new AcademicBook("Math402", "Dr.hanso", "7", 99.99, 20, "Computer science");
        AcademicBook academicBook2 = new AcademicBook("Arrays", "Dr.cristiano", "8", 65, 10, "Computer science");

        // creating store and add items to it
        Store store = new Store();

        store.addMedia(music1);
        store.addMedia(music2);
        store.addMedia(movie1);
        store.addMedia(movie2);
        store.addMedia(book1);
        store.addMedia(book2);
        store.addMedia(novelBook1);
        store.addMedia(novelBook2);
        store.addMedia(academicBook1);
        store.addMedia(academicBook2);
        System.out.println("displaying all Media from the store: " + Arrays.toString(store.displayMedia()));

        System.out.println("-----");

        // creating User
        User user = new User("mths20", "mth@g.com");

        store.addUser(user);

        // adding items to the cart
        user.addToCart(novelBook1);
        user.addToCart(music1);
        user.addToCart(movie1);
        System.out.println("current Shopping Cart items: " + Arrays.toString(user.getShoppingCart()));

        System.out.println();

        // removing items from the cart
        System.out.println("removing items from the cart");
        user.removeFromCart(movie2); // test case if removing item that is not on the cart
        user.removeFromCart(music1);
        System.out.println("current Shopping Cart items after removing music: " + Arrays.toString(user.getShoppingCart()));

        System.out.println();

        // complete purchase
        System.out.println("complete purchase: ");
        System.out.println("current purchase List: " + Arrays.toString(user.getPurchaseMediaList()));
        user.checkout();
        System.out.println("purchase List after completing purchase: " + Arrays.toString(user.getPurchaseMediaList()));

        System.out.println();

        // leaving reviews
        // creating two reviews
        System.out.println("leaving reviews: ");
        Review review1 = new Review(user.getUsername(), 1, "Poor book");
        Review review5 = new Review(user.getUsername(), 5, "Good book");
        book1.addReview(review1);
        book1.addReview(review5);
        book2.addReview(review5);
        System.out.println("Book1 after two reviews " + book1);

        System.out.println();

        // Movie Related
        System.out.println("Movie Related: ");
        System.out.println(movie1.getTitle() + " movie type: " + movie1.getMediaType());
        System.out.println(movie2.getTitle() + " movie type: " + movie2.getMediaType());
        System.out.println("Watching " + movie1.getTitle());
        movie1.watch(user);

        System.out.println();

        // Music Related
        System.out.println("Music Related: ");
        System.out.println(music1.getTitle() + " music type: " + music1.getMediaType());
        System.out.println(music2.getTitle() + " music type: " + music2.getMediaType());
        System.out.println("Listening to" + music1.getTitle());
        music1.listen(user);

        System.out.println();

        // Book Related
        System.out.println("Book Related: ");
        System.out.println(book1.getTitle() + " book type: " + book1.getMediaType() + " and is bestseller? " + book1.isBestSeller() + " Rating 5/" + book1.getAverageRating());
        System.out.println(book2.getTitle() + " book type: " + book2.getMediaType() + " and is bestseller? " + book2.isBestSeller() + " Rating 5/" + book2.getAverageRating());

    }
}
