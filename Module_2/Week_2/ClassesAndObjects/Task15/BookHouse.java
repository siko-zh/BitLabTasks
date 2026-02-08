package Module_2.Week_2.ClassesAndObjects.Task15;

public class BookHouse {
    Book[] books = new Book[1000];
    int size = 0;

    void addBook(Book book) {
        books[size] = book;
        size++;
    }
    void printBooks() {
        for (int i = 0; i < size; i++) {
            System.out.println(books[i].toString());
        }
    }
}
