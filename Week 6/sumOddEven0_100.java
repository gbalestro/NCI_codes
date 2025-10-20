public class sumOddEven0_100 {
    public void main(String[] args){
    //Using for to count
    int sumOdd=0;
    int sumEven=0;
    int sum=0;
    System.out.println("Let's add all odds and evens from 0 to 100");
    for (int i=0; i<=100;i++){
        if(i%2==0){
            sumEven = sumEven+i;
        }else{
            sumOdd = sumOdd+i;
        }
    }
        System.out.println("The sum of all evens from 0 to 100 is: "+sumEven);
        System.out.println("The sum of all odds from 0 to 100 is: "+sumOdd);

    for (int i=0; i<=100;i++){
        sum = sum+i;
    }
    System.out.println("The sum of all numbers from 0 to 100 is: "+sum);
    }
    
}