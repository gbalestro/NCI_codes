import java.util.Arrays;
import java.util.Scanner;

public class testString {
    public static void main(String[] args) {
    String blood;
    String bloodOptions[]= {"AB", "A", "B", "O"};
    Scanner scan = new Scanner(System.in);
    
    System.out.println("Blood type");
    blood = scan.nextLine();  
    
    while(!Arrays.asList(bloodOptions).contains(blood)){
        System.out.println("try again");
        blood = scan.nextLine();
    }
    System.out.println(blood);
    scan.close();
    }
    
}
