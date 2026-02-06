package library.management.system;

public class User {
    protected Library library;

    public User(Library library) {
        this.library = library;
    }

    public void viewBooks() {
        library.showBooks();
    }

    public void issueBook(int id) {
        Book book = library.findBook(id);
        if (book != null && !book.isIssued()) {
            book.issueBook();
            System.out.println("Book issued successfully!");
        } else {
            System.out.println("Book not available!");
        }
    }

    public void returnBook(int id) {
        Book book = library.findBook(id);
        if (book != null && book.isIssued()) {
            book.returnBook();
            System.out.println("Book returned successfully!");
        } else {
            System.out.println("Invalid return request!");
        }
    }
}