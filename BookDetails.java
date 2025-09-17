//Create a Book class with attributes title, author, and price. Provide both default and parameterized constructors.

class Book{
        String Title,Author;
        double price;
        Book(){}
        Book(String Title,String Author,double price){
            this.Title=Title;
            this.Author=Author;
            this.price=price;
        }

        void display(){
            System.out.println("\nTitle of book is : "+Title+"\nAuthor of book is : "+Author+"\nPrice of book is : "+price);
        }
}
class BookDetails{
    public static void main(String[] args) {
        Book B1=new Book();
        Book B2=new Book("Java Programming","E Balagauswamy",2000);
        System.out.println("Default Constructor Called");
        B1.display();
        B2.display();
    }
}
