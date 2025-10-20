import java.util.Scanner;

public class PositiveOrNegativeApp {
    public static void main(String[] args) {
     //vars
        int number;
        String result;

     //object
        Scanner scan = new Scanner(System.in);
        PositiveOrNegative pon = new PositiveOrNegative();

     //input
        System.out.print("Digite um número positivo ou negativo: ");
        number = scan.nextInt();

        scan.close();
     //set
        pon.setNumber(number);

     //compute
        pon.computeNumber();

     //get
        result = pon.getResult();

     //output
        System.out.println(result);

    }
}
