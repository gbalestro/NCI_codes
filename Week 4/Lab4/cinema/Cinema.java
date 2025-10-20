public class Cinema {
    //vars
    private int age;
    private int numTickets;
    private double price = 15;
    private double totalPrice;

    //set
    public void setAge(int age) {
        this.age = age;
    }

    public void setNumTickets(int numTickets) {
        this.numTickets = numTickets;
    }

    //compute
    public void computeTotalPrice() {
        if (age < 18){
            totalPrice = numTickets * ((price/3)*2);
        } else{
                totalPrice = numTickets * price;
        }
        
    }
    //get
    public double getTotalPrice() {
        return this.totalPrice;
    }
    
}