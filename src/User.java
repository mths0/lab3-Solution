import java.util.Arrays;

public class User {

    private String username;
    private String email;
    private Media[] purchaseMediaList;
    private Media[] shoppingCart;


    public User(String username, String email) {
        this.username = username;
        this.email = email;
        this.purchaseMediaList = new Media[10];
        this.shoppingCart = new Media[10];
    }

    public void addToCart(Media media) {
        if (isArrayFull(shoppingCart)) {
            shoppingCart = expandArray(shoppingCart);
        }
        for (int i = 0; i < shoppingCart.length; i++) {
            if (shoppingCart[i] == null) {
                shoppingCart[i] = media;
                break;
            }
        }
    }

    public void removeFromCart(Media media) {
        for (int i = 0; i < shoppingCart.length; i++) {
            if (shoppingCart[i] != null) {
                if (shoppingCart[i].getISBN().equalsIgnoreCase(media.getISBN())) {
                    shoppingCart[i] = null;
                    return;
                }
            }
        }
        System.out.println("Item is not in your cart");
    }

    //? how to reach book to update stock
    public void checkout() {

        for (int i = 0; i < shoppingCart.length; i++) {

            if (shoppingCart[i] != null) {

                if (shoppingCart[i] instanceof Book) { //! this is the only way
                    ((Book) shoppingCart[i]).purchase(this);
                } else {
                    addToPurchaseMediaList(shoppingCart[i]);

                }
                shoppingCart[i] = null;
            }
        }
    }

    // helper
    private boolean isArrayFull(Media[] media) {
        for (Media m : media) {
            if (m == null)
                return false;
        }
        return true;
    }

    private Media[] expandArray(Media[] media) {
        Media[] newMedia = new Media[media.length + 10];
        for (int i = 0; i < media.length; i++) {
            newMedia[i] = media[i];
        }
        return newMedia;
    }

    public void addToPurchaseMediaList(Media media) {

        if (isArrayFull(purchaseMediaList)) {
            purchaseMediaList = expandArray(purchaseMediaList);
        }
        for (int i = 0; i < purchaseMediaList.length; i++) {
            if (purchaseMediaList[i] == null) {
                purchaseMediaList[i] = media;
                return;
            }
        }
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Media[] getPurchaseMediaList() {
        return purchaseMediaList;
    }

    public void setPurchaseMediaList(Media[] purchaseMediaList) {
        this.purchaseMediaList = purchaseMediaList;
    }

    public Media[] getShoppingCart() {
        return shoppingCart;
    }

    public void setShoppingCart(Media[] shoppingCart) {
        this.shoppingCart = shoppingCart;
    }

    @Override
    public String toString() {
        return "User{" +
                "username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", purchaseMediaList=" + Arrays.toString(purchaseMediaList) +
                ", shoppingCart=" + Arrays.toString(shoppingCart) +
                '}';
    }
}
