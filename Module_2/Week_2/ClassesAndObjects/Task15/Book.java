package Module_2.Week_2.ClassesAndObjects.Task15;

public class Book {
    int id;
    String bookName;
    String authorName;

    public Book(int id, String bookName, String authorName) {
        this.id = id;
        this.bookName = bookName;
        this.authorName = authorName;
    }

    public Book() {
    }

    String getData() {
        return "ID: " + id + ". Name: " + bookName + ". Author: " + authorName + ".";
    }

    @Override
    public String toString() {
        return "ID: " + id +
                ". Name: " + bookName  +
                ". Author: " + authorName +
                '.';
    }
}
