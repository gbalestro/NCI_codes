public class printFrom{
    public void main(String[] args){
    //Using for to count
    System.out.println("From -10 to 10");
    for (int i=-10; i<=10;i=i+1){
        if(i<0){
            System.out.print(i+" ");
        }else if (i==0){
            System.out.print("\n  "+i+"  ");
        }else{
            System.out.print(i+"  ");
        }
    }
        System.out.print("\n");
        System.out.println("From -10 to 10");
    }
}