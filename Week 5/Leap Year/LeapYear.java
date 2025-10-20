public class LeapYear{
    //vars
    private int year;
    private String leapYear;

    //set
    public void setYear(int year){
        this.year = year;
    }

    //compute
    public void computeLeapYear(){
        if (year%4 == 0 && year%400 == 0 || year%100 != 0){
            leapYear = "The year "+year+" is a leap year.";
        }else{
            leapYear = "The year "+year+" is not a leap year.";
        }
    }

    //get
    public String getLeapYear(){
        return leapYear;
    }
}