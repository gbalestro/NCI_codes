public class Guess {
    //vars
    private int number;
    private int randomNumber;
    private String result;

    //set
    public void setNumber(int number){
        this.number = number;
    }
    public void setRandomNumber(int randomNumber){
        this.randomNumber = randomNumber;
    }
    //compute
    public void computeNumber(){
        if (number == randomNumber){
            result = "You win!";
        }else if (number > randomNumber){
            result = "It is lower"; 
        }else{
            result = "It is higher";
        }
    }
    //get
    public String getResult(){
        return result;
    }
}