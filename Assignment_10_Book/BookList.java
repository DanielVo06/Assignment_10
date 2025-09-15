package Assignment_10.Assignment_10_Book;
import java.util.ArrayList;

public class BookList {
    private final ArrayList<Book> bookList;

    public BookList() {
        bookList = new ArrayList<>();
    }

    public void addBook(Book book) {
        bookList.add(book);
    }

    public boolean updateBookById(String id) {
        for(Book b : bookList) {
            if(b.updateBookById(id)) {
                return true;
            }
        }
        return false;
    }

    public boolean deleteBookById(String id) {
        for(Book b : bookList) {
            if(b.getId().equals(id)) {
                bookList.remove(b);
                return true;
            }
        }
        return false;
    }

    public Book findBookById(String id) {
        for(Book b : bookList) {
            if(b.getId().equals(id)) {
                return b;
            }
        }
        return null;
    }

    public void displayAllBooks() {
        for(Book b : bookList) {
            b.displayDetails();
        }
    }

    public Book findMostExpensiveBook() {
        if(bookList.isEmpty()) return null;
        Book max = bookList.get(0);
        for(Book b : bookList) {
            if(b.calculatePrice() > max.calculatePrice()) {
                max = b;
            }
        }
        return max;
    }

    public void countBooks() {
        int textCount = 0, refCount = 0;
        for(Book b : bookList) {
            if(b instanceof TextBook) textCount++;
            else if(b instanceof ReferenceBook) refCount++;
        }
        System.out.println("Number of TextBooks: " + textCount);
        System.out.println("Number of ReferenceBooks: " + refCount);
    }
}


