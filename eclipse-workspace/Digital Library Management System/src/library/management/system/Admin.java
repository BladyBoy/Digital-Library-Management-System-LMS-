package library.management.system;

public class Admin extends User {

    public Admin(Library library) {
        super(library);
    }

    public void addBook(Book book) {
        library.addBook(book);
    }

    public void removeBook(int id) {
        library.removeBook(id);
    }
}