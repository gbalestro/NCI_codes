import java.util.Scanner;

public class OddOrEvenApp {
    public static void main(String[] args) {
     //vars
        int number;
        String result;

     //object
        Scanner scan = new Scanner(System.in);
        OddOrEven pon = new OddOrEven();

     //input
        System.out.print("Digite um número: ");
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
