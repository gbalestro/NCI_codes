import java.util.Scanner;

public class LeapYearApp {
    public static void main(String[] args) {
       //vars
       int year;
       String leapYear;

       //object
        Scanner scan = new Scanner(System.in);
        LeapYear ly = new LeapYear();

       //input
        System.out.print("Enter the year: ");
        while (!scan.hasNextInt()) { 
        System.out.println("Invalid input. Please enter a number only.");
        System.out.print("Enter the year: ");
        scan.next();
        }
        year = scan.nextInt();
        scan.close();

       //set
        ly.setYear(year);

       //compute
        ly.computeLeapYear();

       //get
       leapYear = ly.getLeapYear();

       //output
       System.out.println(leapYear);
    }
}
