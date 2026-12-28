
class Book {

    int ISBN;
    String title;
    String author;

    static int totalBooks = 0;

    static {
        System.out.println("Library Book Management System is Ready!");
    }

    Book(int ISBN, String title, String author) {
        this.ISBN = ISBN;
        this.title = title;
        this.author = author;

        totalBooks++;
    }

    void display() {
        System.out.println("ISBN: " + ISBN);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }

    public static void main(String[] args) {

        Book b1 = new Book(101, "Java Basics", "James");
        Book b2 = new Book(102, "Python Programming", "Guido");
        Book b3 = new Book(103, "C Programming", "Dennis");

        b1.display();
        b2.display();
        b3.display();

        System.out.println("Total Books: " + Book.totalBooks);
    }
}
