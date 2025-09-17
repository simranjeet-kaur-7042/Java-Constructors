//Create a CarRental class with attributes customerName, carModel, and rentalDays. Add constructors to initialize the rental details and calculate total cost.

class Car {
    String customerName;
    String carModel;
    int rentalDays;
    double dailyRate;

    public Car() {
        customerName = "Customer";
        carModel = "Standard";
        rentalDays = 1;
        dailyRate = 150.0; 
    }

    public Car(String customerName, String carModel, int rentalDays, double dailyRate) {
        this.customerName = customerName;
        this.carModel = carModel;
        this.rentalDays = rentalDays;
        this.dailyRate = dailyRate;
    }

    public double calculateTotalCost() {
        return rentalDays * dailyRate;
    }

    public void display() {
        System.out.println("Customer: " + customerName);
        System.out.println("Car Model: " + carModel);
        System.out.println("Rental Days: " + rentalDays);
        System.out.println("Daily Rate: Rs." + dailyRate);
        System.out.println("Total Cost: Rs." + calculateTotalCost());
        System.out.println("-----------------------------");
    }
}

public class CarRental {
    public static void main(String[] args) {
        Car rental1 = new Car();  
        Car rental2 = new Car("Ram", "SUV", 5, 200.0);
        rental1.display();
        rental2.display();
    }
}
