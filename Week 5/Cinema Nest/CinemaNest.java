public class CinemaNest{
    //vars
    private int age;
    private int numberTickets;
    private int isWeekday;
    private double totalPrice;

    //set
    public void setAge(int age){
        this.age = age;
    }
     public void setNumberTickets(int numberTickets){
        this.numberTickets = numberTickets;
    }
     public void setIsWeekday(int isWeekday){
        this.isWeekday = isWeekday;
    }

    //compute
    public void calculateTotalPrice(){
        if(isWeekday == 0 && age == 1){
            totalPrice = 12.5 * numberTickets;
        }else if (isWeekday == 0 && age == 0){
            totalPrice = 10 * numberTickets;
        }else if (age == 1){
            totalPrice = 10.5 * numberTickets;
        }else{
            totalPrice = 8 * numberTickets;
        }
    }

    //get
    public double getTotalPrice(){
        return totalPrice;
    }
}