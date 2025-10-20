public class StudentUnion{
    //vars
    private int year;
    private int program;
    private String resulString;

    //set
    public void setYear(int year){
        this.year = year;
    }

    public void setProgram(int program){
        this.program = program;
    }

    //compute
    public void computeResultString(){
        if (year == 0){
            if(program == 0){
                resulString = "You will attend to: \n"+
                              "Lagoona";
                }else{
                resulString = "You will attend to: \n"+
                              "Harbourmaster";
                }
        }else{
            if (program == 0){
                resulString = "You will attend to: \n"+
                              "Harbourmaster";
            }else{
                resulString = "You will attend to: \n"+
                              "Lagoona";  
            }
        }   
    }
    //get
    public String getResultString(){
        return resulString;
    }

}