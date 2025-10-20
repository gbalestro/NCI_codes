import java.util.Scanner;

public class GuessApp {
    public static void main(String[] args) {
        //vars
        int number = 0;
        int randomNumber = (int) (Math.random()*10);
        String result;

        //object
        Scanner scan = new Scanner(System.in);
        Guess g = new Guess();

        //loop
        while (number != randomNumber) {
                
            //input
            System.out.print("Guess a number between 1 and 10: ");
            number = scan.nextInt();

            //set
            g.setNumber(number);
            g.setRandomNumber(randomNumber);

            //compute
            g.computeNumber();

            //get
            result = g.getResult();
            System.out.println(result);
        }

        //output
        scan.close();
        System.out.println("Well done!");
    }
}