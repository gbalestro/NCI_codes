public class Print100_0{
    public void main(String[] args){
    //Using for to count
    for (int i=100; i>=0;i--)
        if(i==100){
            System.out.print(i+"\n");
        }else if(i<10){
            System.out.print(i+"  ");
        }else if(i%10==0){
            System.out.print(i+" ");
            System.out.print("\n");
        }else{
            System.out.print(i+" ");
        }
        System.out.print("\n");
        System.out.print("From 0 - 100");
    }
}