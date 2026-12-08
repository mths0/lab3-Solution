public class Store {
    private User[] users;
    private Media[] media;


    public Store() {
        users = new User[10];
        media = new Media[10];
    }

    public void addUser(User user) {

        if (isUsersArrayFull(users)) {
            users = expandUsersArray(users);
        }
        for (int i = 0; i < users.length; i++) {
            if (users[i] == null) {
                users[i] = user;
                return;
            }
        }
        System.out.println("User was not added");
    }

    public User[] displayUsers() {
        return users;
    }

    public Media[] displayMedia() {
        return media;
    }

    public void addMedia(Media media) {

        if (isMediaArrayFull(this.media)) {
            this.media = expandMediaArray(this.media);
        }
        for (int i = 0; i < this.media.length; i++) {
            if (this.media[i] == null) {
                this.media[i] = media;
                return;
            }
        }
        System.out.println("Media was not added");
    }


    public Book searchBook(String title) {
        for (Media media : media) {
            if (media != null) {
                if ((media.getMediaType().equalsIgnoreCase("Bestselling Book") || media.getMediaType().equalsIgnoreCase("Book")) && media.getTitle().equalsIgnoreCase(title))
                    return (Book) media;
            }
        }
        System.out.println("Book not found");
        return null;
    }

    // helper
    private boolean isUsersArrayFull(User[] users) {
        for (User user : Store.this.users) {
            if (user == null)
                return false;
        }
        return true;
    }

    private User[] expandUsersArray(User[] users) {
        User[] newUser = new User[users.length + 10];
        for (int i = 0; i < users.length; i++) {
            newUser[i] = users[i];
        }
        return newUser;
    }

    private boolean isMediaArrayFull(Media[] media) {
        for (Media m : media) {
            if (m == null)
                return false;
        }
        return true;
    }

    private Media[] expandMediaArray(Media[] media) {
        Media[] newMedia = new Media[media.length + 10];
        for (int i = 0; i < media.length; i++) {
            newMedia[i] = media[i];
        }
        return newMedia;
    }

    public User[] getUsers() {
        return users;
    }

    public void setUsers(User[] users) {
        this.users = users;
    }

    public Media[] getMedia() {
        return media;
    }

    public void setMedia(Media[] media) {
        this.media = media;
    }
}
