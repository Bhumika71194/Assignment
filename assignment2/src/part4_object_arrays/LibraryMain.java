package part4_object_arrays;

public class LibraryMain {
    static void main(String[] args) {
        Library myLibrary = new Library("City Library");

        myLibrary.addBook(new Book("1994","George Orwell","101","Dystopian"));
        myLibrary.addBook(new Book("Cinderella","Jayson","102","Drama"));
        myLibrary.addBook(new Book("Java Basic","John Smith","103","Education"));
        myLibrary.addBook(new Book("Dune","Frank Herbert","104","Sci-fi"));
        myLibrary.addBook(new Book("One Day","Stacy Anthodur","105","Drama"));
        myLibrary.addBook(new Book("The Alchemist","Paulo Coelho ","106","Adventure"));

        myLibrary.issueBook("1994");
        myLibrary.issueBook("Java Basic");
        myLibrary.returnBook("1994");

        System.out.println("Searching for 'Cinderella'");
        Book found = myLibrary.findByTitle("Cinderella");
        if(found != null)found.displayInfo();

        System.out.println("All Book Status");
        myLibrary.displayAllBooks();
        System.out.println("Total Available: "+myLibrary.countAvailable());


    }
}
