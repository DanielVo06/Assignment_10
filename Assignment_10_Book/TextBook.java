package Assignment_10.Assignment_10_Book;

public class TextBook extends Book {

    private String subject;

    public TextBook() {
        super();
    }

    public TextBook(String id, String title, double basePrice, String subject) {
        super(id, title, basePrice);
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    @Override
    public void addBook(Book book) {
    }

    @Override
    public boolean updateBookById(String id) {
        if (getId().equals(id)) {
            setTitle(getTitle() + " (update)");
            return true;
        }
        return false;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Subject: " + subject);
        System.out.println("Final Price: " + calculatePrice());
    }

    @Override
    public double calculatePrice() {
        return getBasePrice() * 1.1;
    }
}

