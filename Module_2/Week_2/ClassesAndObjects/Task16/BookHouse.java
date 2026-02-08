package Module_2.Week_2.ClassesAndObjects.Task16;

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
    void searchBook(String name) {
        boolean check = false;
        int index = 0;
        for (int i = 0; i < size; i++) {
            if(books[i].bookName.equals(name)) {
                check = true;
                index = i;
            }
        }
        if(check) {
            System.out.println(books[index].toString());
        } else {
            System.out.println("Data Not Found");
        }
    }
}
