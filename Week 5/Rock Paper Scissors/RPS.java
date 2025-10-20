public class RPS{
    //vars
    private int user;
    private int computer;
    private String result;

    //set
    public void setUser(int user){
        this.user = user;
    }
    public void setComputer(int computer){
        this.computer = computer;
    }

    //compute
    public void computeResult(){
        if (user == 0 && computer == 2 || user == 1 && computer == 0 || user == 2 && computer == 1){
            result = "You Win";
            }else if(user == 0 && computer == 1 || user == 1 && computer == 2 || user == 2 && computer == 0){
                result = "You Loose";
        }else{
            result = "Draw";
        }
    }

    //get
    public String getResult(){
        return result;
    }
}