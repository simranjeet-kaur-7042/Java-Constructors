//Write a Circle class with a radius attribute. Use constructor chaining to initialize radius with default and user-provided values.

class Circle{
    double radius;

    Circle(){
        this(2.0);
    }

    Circle(double radius){
        this.radius=radius;
    }

    public double Area(){
        return Math.PI*radius*radius;
    }

    public double circumference(){
        return 2* Math.PI*radius;
    }

    public void display(){
         System.out.println("\nRadius is : "+radius+"\nArea is : "+Area()+"\nCircumference is : "+circumference());
    }
}
class Circle1{
    public static void main(String args[]){
        Circle C1=new Circle();
        
        Circle C2=new Circle(5.0);
        C1.display();
        C2.display();
    }
}
