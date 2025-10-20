import java.util.Scanner;

public class skipCountingInputs {
    public static void main(String[] args) {
    int num1;
    int num2;
    int num3;
    Scanner scan = new Scanner(System.in);
    
    System.out.println("Let's play skip counting.");
    System.out.println("You will choose the first number");
    System.out.println("then choose the last number");
    System.out.println("and the number we will skip count!");
    System.out.println("Let's get started!");
    System.out.print("Choose your first number: ");

        while(!scan.hasNextInt()){
            System.out.println("This is a invalid number");
            System.out.print("Try again:");
            scan.next();
        }
        num1 = scan.nextInt();
    
    System.out.print("Choose your last number: ");

        while(!scan.hasNextInt()){
            System.out.println("This is a invalid number");
            System.out.print("Try again:");
            scan.next();
        }
        num2 = scan.nextInt();

    System.out.print("Choose the skipping number: ");

        while(!scan.hasNextInt()){
            System.out.println("This is a invalid number");
            System.out.print("Try again:");
            scan.next();
        }
        num3 = scan.nextInt();
        scan.close();


        for (int i=num1; i<=num2; i= i+num3){
            System.out.print(i+" ");
        }
        System.out.println("\n"+"Cool, right?");
        System.out.println("");
    }
}
