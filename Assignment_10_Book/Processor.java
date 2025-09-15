package Assignment_10.Assignment_10_Book;

import java.util.Scanner;

public class Processor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookList bookList = new BookList();
        int choice;

        do {
            System.out.println("===== MENU =====");
            System.out.println("1. Add new textbook");
            System.out.println("2. Add new reference book");
            System.out.println("3. Update book by id");
            System.out.println("4. Delete book by id");
            System.out.println("5. Find book by id");
            System.out.println("6. Display all books");
            System.out.println("7. Find the most expensive book");
            System.out.println("8. Count books");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = Integer.parseInt(sc.nextLine());

            switch(choice) {
                case 1 -> {
                    TextBook tb = new TextBook();
                    tb.addBook();
                    bookList.addBook(tb);
                }
                case 2 -> {
                    ReferenceBook rb = new ReferenceBook();
                    rb.addBook();
                    bookList.addBook(rb);
                }
                case 3 -> {
                    System.out.print("Enter book id to update: ");
                    String upId = sc.nextLine();
                    if(!bookList.updateBookById(upId)) {
                        System.out.println("Book not found!");
                    }
                }
                case 4 -> {
                    System.out.print("Enter book id to delete: ");
                    String delId = sc.nextLine();
                    if(!bookList.deleteBookById(delId)) {
                        System.out.println("Book not found!");
                    }
                }
                case 5 -> {
                    System.out.print("Enter book id to find: ");
                    String findId = sc.nextLine();
                    Book found = bookList.findBookById(findId);
                    if(found != null) found.displayDetails();
                    else System.out.println("Book not found!");
                }
                case 6 -> bookList.displayAllBooks();
                case 7 -> {
                    Book max = bookList.findMostExpensiveBook();
                    if(max != null) {
                        System.out.println("Most expensive book:");
                        max.displayDetails();
                    } else System.out.println("No books available!");
                }
                case 8 -> bookList.countBooks();
            }
        } while(choice != 0);
    }
}

