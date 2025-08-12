import java.util.*;
 public class prime {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       System.out.print("Enter the number:");
       int a=sc.nextInt();
        boolean prime=true;
        if(a<=1){
          prime=false;}
         else{
          for(int n=2; n<a; n++){
            if(a%n==0)
            prime=false;
            break;
             }
           }
           if (prime) {
            System.out.println("The number is prime:"+a);
           }
           else
           System.out.println("The Number is not a prime :"+a);
    }
}