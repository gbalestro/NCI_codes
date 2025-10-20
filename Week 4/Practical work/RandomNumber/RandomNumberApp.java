public class RandomNumberApp {
    public static void main(String[] args) {
        //vars
        int randomNumber = (int) (Math.random()*20);
        String result;

        //object
        RandomNumber rn = new RandomNumber();

        //input
        System.out.println("Let's pick a psudo random number");
        System.out.println("and test if it is higher or lower than 10");

        //set
        rn.setRandomNumber(randomNumber);

        //compute
        rn.computeRandomNumber();

        //get
        result = rn.getResult();

        //output
        System.out.println(result);
    }
    
}