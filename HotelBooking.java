//Hotel Booking System: Create a HotelBooking class with attributes guestName, roomType, and nights. Use default, parameterized, and copy constructors to initialize bookings

class HotelBook{
    String guestName,roomType;
    int nights;

    HotelBook(){
        guestName="Armaan";
        roomType="Standard";
        nights=2;
    }

    HotelBook(String guestName,String roomType,int nights){
        this.guestName=guestName;
        this.roomType=roomType;
        this.nights=nights;
    }
    HotelBook(HotelBook booking){
        this.guestName=booking.guestName;
        this.roomType=booking.roomType;
        this.nights=booking.nights;
    }
    void display(){
        System.out.println("\nGuest Name : "+guestName+"\nRoom Type : "+roomType+"\nNights : "+nights);
    }
}
class HotelBooking{
    public static void main (String args[]){
        HotelBook obj=new HotelBook();
        HotelBook obj2=new HotelBook("Palak","Deluxe",3);
        HotelBook obj3=new HotelBook(obj2);
        
        System.out.println("HOTEL BOOKING DETAILS : ");
        obj.display();
        obj2.display();
        obj3.display();
    }

}