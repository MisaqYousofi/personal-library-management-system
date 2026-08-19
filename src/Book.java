class Book {

    private String title;
    private String author;
    private String publicationDate;
    private String genre;
    private boolean isAvailable;

    public Book(String title, String author, String publicationDate, String genre) {
        this.title = title;
        this.author = author;
        this.publicationDate = publicationDate;
        this.genre = genre;
        this.isAvailable = true;
    }

    public void displayInfo() {
        System.out.println("--------------------------------------------------------");
        System.out.println("Book title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Publication date: " + publicationDate);
        System.out.println("Genre: " + genre);
        System.out.println("Is it available: " + isAvailable);
    }

    public void borrow() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println(title + " has been borrowed.");
        } else {
            System.out.println(title + " is already borrowed.");
        }
    }

    public void returnBook() {
        if (!isAvailable) {
            isAvailable = true;
            System.out.println(title + " has been returned.");
        } else {
            System.out.println(title + " is already available.");
        }
    }

    public boolean isAvailable() {
        return isAvailable;
    }
}
