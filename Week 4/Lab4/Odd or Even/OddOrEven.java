public class OddOrEven {
    //vars
    private int number;
    private String result;

    //set
    public void setNumber(int number){
        this.number = number;
    }

    //compute
    public void computeNumber(){
        if (number % 2 == 0){
            result = number + " is a Even!";
        }else{
            result = number + " is a Odd!";
        }
    }
    //get
    public String getResult(){
        return result;
    }
}