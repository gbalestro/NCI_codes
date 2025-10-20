public class RandomNumber {
    //vars
    private int randomNumber;
    private String result;

    //set
    public void setRandomNumber(int randomNumber){
        this.randomNumber = randomNumber;
    }

    //compute
    public void computeRandomNumber(){
        
        if (randomNumber == 10){
            result = randomNumber + " equals 10"; 
        }else if (randomNumber > 10){
            result = randomNumber + " is higher than 10";
        }else{
            result = randomNumber + " is lower than 10";
        }
    }

    //get
    public String getResult(){
        return result;
    }
}