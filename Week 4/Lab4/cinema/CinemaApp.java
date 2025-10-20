import java.util.Scanner;
public class  CinemaApp {
    public static void main(String[] args) {
        // scanner for input
        Scanner scan = new Scanner(System.in);

        //vars
        int age;
        int numTickets;
        double totalPrice;

        //object
        Cinema c = new Cinema();

        //input
        System.out.print("How old are you? ");
        age = scan.nextInt();

        System.out.print("How many tickets you want? ");
        numTickets = scan.nextInt();

        scan.close();
        //set
        c.setAge(age);
        c.setNumTickets(numTickets);

        //compute
        c.computeTotalPrice();

        //get
        totalPrice = c.getTotalPrice();

        //output
        System.out.println("Your total is: " + totalPrice);
        System.out.println("Thank for you");
    }
    
}
