package Assignment_10.Assignment_10_Book;

public interface IBook {
    void addBook(Book book);
    boolean updateBookById(String id);
    void displayDetails();
    double calculatePrice();
}


