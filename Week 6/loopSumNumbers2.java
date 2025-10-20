import java.util.Scanner;

public class loopSumNumbers2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        //vars
        int input;
        int sum=0;
        String result="";

        //input Loop
        System.out.println("Let's add your next 5 inputs!");

        for(int i=1; i<=5; i++){
            System.out.print("Type an interger number "+i+": ");
                while (!scan.hasNextInt()) {
                   System.out.println("Plese type a valid interger!");
                   System.out.print("Type an interger number "+i+": ");
                   scan.next(); 
                }
            input = scan.nextInt();
            result = result + String.valueOf(input) + " + ";
            System.out.println(result);
            sum = sum+input;
        }
        scan.close();

        //output
        System.out.println("The sum of your 5 digits is: "+sum);
    }
}
