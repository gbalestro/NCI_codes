import java.util.Scanner;
public class printBetweenNumbers {
    public static void main(String[] args) {
      Scanner scan = new Scanner(System.in);
      int num1;
      int num2;
      
      System.out.print("Pick you first number: ");
      while (!scan.hasNextInt()) {
        System.out.println("This is a valid number!");
        System.out.print("Pick you first number: ");
        scan.next();
      }
      num1 = scan.nextInt();

      System.out.print("Pick you second number: ");
      while (!scan.hasNextInt()) {
        System.out.println("This is a valid number!");
        System.out.print("Pick you second number: ");
        scan.next();
      }
      num2 = scan.nextInt();
      scan.close();
      if(num1<num2){
      for(int i=num1; i<=num2;i++){
        System.out.print(i+" ");
      }
      System.out.println("\n"+"These are the number between "+num1+" and "+num2+"!");
    }else{for(int i=num1; i>=num2;i--){
        System.out.print(i+" ");
      }
      System.out.println("\n"+"These are the number between "+num1+" and "+num2+"!");

    }
  }   
}
