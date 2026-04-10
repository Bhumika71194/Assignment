package part4_object_arrays;

public class Library {
     String name;
     Book[] books = new Book[20];
     int bookCount = 0;

    public Library(String name) {
        this.name = name;
    }

    public void addBook(Book b){
        if(bookCount < 20){
            books[bookCount++] = b;
        }
        else {
            System.out.println("Library is Full!");
        }
    }

    public Book findByTitle(String title){
        for (int i = 0; i < bookCount ; i++) {
            if(books[i].title.equalsIgnoreCase(title)) return books[i];
        }
        System.out.println("Book '"+ title+ "' not found.");
        return null;
    }

    public void findByAuthor(String author){
        for (int i = 0; i < bookCount; i++) {
            if(books[i].author.equalsIgnoreCase(author)) books[i].displayInfo();
        }
    }

    public void issueBook(String title) {
        Book b = findByTitle(title);
        if(b != null && !b.isIssued){
            b.markIssued();
            System.out.println(title+" has been issued.");
        } else if (b != null) {
            System.out.println(title+" is already issued.");
        }
    }

    public void returnBook(String title){
        Book b = findByTitle(title);
        if(b != null){
            b.markReturned();
            System.out.println(title+" has been returned.");
        }
    }

    public void displayAllBooks(){
        for (int i = 0; i < bookCount; i++) {
            books[i].displayInfo();
        }
    }

    public int countAvailable(){
        int count = 0;
        for (int i = 0; i < bookCount; i++) {
            if(!books[i].isIssued) count++;
        }
        return count;
    }
}
