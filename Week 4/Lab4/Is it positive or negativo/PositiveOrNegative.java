public class PositiveOrNegative {
    //vars
    private int number;
    private String result;

    //set
    public void setNumber(int number){
        this.number = number;
    }

    //compute
    public void computeNumber(){
        if (number > 0){
            result = number + " is a Positive!";
        }else if (number == 0){
            result = number + " is Equal to 0. So, who knows."; 
        }else{
            result = number + " is a Negative!";
        }
    }
    //get
    public String getResult(){
        return result;
    }
}