/*
import java.util.ArrayList;
import java.util.Scanner;


class BookNotAvailableException extends Exception{
    public BookNotAvailableException(String message){
        super(message);
    }
}

class BookAlreadyReturnedException extends Exception{
    public BookAlreadyReturnedException(String message){
        super(message);
    }
}

class Book{
    private int bookID;
    private String author;
    private String title;
    private boolean issued;

    public Book(int bookID, String author, String title){
        this.bookID=bookID;
        this.author=author;
        this.title=title;
        this.issued=false;
    }

    public int getBookID(){
        return bookID;
    }
    public String getAuthor(){
        return author;
    }
    public String getTitle(){
        return title;
    }
    public boolean isIssued(){
        return issued;
    }

    public void setIssued(boolean issued){
        this.issued=issued;
    }

    public void display(){
        System.out.println("BookId:     "+bookID);
        System.out.println("Author:     "+author);
        System.out.println("Title:      "+title);
        System.out.println("Status:     "+(issued ? "Issued": "Available"));
    }
}
class EBook extends Book{
    private double size;

    public EBook(int bookID,String author,String title, double size){
        super(bookID,author,title);
        this.size=size;
    }

    public double getSize(){
        return size;
    }

    @Override
    public void display(){
        super.display();
        System.out.println("Size:       "+size+"MB");
    }

}


class Library {
    private ArrayList<Book> books=new ArrayList<>();

    public void addBook(Book b){
        books.add(b);
    }

    public void display(){
        for(Book b: books){
            b.display();
        }
    }

    public void issueBook(int id) throws BookNotAvailableException{

        for(Book b: books){
            if(b.getBookID()==id){
                if(b.isIssued()){
                    throw new BookNotAvailableException("Book Already issued");

                }
                b.setIssued(true);
                System.out.println("Book issued succesfully!");

                return;
            }
        }
        System.out.println("Book not found!");
    }

    public void returnBook(int id) throws BookAlreadyReturnedException{

        for(Book b: books){
            if(b.getBookID()==id){
                if(!b.isIssued()){
                    throw new BookAlreadyReturnedException("Book was not issued");
                }
                b.setIssued(false);
                System.out.println("Book returned Successfully");
                return;
            }
        }
        System.out.println("Book Not Found");
    }
}





public class LibraryManagement {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        Library lib=new Library();

        lib.addBook(new Book(101,"mahesh gaigol","Psychology"));
        lib.addBook(new Book(202,"rakshita patil","thriller"));
        lib.addBook(new EBook(303,"Rohit wavre","comedy",5.5));

int choice;
        do{
            System.out.println("\n1.Display Books\n2.Issue Book\n3.Return Book\n4.Exit: ");
            choice=sc.nextInt();
            sc.nextLine();

            switch(choice){

                case 1:
                    lib.display();
                    break;

                case 2:
                    try {
                        System.out.println("Enter book id to issue: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        lib.issueBook(id);
                    }
                    catch (BookNotAvailableException e){
                        System.out.println("Exception: "+e.getMessage());
                    }
                    break;

                case 3:
                    try {
                        System.out.println("Enter book id to return: ");
                        int id=sc.nextInt();
                        sc.nextLine();

                        lib.returnBook(id);


                    }
                    catch(BookAlreadyReturnedException e){
                        System.out.println("Exception: "+e.getMessage()

                        );

                    }
                    break;

                case 4:
                    System.out.println("Exiting....");
break;
                default:
                    System.out.println("Invalid Choice");
            }
        }
        while(choice!=4);
sc.close();
    }

}
*/


import java.util.Scanner;
import java.util.ArrayList;


class BookNotAvailableException extends Exception{
    public BookNotAvailableException(String message){
        super(message);
    }

}

class BookAlreadyReturnedException extends Exception{
    public BookAlreadyReturnedException (String message){
        super(message);
    }
}

class Book{
    private int BookId;
    private String title;
    private String author;
    private boolean issue;

    public Book(int BookId, String title,String author){
        this.BookId=BookId;
        this.title=title;
        this.author=author;
        this.issue=false;
    }
    public int getBookId(){
        return BookId;
    }
    public String getTitle(){
        return title;
    }
    public String getAuthor(){
        return author;
    }
    public boolean isIssue(){
        return issue;
    }

    public void setIssue(boolean issue){
        this.issue=issue;
    }

    public void display(){
        System.out.println("----------Library Management System----------");
        System.out.println("Book ID:    "+BookId);
        System.out.println("Book Title:     "+title);
        System.out.println("Author:     "+author);
        System.out.println("Status:     "+(issue ? "Issued": "Available"));
    }

}

class EBook extends Book{
    private double size;

    public EBook(int BookId,String title,String author,double size){
        super(BookId,title,author);
        this.size=size;
    }

    @Override
    public void display(){
        super.display();
        System.out.println("File Size:  "+size+"MB");
    }
}

class Library{
    private ArrayList<Book> books=new ArrayList<>();

    public void addBook(Book b){
        books.add(b);
    }
    public void display(){
        for(Book b: books){
            b.display();
        }
    }

    public void issueBook(int id) throws BookNotAvailableException{
        for(Book b: books){
            if(b.getBookId()==id){
                if(b.isIssue()){
                    throw new BookNotAvailableException("Book is issued");
                }
                b.setIssue(true);
                System.out.println("Book issued successfully");
                return;
            }
        }
        System.out.println("Book Not Found");
    }

    public void returnBook(int id) throws BookAlreadyReturnedException{
        for(Book b: books){
            if(b.getBookId()==id){
                if(!(b.isIssue())){
                    throw new BookAlreadyReturnedException("Book is not issued");
                }
                b.setIssue(false);
                System.out.println("book returned successfully");
                return;
            }
        }
        System.out.println("book not found");
    }
}

public class LibraryManagement{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Library lib=new Library();

        lib.addBook(new Book(101,"Psychology","Mahesh G"));
        lib.addBook(new Book(202,"Comedy","Raksh"));
        lib.addBook(new EBook(303,"Thriller","Rw",10.3));

        int choice;
        do{
            System.out.println("\n1.Display Books\n2.Issue Books\n3.Return Books\n4.Exit: ");
            choice=sc.nextInt();
            sc.nextLine();

            switch(choice){

                case 1:
                    lib.display();
                    break;

                case 2:
                    try{
                        System.out.println("Enter Book ID to issue: ");
                        int id=sc.nextInt();
                        sc.nextLine();

                        lib.issueBook(id);


                    }
                    catch (BookNotAvailableException e){
                        System.out.println("Exception:  "+e.getMessage());
                    }
                    break;

                case 3:
                    try{
                        System.out.println("Enter Book ID to return: ");
                        int id=sc.nextInt();
                        sc.nextLine();

                        lib.returnBook(id);

                    }
                    catch (BookAlreadyReturnedException e){
                        System.out.println("Exception:  "+e.getMessage());
                    }
                    break;

                case 4:

                    System.out.println("Exiting....");
                    break;

                default:
                    System.out.println("Invalid Choice");


            }
        }
        while(choice!=4);
        sc.close();
    }
}