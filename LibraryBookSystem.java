//Library Book System: Create a Book class with attributes title, author, price, and availability. Implement a method to borrow a book.

class BookDetail{
    String title,author;
    double price;
    boolean availability;

    BookDetail(String title,String author,double price,boolean availability){
        this.title=title;
        this.author=author;
        this.price=price;
        this.availability=availability;
    }

    void borrowBook(){
        if(availability){
            availability=false;
            System.out.println("\nBOOK IS AVAILABLE.YOU HAVE SUCCESSFULLY BORROWED THE BOOK.");
        }else{
            System.out.println("\nBOOK IS CURRENTLY UNAVAILABLE.");
        }
    }

    void display(){
        System.out.println("Title of book is : "+title);
        System.out.println("Author of book is : "+author);
        System.out.println("Price of book is : "+price);
        System.out.println("Is book currently available : "+availability);
        System.out.println("-------------------------------");
    }
}
class LibraryBookSystem{
    public static void main(String args[]){
        BookDetail obj=new BookDetail("The Alchemist","Paulo Coelho",2000,true);
        BookDetail obj2=new BookDetail("The Guide","R. K. Narayan",1500,false);
        
        System.out.println("\n----THE DETAILS OF BOOK ARE----");
        obj.display();
        obj2.display();
        
        System.out.println("\n----BORROWING BOOK----");
        obj.borrowBook();
        System.out.println("\n----BORROWING BOOK----");
        obj2.borrowBook();
        System.out.println("\n----UPDATED STATUS----");
        
        obj.display();
        obj2.display();



    }
}