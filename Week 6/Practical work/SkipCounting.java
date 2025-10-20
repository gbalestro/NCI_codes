import java.util.Scanner;
public class SkipCounting {
    public static void main(String[] args) {
        int num;
    Scanner scan = new Scanner(System.in);
        System.out.print("Let's play skip counting. \n"+
                           "Choose the number you want\n"+
                           "To use to skip 10 times: ");
        num = scan.nextInt();
        for (int i=num; i<=num*10; i= i+num){
            System.out.print(i+" ");
        }
        System.out.println("\n"+"Cool, right?");
        System.out.println("");
        System.out.print("Let's play cube numbers. \n"+
                           "Choose the number you want\n"+
                           "And we will cube it: ");
        num = scan.nextInt();
        for (int i=num; i<=num*num*num; i= i*num){
            System.out.print(i+" ");
        }
        scan.close();
        System.out.println("\n"+"Cool, right?");
    }
    
}
