public class HotelRoom {
//vars
private int numOfNights;
private double totalPrice;

//set
public void setNumOfNights(int numOfNights){
    this.numOfNights = numOfNights;
}

//compute
public void computeTotalPrice(){
    totalPrice = numOfNights * 90;
}

//get
public double getTotalPrice(){
    return totalPrice;
}

}