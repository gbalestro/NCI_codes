import java.util.Scanner;

public class HotelRoomApp {
    public static void main(String[] args) {
    //vars
    int age;
    int numOfNights;
    double totalPrice;

    //object
    HotelRoom h = new HotelRoom();
    Scanner scan = new Scanner(System.in);

    //input
    System.out.print("How old are you: ");
    while (!scan.hasNextInt()) { 
        System.out.println("Invalid input. Please enter a number only.");
        System.out.print("How old are you: ");
        scan.next();
        }
    age = scan.nextInt();

    System.out.print("How many nights: ");
    while (!scan.hasNextInt()) { 
        System.out.println("Invalid input. Please enter a number only.");
        System.out.print("How many nights: ");
        scan.next();
        }
    numOfNights = scan.nextInt();
    scan.close();

    //set
    h.setNumOfNights(numOfNights);

    //compute
    h.computeTotalPrice();

    //get
    totalPrice = h.getTotalPrice();

    //output
    if (age < 18){
        System.out.println("Your are under 18. You can't book a room.");
    }else{
        System.out.println("Your total price for "+numOfNights+" is "+totalPrice+".");
    }
    System.out.println("Thank you");
    }
}
