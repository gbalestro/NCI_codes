public class ClickStory{
    //vars
    private int door1;
    private int door2;
    private int door3;
    private int resultDoors;
    private String resultString;

    //set
    public void setDoor1(int door1){
        this.door1 = door1;
    }
    public void setDoor2(int door2){
        this.door2 = door2;
    }
    public void setDoor3(int door3){
        this.door3 = door3;
    }

    //compute
    public void computeResultDoors(){
        resultDoors = door1 + door2 + door3;
    }
    public void computeResultString(){
        if (resultDoors == 3){
            resultString = "Well done, You WIN!";
        }else{
            resultString = "Oh no, Something was wrong.\n"+
                           "Try again.";
        }
    }

    //get
    public String getResulString(){
        return resultString;
    }

}