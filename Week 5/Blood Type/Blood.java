public class Blood{
    //vars
    private int age;
    private int bloodType;
    private String resulBloodType;
    private String resultAge;
    private String resulString;

    //set
    public void setAge(int age){
        this.age = age;
    }

    public void setBloodType(int bloodType){
        this.bloodType = bloodType;
    }

    //compute
    public void computeAge(){
        if (age == 0) {
            resultAge = "Your ARE NOT allowed to donate.\n"+
                         "When you are OVER 18 will be able to.\n";
        }else{
            resultAge = "Your are allowed to donate.\n";
        }
    }
    public void computeBloodType(){
        if (bloodType == 0){
            resulBloodType = "Your blood type is AB. \n"+
                             "You can DONATE to: \n"+
                             "AB. \n"+
                             "And can RECEIVE from: \n"+
                             "AB, A, B and O.";
            }else if(bloodType == 1){
                    resulBloodType = "Your blood type is A. \n"+
                                    "You can DONATE to: \n"+
                                    "A and B. \n"+
                                    "And can RECEIVE from: \n"+
                                    "AB and O.";
                }else if(bloodType == 2){
                        resulBloodType = "Your blood type is B. \n"+
                                        "You can DONATE to: \n"+
                                        "B and AB. \n"+
                                        "And can RECEIVE from: \n"+
                                        "B and O.";
        }else{
                resulBloodType = "Your blood type is O. \n"+
                                "You can DONATE to: \n"+
                                "AB, A, B and O. \n"+
                                "And can RECEIVE from: \n"+
                                "O.";        
        }
    }
    public void computeResultString(){
        resulString = resultAge + "\n" + resulBloodType;
    }

    //get
    public String getResultString(){
        return resulString;
    }

}