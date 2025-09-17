//Create a Person class with a copy constructor that clones another person's attributes.

class Person{
    String name;
    int age;

    Person(String name,int age){
        this.name=name;
        this.age=age;
    }

    Person(Person second){
        this.name=second.name;
        this.age=second.age;
    }

    void display(){
        System.out.println("Name : "+name+"\nAge : "+age);
    }
}
class PersonCopy{
    public static void main(String args[]){
        Person P1=new Person("Rajesh Singh",21);
        Person P2=new Person(P1);
        P1.display();
        System.out.println("\nThe copy Constructor called: ");
        P2.display();
    }
}
