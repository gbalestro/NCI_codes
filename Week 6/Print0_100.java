public class Print0_100{
    public void main(String[] args){
    //Using for to count
    for (int i=0; i<=100;i++)
        if(i==0){
            System.out.print(i+"\n");
        }else if(i<10){
            System.out.print(i+"  ");
        }else if(i%10==0){
            System.out.print(i+" ");
            System.out.print("\n");
        }else{
            System.out.print(i+" ");
        }
        System.out.println("From 0 - 100");
    }
}