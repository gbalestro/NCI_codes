import java.util.Scanner;

public class test {
    public static void main(String[] args) {
        //vars
        String text;
        int inteiro;
        double quebrado;

        //input
        Scanner scan = new Scanner(System.in);

        System.out.println("digite um texto");
        text = scan.nextLine();
        System.out.println("digite un número inteiro");
        inteiro = scan.nextInt();
        System.out.println("digite um numero com vírgula");
        quebrado = scan.nextDouble();

        scan.close();
        //output
        System.out.println("resultado");
        System.out.println("Esse é o texto + texto");
        System.out.println(text+text);
        System.out.println("Esse é o inteiro + inteiro");
        System.out.println(inteiro+inteiro);
        System.out.println("Esse é o com vírgula + com vírgula");
        System.out.println(quebrado+quebrado);
    }
    
}