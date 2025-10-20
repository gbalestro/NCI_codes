public class sumAllNumbers0_10{
    public void main(String[] args){
    //Using for to count
    int sum=0;
    for (int i=0; i<=10;i++){
        sum = sum+i;
       System.out.print(i+" + ");
    }
        System.out.println("\n"+"The sum of all numbers between 0 - 10 is "+sum);
    }
}