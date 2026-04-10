package part4_object_arrays;

public class Book {
     String title;
     String author;
     String ISBN;
     String genre;
     boolean isIssued;

    public Book(String title, String author, String ISBN, String genre) {
        this.title = title;
        this.author = author;
        this.ISBN = ISBN;
        this.genre = genre;
        this.isIssued = false;
    }

    public void displayInfo(){
        String status = isIssued ? "Issued" : "Available";
        System.out.println("Title: "+title+" | Author: "+author+" | ISBN: "+ISBN+" | Genre: "+genre+" | Status: "+status);

    }

    public  void markIssued(){
        isIssued = true;
    }

    public void markReturned(){
        isIssued = false;
    }

//    public String getTitle() { return title;}
//    public String getAuthor() { return author;}
//    public boolean getIsIssued() { return isIssued;}
}
