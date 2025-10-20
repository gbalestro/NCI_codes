import java.util.Scanner;

public class powerNumbers {
    public static void main(String[] args) {
        //vars
        int base;
        int power;
        int result;

        //object
        Scanner scan = new Scanner(System.in);

        System.out.println("Let's power some numbers!");
        System.out.println("You are going to choose the base and the power.");
        System.out.print("Enter the base: ");
            while (!scan.hasNextInt()) {
                System.out.println("Invalid enter!");
                System.out.print("Enter the base: ");
                scan.next();   
            }
        base = scan.nextInt();

        System.out.print("Enter the power: ");
            while (!scan.hasNextInt()) {
                System.out.println("Invalid enter!");
                System.out.print("Enter the power: ");
                scan.next();   
            }
        power = scan.nextInt();
        scan.close();
        result = (int) Math.pow(base, power);

        System.out.println(base+" to the power of "+power+" equals "+result);
    }
}
